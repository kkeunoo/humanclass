package class_01;

public class StaticExam {

	public static void main(String[] args) {
//		Static_03 s1 = new Static_03();
//		Static_03 s2 = new Static_03();
//		
//		s1.PI = 3.1;
//		System.out.println(s1.getPI()); // 3.1
//		System.out.println(s2.getPI()); // 3.14
//		
		// static은 new를 하지 않고 사용할 수 있는 방법
		System.out.println( Static_03.PI );
		System.out.println( Static_03.getPI() );
		
		System.out.println( Math.PI );
		System.out.println( Math.random() );
		
		test();
//		StaticExam se = new StaticExam();
//		se.test();
		
	}
	
	static void test() {
		System.out.println("테스트");
	}
//	void test() {
//		System.out.println("테스트");
//	}

}
