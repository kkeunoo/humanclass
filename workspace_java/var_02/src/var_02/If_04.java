package var_02;

public class If_04 {

	public static void main(String[] args) {

		if(3 < 2) {
			System.out.println("3 < 2");
		} else if( 3 != 3 ) {
			System.out.println("3 != 3");
		} else {
			System.out.println("else");
		}
		
		if (3 > 2) 
			System.out.println("3 > 2");
		
		if (3 > 2) System.out.println("3 > 2");
		else	   System.out.println("거짓");
		
		int a = 3;
		// 문제1 a를 홀, 짝 출력하시오.
		if (a % 2 == 1) {
			System.out.println("홀");
		} else {
			System.out.println("짝");
		}
		
		double rand = Math.random();
		int min = 3;
		int max = 7;
		// 문제2 rand의 결과가 min~max로 나오게 하시오
//		int result = (int)((rand * (max + 1)) + min); // 3,4,5,6,7,8,9,10
		
//		System.out.println((int)(rand * min));
		
//		System.out.println(result);
		// 1단계 : 0~7까지만 나오게
		System.out.println(rand * (max + 1));
		// 2단계 : 3~10까지만 나오게
		System.out.println(rand * (max + 1) + min);
		// 3단계 : 3~7까지만 나오게
//		System.out.println((int)(rand * (min * (min + max)) / max + min));
		System.out.println((int)(rand * ((max - min) + 1) + min));
		
		rand = (Math.random() * 10000) % 5 + min;
		rand = (Math.random() * 10000) % ((max - min) + 1) + min;
		System.out.println((int)rand);
		
		int num = 3;
		int num2 = 0;
		if(num2 != 0) {
			if(num / num2 == 0) {
				System.out.println("참");
			} else {
				System.out.println("거짓");
			}
		}
		
		// and로 묶었을 때 false를 만나면 끝나기 때문에 에러가 안 남
		if((num2 != 0 && num / num2 == 0)) {
			System.out.println("참");
		} else {
			System.out.println("거짓");
		}
	}

}
