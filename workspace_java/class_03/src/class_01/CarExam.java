package class_01;

public class CarExam {

	// Car_02.java를 실행해도 실행이 안 됨
	// 'main' 으로 되어있는 형식이 우선 실행되기 때문에
	public static void main(String[] args) {

		int a;
		a = 10;
		System.out.println(a);
		
		Car_02 c1 = new Car_02();
		Car_02 c2 = new Car_02();
		
		int ms = c1.maxSpeed;
		int s = c1.speed;
		
		System.out.println("c1.speed : "+ s);
		
		c1.speed = 400;
		c2.speed = 399;
		
		System.out.println(c1.speed);
		System.out.println(c2.speed);
		
		System.out.println(c1.power);
		c1.powerOn();
		System.out.println(c1.power);
		
		// void 타입은 변수에 담을 수 없음. 실행 전용
		c1.setSpeed(241);
		System.out.println(c1.speed);
		
		int s1 = c1.getSpeed(1);
		System.out.println(s1);
		
		c1.plus(1,2.0);
	}

}
