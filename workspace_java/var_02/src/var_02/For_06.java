package var_02;

public class For_06 {

	public static void main(String[] args) {

		// for문의 형식
		// while(true)와 동일하게 사용할 수 있음
//		for(;;) {
//			
//		}
		
		for(int i=0; i<10; i++) {
			System.out.println(i);
		}
		
		// 0부터 10까지 모두 더하시오
		int result = 0;
		for(int i=0; i<11; i++) {
			result += i;
		}
		System.out.println(result);
		
		// 문제1_주사위 2개를 굴려서 나올 수 있는 모든 조합 출력
		for(int i=1; i<7; i++) {
			for(int j=1; j<7; j++) {
				System.out.println(i + "," + j);
			}
		}
	
		// 문제2_주사위 2개를 굴려서 나올 수 있는 모든 조합의 합 별로 출력
		for(int k=2; k<=12; k++) {
			System.out.print(k + ":");
			for(int i=1; i<7; i++) {
				for(int j=1; j<7; j++) {
					if(i+j == k) {
						System.out.printf("[%d, %d]", i, j);
					}
				}
			}
			System.out.println();
		}
		
		// 문제3_2번 문제의 조합을 중복 없이 같은 것은 한 번만 출력
//		int sum2 = 0;
//		int sum3[] = new int[50];
//		for(int i=1; i<7; i++) {
//			for(int j=1; j<7; j++) {
//				sum2 = i + j;
//				if(i <= j) {
//					System.out.println("---");
//					System.out.println(sum2 + " : "+ i + " , " + j);
//				}
// 				
//			}
//		}
//		
//		System.out.println(sum3);
		for(int k=2; k<=12; k++) {
			System.out.print(k + ":");
			for(int i=1; i<7; i++) {
				for(int j=i; j<7; j++) {
					if(i+j == k) {
						System.out.printf("[%d, %d]", i, j);
					}
				}
			}
			System.out.println();
		}		
		
		
		// 구구단
		System.out.println("--------------------------------");
		for(int i=2; i<10; i++) {
			System.out.print(i + "단 : ");
			for(int j=1; j<10; j++) {
//				System.out.print(i + " x " + j + " = " + (i*j) + " ");
				System.out.printf("[%d x %d = %d]", i, j, i*j);
			}
			System.out.println();
		}
		
		// 향상된 for문 (python의 in처럼 사용할 수 있음, js의 of)
		int[] score = {1,2,3,4,5};
		for(int s : score) {
			System.out.println(s);
		}

	}

}
