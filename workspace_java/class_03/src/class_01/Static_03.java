package class_01;

public class Static_03 {
	// static
	// 생성하지 않고 바로 사용할 수 있는 것
	// 모든 class가 공통으로 가지고 있다
	// static은 영역이 따로 있어 heap영역에 들어가지 않음 (static, method 영역)
	// JAVA가 실행되면 메모리에 바로 올라가 있기 때문에
	// static은 new로 호출하지 않고 사용하기 위해 선언하지만, static선언하지 않은 것 사용 불가
	static double PI = 3.14;
	String name;
	
	// 변수의 반댓말 상수라고 함(바꿀 수 없도록)
	// 상수 : static final
	static final String 주민번호 = "123456-1";
	
	static final String OK = "E00";
	static final String FILTER_ERROR = "E01";
	static final String	COOLER_ERROR = "E02";
	
	// this. 는 메모리에 올라간 대상을 사용할 수 있어 사용 불가
	// static은 선발대로 먼저 올라가있어, static을 하지 않은 것은 사용 불가
	// static안에서는 static만 사용할 수 있음
	static double getPI() {
//		name = "abc";
//		return this.PI;
		return PI;
	}
	
	void setPI(double p) {
		PI = p;
	}
	
	Static_03() {
		PI = 3.14;
	}
}
