package var_02;

public class Op_02 {

	public static void main(String[] args) {
		
		int x = 10;
		
		x++;
		System.out.println("x : "+ x); // 11
		
		++x;
		System.out.println("x : "+ x); // 12
		
		x = 10;
		// x가 10인걸 더한뒤에 사용하기 때문에 y는 11이 나옴
		int y = ++x;
		System.out.println("y : "+ y); // 11
		
		x = 10;
		// x가 10인걸 사용하고나서 더하기 때문에 y는 10이 나옴
		y = x++;
		System.out.println("y : "+ y); // 10
		System.out.println("x : "+ x); // 11
		
		x = 10;
		y = x++ + ++x; // 10 + 12
		System.out.println(y);
		
		x = 10;
		y = x++ * --x / ++x - x--;
		// 10 * 10 / 11 - 11
		System.out.println("x : "+ x +", y : "+ y);
		
		x = 10;
		y = x++ + --x / ++x - x--;
		// 10 + (9 / 10) - 11
		System.out.println("x : "+ x +", y : "+ y);
		
		x = 0;
		System.out.println(x++);
		System.out.println(x++);
		System.out.println(x++);
		
		double a = 7.3;
		int b = 2; // 0으로 나눌 경우 Infinity
		System.out.println(a / b);
		
		int c = 149;
		// 문제1 10의 자리만 출력하시오
		int result = (c % 100) / 10;
		System.out.println("문제1 : "+ result);
		
		// 부동소수점 때문에 0.1과 0.1은 같지 않을 수 있음
		// 소수점은 근사치로 계산됨. 그나마 같은 타입일 경우엔 같을 수 있음
		float d = 0.1f;
		double e = 0.1;
		System.out.println(d == e); // false
		
		// String은 Class이고 == 은 주소값을 비교함
		// 단, String은 같은 글씨면 다른 곳에 넣지 않고 같은 영역에 둠
		String s1 = "s1";
		String s2 = "s1";
		// 문자열 비교는 무조건 .equals로 한다
//		System.out.println( s1 == s2 );
		System.out.println( s1.equals(s2) );
		System.out.println( "s1".equals(s2) );
		
		// 문제2
		// 빼빼로데이에 빼빼로를 15% 할인한다.
		// 원래 가격은 8,000원
		// 그렇다면 할인 된 가격은?
		double sale = 0.15;
		int rtx5060 = 1200000;
		double price = rtx5060 * (1 - sale);
		
		System.out.println("문제2 : "+ price);
		
		// 문제3
		// v1 / v2의 결과를 소수점 3번째까지 출력하시오 // 1.25944584 - 0.00044584
		double v1 = 1000;
		double v2 = 794.0;
		double v3 = v1 / v2 * 1000 ;
//		System.out.println("v3 : "+v3);
		
		int v4 = (int)v3;
//		System.out.println(v4);
		double v5 = v4 / 1000.0;
		System.out.println("문제3 : "+ v5);
		
		// 문제4 삼항연산자
		int score = 70;
//		String grade = (score >= 90) ? "A학점" : "B학점";
//		System.out.println(grade);
		
		// 90이상 : A
		// 80이상 : B
		// 그 외 : C
		String upgrade = (score >= 90) ? "A학점" : (score >= 80) ? "B학점" : "C학점";
		System.out.println("문제4 : "+ upgrade);
		
		
	}

}
