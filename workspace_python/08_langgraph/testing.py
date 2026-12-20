
import os
import re
import math
import random
import requests

from dotenv import load_dotenv
from requests.adapters import HTTPAdapter
from urllib3.util.retry import Retry


# ============================================================
# 0. 환경설정
# ============================================================


load_dotenv()

TOUR_API_KEY = os.getenv("TOUR_API_KEY")

BASE_URL = "https://apis.data.go.kr/B551011/KorService2"

# 검색 결과: 한 페이지에 15개
PAGE_SIZE = 15

# AI 추천 결과: 최대 8개
RECOMMEND_SIZE = 8

# Elasticsearch에서 가져올 추천 후보 수
CANDIDATE_SIZE = 30

# True  : DB/ES를 가상 데이터로 테스트
# False : 실제 DB/ES 연결 코드가 필요함
USE_MOCK = True


# ============================================================
# 1. TourAPI 호출 함수
# ============================================================

# 네트워크 오류가 발생하면 재시도하도록 설정
session = requests.Session()

retry = Retry(
    total=3,
    backoff_factor=1,
    status_forcelist=[429, 500, 502, 503, 504]
)

adapter = HTTPAdapter(max_retries=retry)

session.mount("https://", adapter)


def call_tour_api(endpoint, extra_params=None):

    """
    한국관광공사 TourAPI 공통 호출 함수

    endpoint:
        detailCommon2
        detailIntro2
        areaBasedList2

    반환:
        items: 관광정보 리스트
        total_count: 전체 조회 건수
    """

    if not TOUR_API_KEY:
        print("[ERROR] TOUR_API_KEY가 없습니다.")
        return [], 0

    params = {
        "serviceKey": TOUR_API_KEY,
        "MobileOS": "ETC",
        "MobileApp": "FLOWER",
        "_type": "json",
        "numOfRows": 100,
        "pageNo": 1
    }

    if extra_params:
        params.update(extra_params)

    try:
        response = session.get(
            f"{BASE_URL}/{endpoint}",
            params=params,
            timeout=15
        )

        response.raise_for_status()

        data = response.json()

        result = data.get("response", {})
        header = result.get("header", {})
        body = result.get("body", {})

        if header.get("resultCode") != "0000":
            print("[API ERROR]", header)
            return [], 0

        items = body.get("items", {})

        # 조회 결과가 없으면 items가 ""로 반환될 수 있음
        if not isinstance(items, dict):
            return [], 0

        item_list = items.get("item", [])

        # 결과가 1개이면 dict로 반환될 수도 있음
        if isinstance(item_list, dict):
            item_list = [item_list]

        total_count = int(body.get("totalCount", 0))

        return item_list, total_count

    except requests.RequestException as e:
        print("[NETWORK ERROR]", e)

    except ValueError as e:
        print("[JSON ERROR]", e)

    return [], 0


# ============================================================
# 2. Agent - 사용자 질문 분석
# ============================================================

def analyze_user_question(question):

    """
    TODO: LangGraph Agent 연결 예정

    현재는 테스트를 위해 간단한 문자열 분석 사용

    실제 구현 시:
        ChatOpenAI
        PydanticOutputParser
        LangGraph StateGraph

    등을 활용하여 구조화된 결과를 반환할 예정
    """

    # -------------------------------
    # 지역명 분석 (테스트용)
    # -------------------------------

    if "천안" in question:
        region = "천안시"

    elif "제주" in question:
        region = "제주시"

    elif "부산" in question:
        region = "부산광역시"

    else:
        region = None

    # -------------------------------
    # 검색 의도 분석
    # -------------------------------

    if any(word in question for word in ["추천", "좋은 곳", "가볼만한"]):
        intent = "recommend"
    else:
        intent = "search"

    # -------------------------------
    # 읍면동 분석 (테스트용)
    # -------------------------------

    dong = None

    match = re.search(
        r"([가-힣0-9]+(?:읍|면|동))",
        question
    )

    if match:
        dong = match.group(1)

    return {
        "region": region,
        "intent": intent,
        "dong": dong,
        "keyword": None
    }


# ============================================================
# 3. MariaDB - 지역 코드 조회
# ============================================================

def get_region_codes(region):

    """
    TODO: 실제 MariaDB 연결

    실제 구현 시:

        SELECT
            l_dong_regn_cd,
            l_dong_signgu_cd
        FROM tour_region_codes
        WHERE ...

    현재는 테스트용 딕셔너리 사용

    천안시처럼 하위 구가 여러 개인 경우
    모든 지역 코드를 반환해야 함
    """

    mock_regions = {

        "천안시": [
            {
                "lDongRegnCd": "44",
                "lDongSignguCd": "131",
                "name": "천안시 동남구"
            },
            {
                "lDongRegnCd": "44",
                "lDongSignguCd": "133",
                "name": "천안시 서북구"
            }
        ],

        "제주시": [
            {
                "lDongRegnCd": "50",
                "lDongSignguCd": "110",
                "name": "제주시"
            }
        ],

        "부산광역시": [
            {
                "lDongRegnCd": "26",
                "lDongSignguCd": None,
                "name": "부산광역시"
            }
        ]
    }

    if USE_MOCK:
        return mock_regions.get(region, [])

    # TODO: 실제 MariaDB 조회 코드 작성
    raise NotImplementedError("MariaDB 연결이 필요합니다.")


# ============================================================
# 4. Elasticsearch - 관광지 검색
# ============================================================

def search_places_es(region_codes, keyword=None, limit=30):

    """
    TODO: 실제 Elasticsearch 연결

    검색 조건:
        1. 시도 코드
        2. 시군구 코드
        3. 관광타입
        4. 키워드

    실제 구현에서는:
        BM25 검색
        Vector Search
        RRF

    등을 활용할 수 있음

    현재는 테스트용 관광지 데이터 반환
    """

    mock_places = [
        {
            "contentid": "126000",
            "contenttypeid": "12",
            "title": "국립망향의동산",
            "addr1": "충청남도 천안시 서북구 성거읍 망향로 372-8",
            "lDongRegnCd": "44",
            "lDongSignguCd": "133",
            "firstimage": ""
        },
        {
            "contentid": "125819",
            "contenttypeid": "12",
            "title": "칠갑산도립공원",
            "addr1": "충청남도 청양군 대치면 장곡길 241",
            "lDongRegnCd": "44",
            "lDongSignguCd": "790",
            "firstimage": ""
        },
        {
            "contentid": "127480",
            "contenttypeid": "12",
            "title": "가거도",
            "addr1": "전남광주통합특별시 신안군 흑산면 가거도길",
            "lDongRegnCd": "12",
            "lDongSignguCd": "870",
            "firstimage": ""
        }
    ]

    if USE_MOCK:

        # 실제 ES의 지역 필터를 흉내냄
        filtered = []

        for place in mock_places:

            for code in region_codes:

                same_region = (
                    place["lDongRegnCd"] == code["lDongRegnCd"]
                )

                same_sigungu = (
                    code["lDongSignguCd"] is None
                    or place["lDongSignguCd"] == code["lDongSignguCd"]
                )

                if same_region and same_sigungu:
                    filtered.append(place)
                    break

        return filtered[:limit]

    # TODO: 실제 Elasticsearch 검색 코드 작성
    raise NotImplementedError("Elasticsearch 연결이 필요합니다.")


# ============================================================
# 5. 읍면동 필터링
# ============================================================

def filter_by_dong(places, dong):

    """
    사용자가 읍/면/동을 지정했을 때만 필터링

    예:
        성거읍
        대치면
        신부동

    주의:
        addr1에 읍면동 정보가 없는 관광지는
        검색 결과에서 누락될 수 있음
    """

    if not dong:
        return places

    filtered = []

    for place in places:

        address = place.get("addr1", "")

        if dong in address.split():
            filtered.append(place)

    return filtered


# ============================================================
# 6. AI 추천 후보 선정
# ============================================================

def recommend_places(places, limit=8):

    """
    TODO: 실제 LangGraph 추천 Agent 연결

    현재는 테스트용 추천 함수

    실제 구현:
        Elasticsearch에서 30개 후보 검색
        ↓
        LangGraph 추천 Agent
        ↓
        사용자 취향에 맞는 8개 선택

    현재는 무작위 선택
    """

    if len(places) <= limit:
        return places

    return random.sample(places, limit)


# ============================================================
# 7. 검색 결과 페이지네이션
# ============================================================

def paginate_places(places, page=1, page_size=15):

    """
    검색 결과를 페이지 단위로 분리

    예:
        전체 948건
        1페이지: 1~15
        2페이지: 16~30
    """

    total_count = len(places)

    total_pages = math.ceil(total_count / page_size)

    start = (page - 1) * page_size
    end = start + page_size

    page_items = places[start:end]

    return {
        "items": page_items,
        "total_count": total_count,
        "total_pages": total_pages,
        "current_page": page
    }


# ============================================================
# 8. MariaDB - 상세정보 조회 및 저장
# ============================================================

# 테스트 중 API를 반복 호출하지 않도록
# Python 메모리에 임시 저장
#
# 실제 구현 시 MariaDB 테이블로 대체
mock_detail_db = {}
mock_intro_db = {}


def get_tour_detail(contentid):

    """
    관광지 상세정보 조회

    1. MariaDB 조회
    2. 없으면 detailCommon2 호출
    3. MariaDB 저장
    4. 결과 반환
    """

    # TODO: 실제 MariaDB SELECT
    if contentid in mock_detail_db:

        print("[DB] 저장된 상세정보 사용")

        return mock_detail_db[contentid]

    print("[TourAPI] detailCommon2 호출")

    items, count = call_tour_api(
        "detailCommon2",
        {
            "contentId": contentid
        }
    )

    if not items:
        return None

    detail = items[0]

    # TODO: 실제 MariaDB INSERT / UPDATE
    mock_detail_db[contentid] = detail

    print("[DB] 상세정보 저장 완료 (가상)")

    return detail


# ============================================================
# 9. MariaDB - 이용정보 조회 및 저장
# ============================================================

def get_tour_intro(contentid, contenttypeid):

    """
    관광지 이용정보 조회

    1. MariaDB 조회
    2. 없으면 detailIntro2 호출
    3. MariaDB 저장
    4. 결과 반환
    """

    # TODO: 실제 MariaDB SELECT
    if contentid in mock_intro_db:

        print("[DB] 저장된 이용정보 사용")

        return mock_intro_db[contentid]

    print("[TourAPI] detailIntro2 호출")

    items, count = call_tour_api(
        "detailIntro2",
        {
            "contentId": contentid,
            "contentTypeId": contenttypeid
        }
    )

    if not items:
        return None

    intro = items[0]

    # TODO: 실제 MariaDB INSERT / UPDATE
    mock_intro_db[contentid] = intro

    print("[DB] 이용정보 저장 완료 (가상)")

    return intro


# ============================================================
# 10. 관광지 목록 출력
# ============================================================

def print_places(places):

    if not places:
        print("검색 결과가 없습니다.")
        return

    for idx, place in enumerate(places, start=1):

        print(f"\n[{idx}] {place['title']}")
        print("contentid:", place["contentid"])
        print("주소:", place.get("addr1", "정보 없음"))


# ============================================================
# 11. 메인 실행
# ============================================================

def main():

    print("=" * 60)
    print("FLOWER 관광지 검색 및 추천 테스트")
    print("=" * 60)

    question = input("\n사용자 질문: ").strip()

    # --------------------------------------------------------
    # STEP 1. Agent 질문 분석
    # --------------------------------------------------------

    print("\n[STEP 1] 사용자 질문 분석")

    intent = analyze_user_question(question)

    print(intent)

    region = intent["region"]
    dong = intent["dong"]

    if not region:
        print("지원하지 않는 지역입니다.")
        return

    # --------------------------------------------------------
    # STEP 2. MariaDB 지역 코드 조회
    # --------------------------------------------------------

    print("\n[STEP 2] 지역 코드 조회")

    region_codes = get_region_codes(region)

    if not region_codes:
        print("지역 코드가 없습니다.")
        return

    for code in region_codes:
        print(code)

    # --------------------------------------------------------
    # STEP 3. Elasticsearch 관광지 검색
    # --------------------------------------------------------

    print("\n[STEP 3] 관광지 후보 검색")

    # 추천과 전체 검색의 후보 수를 다르게 설정
    if intent["intent"] == "recommend":
        limit = CANDIDATE_SIZE
    else:
        limit = 10000

    places = search_places_es(
        region_codes=region_codes,
        keyword=intent["keyword"],
        limit=limit
    )

    print("검색된 관광지:", len(places), "건")

    # --------------------------------------------------------
    # STEP 4. 읍면동 필터링
    # --------------------------------------------------------

    print("\n[STEP 4] 읍면동 필터링")

    places = filter_by_dong(places, dong)

    print("필터링 후:", len(places), "건")

    if not places:
        print("조건에 맞는 관광지가 없습니다.")
        return

    # --------------------------------------------------------
    # STEP 5. 검색 / 추천 분기
    # --------------------------------------------------------

    print("\n[STEP 5] 결과 출력")

    if intent["intent"] == "recommend":

        selected_places = recommend_places(
            places,
            limit=RECOMMEND_SIZE
        )

        print("\n[AI 추천 테스트 결과]")
        print_places(selected_places)

    else:

        page = 1

        result = paginate_places(
            places,
            page=page,
            page_size=PAGE_SIZE
        )

        selected_places = result["items"]

        print(
            f"\n전체 {result['total_count']}건 / "
            f"{result['total_pages']}페이지"
        )

        print_places(selected_places)

    # --------------------------------------------------------
    # STEP 6. 관광지 선택
    # --------------------------------------------------------

    choice = input(
        "\n상세정보를 볼 관광지 번호 (종료: Enter): "
    ).strip()

    if not choice:
        return

    if not choice.isdigit():
        print("숫자를 입력해 주세요.")
        return

    index = int(choice) - 1

    if index < 0 or index >= len(selected_places):
        print("잘못된 번호입니다.")
        return

    selected = selected_places[index]

    contentid = selected["contentid"]
    contenttypeid = selected["contenttypeid"]

    # --------------------------------------------------------
    # STEP 7. detailCommon2
    # --------------------------------------------------------

    print("\n[STEP 7] 관광지 상세정보")

    detail = get_tour_detail(contentid)

    if detail:

        print("관광지:", selected["title"])
        print("소개:", detail.get("overview", "정보 없음"))
        print("홈페이지:", detail.get("homepage", "정보 없음"))
        print("전화번호:", detail.get("tel", "정보 없음"))

    else:
        print("상세정보가 없습니다.")

    # --------------------------------------------------------
    # STEP 8. detailIntro2
    # --------------------------------------------------------

    answer = input(
        "\n이용정보를 확인하시겠습니까? (y/n): "
    ).strip().lower()

    if answer != "y":
        return

    print("\n[STEP 8] 관광지 이용정보")

    intro = get_tour_intro(
        contentid,
        contenttypeid
    )

    if intro:

        print("이용시간:", intro.get("usetime") or "정보 없음")
        print("휴무일:", intro.get("restdate") or "정보 없음")
        print("주차시설:", intro.get("parking") or "정보 없음")
        print("문의:", intro.get("infocenter") or "정보 없음")

    else:
        print("이용정보가 없습니다.")

    print("\n테스트 종료")


# ============================================================
# 12. Python 실행 시작
# ============================================================

if __name__ == "__main__":
    main()
