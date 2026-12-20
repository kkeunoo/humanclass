package override_03;

// extends로 상속할 수 있음
// 단, 하나의 클래스만 상속받을 수 있다
// private을 제외한 모든 요소를 상속받을 수 있다
public class SmartPhone extends Phone {

	// 상속을 받았을 경우에는 아래가 기본 생성자
//	SmartPhone() {
//		super();
//	}
	
	// 자식이 생성 될 때 부모가 먼저 생성 된 다음 생성된다
	// Phone 생성자에 같은 전달인자를 넘겨줘야 하기 때문에 아래처럼 작성
	SmartPhone(String number) {
		super(number);
		
		System.out.println(this.number);
		ring();
//		System.out.println(this.power); // private이기 때문에 사용할 수 없음
	}
	
	void openStore() {
		System.out.println("어플 목록이 나옵니다.");
	}
	
	String search(String keyword) {
		System.out.println(keyword + " 검색중입니다...");
		return keyword + " 검색 결과 페이지";
	}
	
	// 자바에서는 @를 어노테이션이라고 부름
	// 오버라이드는 상속받은 부모의 것을 덮어 씀
	@Override
	void message(String number, String text) {
		// 자식은 부모의 것을 접근해서 사용할 수 있음
		super.message("1", "text");
		System.out.println("1 " + text);
	}
}
