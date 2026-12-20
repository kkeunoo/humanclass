package class_01;

public class Car_02 {
	
	// 1. 필드(공용, 전역 변수)
	// 필드는 변수 선언만 할 수 있음, 값 변경 불가
	// 선언 하면서 동시에 초기화를 할 수 있음
	String company = "쉐보레";
//	String model = "크루즈";
	String model;
	int maxSpeed = 240;
	int year;
	
	// 초기화 하지 않은 경우 기본값이 들어감
	// 0, false, null로 초기화 됨
	int speed;
	
	boolean power;
	
	// 필드 영역에서는 실행(즉, 행동)할 수 없다
//	speed = 10; // speed의 값을 10으로 변경하는 행동이기에
	
	// 2. 메소드
	// 메소드 선언
	// 리턴타입 메소드명 ( 전달인자들 ) {}
	// power의 값을 바꾸는 '행동' 이기 때문에 메소드 안에 넣어야 함
	void powerOn() {
		power = true;
	}
	void powerOff() {
		power = false;
	}
	
	// 속도를 적어서 주면
	// 필드의 speed에 반영한다
	// 단, 최고 속도 이상을 받으면 최고 속도로 고정한다
	void setSpeed(int s) {
		System.out.println("s : "+ s);
		
		if(s >= maxSpeed) {
			s = maxSpeed;
		}
		
		speed = s;
		return;
	}
	
	// int type 리턴 할 때는 void 대신 int 타입으로 해주어야 함
	// void type은 리턴이 없어도 되기 때문에 안에 return이 없어도 에러 안 남
	/**
	 * javadoc 주석
	 * 속도 즉 필드의 speed를 돌려준다
	 * @param 없음
	 * @return int
	 * @author jkw200@naver.com
	 */
	int getSpeed() {
		return speed;
	}
	
	int getSpeed(int s) {
		System.out.println();
		System.out.println(s);
		return speed;
	}
	
	// 사용자 편의를 위해 오버로딩을 제공해 줌
	// 전달인자 타입의 개수, 순서가 다른 경우
	// 메소드명을 동일하게 할 수 있는 것이 '오버로딩'
	
	// 전달인자의 자료형이 정확히 동일한 것 우선순위 높음
	// 그 다음에 자동 형변환으로 들어갈 수 있는 것이 우선순위
	int plus(int x, int y) {
		System.out.println("int plus(int x, int y)");
		return x + y;
	}
	
	int plus(int x) {
		return x + x;
	}
	
	// 아래처럼 하게되면 변수는 중요하지 않고 int, int가 같아 불가
	int minus(int x, int y) {
		return x - y;
	}
	
//	int minus(int y, int x) {
//		return x - y;
//	}
	
	double plus(double x, double y) {
		System.out.println("double plus(double x, double y)");
		return x + y;
	}
	
	// 3. 생성자
	// new 할 때 무조건 실행되는 메소드
	
	// 생성자에 전달인자를 줘서 전달인자 없을 때 실행 안되게끔 할 수도 있음
	
	// 생성자를 선언하지 않으면 
	// 무조건 기본 생성자가 자동 완성된다
	Car_02() {
		System.out.println("생성자 실행");
	}
	
	// 두 가지의 생성자를 선언하면, 전달인자를 받아도 되고 안 받아도 된다

	Car_02(String m, int y, boolean p) {
		model = m;
		year = y;
		power = p;
	}
	
	Car_02(String m) {
//		Car_02(m, 2026, false);
		// this()는 생성자를 뜻함, this(m)하면 본인이기에 재귀
		this(m, 2026, false); // 맨 윗줄에 적어줘야 함
		
		// 위에 this가 실행되면 아래가 실행되지만, 형식이 똑같다면 필요없음
//		model = m;
//		year = 2026;
//		power = false;
		
		System.out.println("생성자 오버로딩");
	}
	
	// this. 은 ()과 다르게 heap영역에 올라간 '나'를 뜻 함
	// 그래서 this.변수명 으로 하면 Field에 접근함
	void setYear(int year) {
		this.year = year;
	}
	
}









