# HumanClass Workspace

국비교육에서 작성한 수업 실습 코드와 [Developer-Wiki](Developer-Wiki/README.md)를 함께 정리한 개인 학습 저장소입니다. 프로그래밍 기초부터 웹 개발, 데이터베이스, 검색 및 AI까지 11개 주제를 개념·예제·풀이·실습으로 복습할 수 있습니다. 필요한 개념은 [용어색인](Developer-Wiki/99_Developer-Wiki_통합_용어색인.md)에서 찾아볼 수 있습니다.

## 1. 학습 목차

| 순서 | 교재 | 복습할 질문 |
| --- | --- | --- |
| 00 | [메모리와 참조](Developer-Wiki/00_메모리와_참조%28Stack_Heap%29/README.md) | 같은 객체의 변경과 이름의 재할당을 어떻게 구별할까? |
| 01 | [HTML](Developer-Wiki/01_HTML/README.md) | 문서의 구조와 제출할 입력값을 어떻게 표현할까? |
| 02 | [CSS](Developer-Wiki/02_CSS/README.md) | 어떤 요소가 선택되고 크기·배치가 어떻게 정해질까? |
| 03 | [JavaScript](Developer-Wiki/03_JavaScript/README.md) | 이벤트 뒤 값·화면·요청이 어떻게 바뀔까? |
| 04 | [Python](Developer-Wiki/04_Python/README.md) | 자료·함수·객체·파일이 어떤 값을 주고받을까? |
| 05 | [SQL·MariaDB](Developer-Wiki/05_SQL/README.md) | 조건·조인·변경·확정 뒤 어떤 행이 남을까? |
| 06 | [FastAPI](Developer-Wiki/06_FastAPI/README.md) | 요청이 함수·화면·DB·파일·세션으로 어떻게 이어질까? |
| 07 | [데이터 분석·머신러닝](Developer-Wiki/07_데이터분석과_머신러닝/README.md) | 입력·정답·학습·예측·평가를 어떻게 구별할까? |
| 08 | [Elasticsearch·RAG](Developer-Wiki/08_Elasticsearch와_RAG/README.md) | 어떤 자료를 찾고 답변의 문맥으로 전달할까? |
| 09 | [영화 자료·추천·평가](Developer-Wiki/09_영화CSV_청크와_임베딩/README.md) | 영화 특징과 평점 관계로 각각 어떻게 찾고 추천할까? |
| 10 | [LangChain과 LangGraph](Developer-Wiki/10_LangChain과_LangGraph/README.md) | 모델 출력과 추천 분기를 어떻게 연결할까? |

수업 코드는 workspace_html·workspace_python·workspace_sql·workspace_java에 있으며, Wiki에서는 원본 코드와 해설·추가 예제를 구분했습니다.

## 2. 한 장을 공부하는 순서

개념 확인 → 예제 실행 및 결과 확인 → 코드 풀이 → 연습문제 순서로 복습합니다. 각 단원에서 함수와 파일의 연결, 개선 방법, 참고 자료를 확인할 수 있습니다.

과목별로 장별 연습문제 문서 총 **151개**, 수업 퀴즈 비교, 종합실습을 정리했습니다. 직접 결과를 예상하고 예제를 수정해 본 뒤 풀이와 비교할 수 있습니다.

## 3. 출처와 학습 범위

직접 작성한 실습 코드, 강사님 예제, 복습을 위해 추가한 예제 및 가상 입력을 구분했습니다. 각 단원에 코드 해설과 필요한 참고 자료를 함께 정리했습니다.

추천·평가 단원 중 recall_at_k 이후의 일부 코드는 결석한 수업을 복습하기 위해 옮긴 강사님 예제입니다. 정확한 시작 범위는 확정하기 어려우므로 직접 구현한 성과로 소개하지 않습니다. 추천·LangChain·LangGraph 자료의 출처는 각 단원에서 구분했습니다.

설치된 라이브러리, 가상환경, 컴파일 생성물 및 개인 설정은 학습 코드와 구분하며 실제 API 키와 접속 비밀값은 공개 교재에 포함하지 않았습니다.

## 4. 실행과 확인

HTML·CSS·JavaScript는 브라우저에서, Python과 FastAPI는 각 단원의 실행 안내를 따라 확인할 수 있습니다. 데이터 분석·추천 실습의 설치 패키지는 단원별 안내를 참고합니다.

실제 실행·브라우저·요청·로컬 DB 확인과 코드 검토 및 모의 응답 검증을 구분했습니다. 가상 자료의 결과는 실제 서비스 성능을 나타내지 않습니다. 확인 범위는 [교재 검수 기록](Developer-Wiki/편집기록/책형_개편_진행기록.md)을 참고할 수 있습니다.

## 5. 학습 자료 및 기록

수업 코드와 교재를 구분하여 관리하며, 교재의 수정 이력과 검수 범위는 편집 기록에서 확인할 수 있습니다.

[교재 첫 화면](Developer-Wiki/README.md) · [편집 기록](Developer-Wiki/편집기록/README.md)

<!-- 이전 목차 주소 보존 -->
<a id="humanclass-workspace"></a>
<a id="wiki의-코드와-설명을-읽는-법"></a>
<a id="문서-적용과-기록"></a>
<a id="5-문서-적용"></a>
<a id="실행-환경"></a>
<a id="폴더와-학습-순서"></a>
