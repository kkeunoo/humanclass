package var_02;

public class Type_03 {

	public static void main(String[] args) {

		// StringBuffer 라는 Class 생성
		// 보통 A와 B를 합치면 A, B가 생기고 AB가 생겨 메모리를 많이 차지하는데
		// append를 사용할 경우 추가로 메모리가 생기지 않도록 합쳐짐
		StringBuffer sb = new StringBuffer();
		sb.append("A");
		sb.append("B");
		sb.append("C");
		System.out.println("sb : "+ sb);
		
		// StringBuffer를 String으로 형변환 할 때 사용
		String s1 = sb.toString();
		System.out.println("s1 : "+ s1);
		
		// 배열 타입
		int a1[]; // C언어 스타일
		int[] a2; // JAVA 스타일
		// list[int] // Python 스타일
		int[][] a3; // 2차원 배열
		
		// null : 참조가 없는 상태값이기에 기본타입에는 null을 넣을 수 없다
		// 참조 타입에는 null의 상태로 바꿀 수 있다.
		// int는 주소값이 들어가는 자리에 값이 들어가기 때문에, null이 성립할 수 없음
//		int a = null; // 사용할 수 없음
		a1 = null; 
		
		// 배열 선언 첫 번째 방법
		// 배열은 순서를 가지고 꺼내 쓸 수 있기에 사용
		int[] a4 = new int[30]; // 사이즈를 선언해서 메모리에 자리를 만들어 둠
		a4[0] = 10;
		a4[1] = 20;
		System.out.println("a4[0] : "+ a4[0]);
		System.out.println("a4 : "+ a4); // [I@4aa8f0b4 [:배열, I:자료형, 주소를 해쉬화 해서 나옴
		
//		int b = a4[0];
//		a4[2] = null; // integer라서 null 불가
		
		String[] str = new String[5];
		
		// 배열 선언 두 번째 방법
		// 값을 알고 있을 때 넣어두면 사이즈를 자동으로 맞춤
		int[] a5 = new int[] {1,2,3,4};
		System.out.println("a5[2] : "+ a5[2]);
		
		int[] a6 = {1,2,3,4};
		System.out.println("a6[2] : "+ a6[2]);
		System.out.println("a6.length : "+ a6.length);
//		System.out.println("a6[100] : "+ a6[100]);
		
		// 문제
		int[] a = {1,2,3,4,5};
		
		int result = 0;
		for(int i=0; i<a.length; i++) {
			System.out.println(a[i]);
			result += a[i];
		}
		System.out.println(result);
		
		// 이차원 배열
		int[] floor1 = new int[10];
		int[] floor2 = new int[10];
		int[] floor3 = new int[10];
		
		int[][] 백자 = new int[3][10];
		System.out.println(백자);
		System.out.println(백자.length);
		// 1층의 개수를 출력하시오
		System.out.println(백자[0].length);
		
		// 숫자 관련 된 것은 기본값이 '0'이다. 0 or null or false
		System.out.println(백자[0][0]);
		
		// 직접 값을 넣을 땐 달라도 상관 없다.
		int[][] 백자2 = { 
				{11,12},
				{21,22,23},
				{31,32,33,34}
			};
		System.out.println("----------------------");
		// 백자2의 모든 내용을 출력하시오
		for(int i=0; i<백자2.length; i++) {
			for(int j=0; j<백자2[i].length; j++) {
				System.out.println(백자2[i][j]);
			}
		}
		
		int[] b = {7,12,8,5};
		int[] c = new int[b.length] ;
//		System.out.println(c.length);
		// c 배열에 b배열의 reverse 값이 들어가게.
		System.out.println("----------------------");
		for(int i=0; i<b.length; i++) {
//			System.out.println(i);
//			System.out.println(b.length-i-1);
			
			c[i] = b[b.length-i-1];
			
			System.out.println(c[i]);
		} 
		
		System.out.println("----------------------");
		// b의 마지막에 3을 추가한 배열 d를 만들어서 출력하시오
		int[] d = new int[b.length + 1];
//		System.out.println(b.length);
//		System.out.println(d.length); 
		
		// d[0] = b[0] 
		// d[1] = b[1] 
		// d[2] = b[2] 
		// d[3] = b[3] 
		// d[4] = 3
		
		for(int i=0; i<b.length; i++) {
			d[i] = b[i];
		}
		d[d.length-1] = 3;
		
		for(int j=0; j<d.length; j++) {
			System.out.println(d[j]);
		}
		
		System.out.println("----------------------");
		int[] e = new int[b.length + 1];
		e[0] = 3;
//		System.out.println(d[0]);
		// d[0] = 3
		// d[1] = b[0]
		// d[2] = b[1]
		// d[3] = b[2]
		// d[4] = b[3]
		for(int i=1; i<d.length; i++) {
			e[i] = b[i-1];
		}
		for(int j=0; j<d.length; j++) {
			System.out.println(e[j]);
		}
		
		// e중에 홀수의 개수는?
		int cnt = 0;
		for(int i=0; i<e.length; i++) {
			if(e[i] % 2 == 1) {
				cnt++;
			}
		}
		System.out.println("홀수의 개수는 : "+cnt);
		
		System.out.println("----------------------");
		// b의 2번 자리에 3을 추가한 배열 f를 만드시오
		int[] f = new int[b.length+1];
		
		int idx = 2;
		int value = 3;
		
		// f[0] = b[0]
		// f[1] = b[1]
		// f[2] = 3
		// f[3] = b[2]
		// f[4] = b[3]
		// int[] b = {7,12,8,5};
		if(idx < f.length) {
			for(int i=0; i<f.length; i++) {
				if(i < idx) {
					f[i] = b[i];
				} else if (i == idx) {
					f[i] = value;
				} else {
					f[i] = b[i-1];
				}
				
				System.out.println(f[i]);
			}
		} else {
			System.out.println("길이보다 idx가 큽니다.");
		}
		
//		System.out.println("----------------------");0
//		// 임시 비밀번호를 만들거다. 총 10자리
//		// 대문자 하나, 소문자 하나, 숫자 하나 이상으로 구성
//		// HINT : 아스키코드, char
//		char[] pw = new char[10];
//		System.out.println(pw.length);
//		
////		boolean flag = true;
////		int[] temp = new int[10];
////		for(int i=0; i<10; i++) {
////			int rand_idx = (int)(Math.random() * ((3 - 1) + 1) + 1);
////			
////			temp[i] = rand_idx;
////			
////			if(!(temp[i] == 1)) {
////				flag = false;
////			} else if (!(temp[i] == 2)) {
////				flag = false;
////			} else if (!(temp[i] == 3)) {
////				flag = false;
////			} else {
////				flag = true;
////			}
////			
////			System.out.print(temp[i]);
////		}
////		System.out.println(flag);
//		
//		System.out.println("----------------------");
//		
//		for(int i=0; i<pw.length; i++) {
////			int rand_idx = (int)(Math.random() * ((3 - 1) + 1) + 1);
//			int rand_idx = (int)(Math.random() * 4);
////			System.out.println(rand_idx);
//			
//			int pw_rand_big = (int)(Math.random() * ((90 - 65) + 1) + 65);
////		System.out.println(pw_rand_big);
//			int pw_rand_small = (int)(Math.random() * ((122 - 97) + 1) + 97);
////		System.out.println(pw_rand_big);
//			int pw_rand_num = (int)(Math.random() * ((57 - 48) + 1) + 48);
////		System.out.println(pw_rand_num);
//			
//			char big = (char)pw_rand_big;
////			System.out.println(big);
//			char small = (char)pw_rand_small;
////			System.out.println(small);
//			char num = (char)pw_rand_num;
////			System.out.println(num);
//			// System.out.println((int)(rand * ((max - min) + 1) + min));
//			
//			if(rand_idx == 1) {
//				pw[i] = big;
//			} else if (rand_idx == 2) {
//				pw[i] = small;
//			} else {
//				pw[i] = num;
//			}
//			
////			System.out.println(65 <= pw[i] && pw[i] <= 90);
////			System.out.println(97 <= pw[i] && pw[i] <= 122);
////			System.out.println(48 <= pw[i] && pw[i] <= 57);
//			
////			if(!(65 <= pw[i] && pw[i] <= 90)) {
////				pw[i] = big;
////			} else if (!(97 <= pw[i] && pw[i] <= 122)) {
////				pw[i] = small;
////			} else if (!(48 <= pw[i] && pw[i] <= 57)) {
////				pw[i] = num;
////			} else {
////				if(rand_idx == 1) {
////					pw[i] = big;
////				} else if (rand_idx == 2) {
////					pw[i] = small;
////				} else {
////					pw[i] = num;
////				}
////				
////			}
//			System.out.print(pw[i]);
//			
//
//			
////			if((65 <= pw[i] && pw[i] <= 90) && (97 <= pw[i] && pw[i] <= 122) && (48 <= pw[i] && pw[i] <= 57)) {
////				System.out.println(((65 <= pw[i] && pw[i] <= 90) && (97 <= pw[i] && pw[i] <= 122) && (48 <= pw[i] && pw[i] <= 57)));
////			}
////			System.out.print(pw[i] == big);
////			System.out.print(pw[i] == small);
////			System.out.print(pw[i] == num);
//			
//		}
//		
//		boolean big_flag = false;
//		boolean small_flag = false;
//		boolean num_flag = false;
//		for(int i=0; i<pw.length; i++) {
//			
//			if(65 <= pw[i] && pw[i] <= 90) {
//				System.out.println(65 <= pw[i] && pw[i] <= 90);
//				System.out.println("BIG있음 : "+ pw[i]);
//				big_flag = true;
//			} else if(97 <= pw[i] && pw[i] <= 122) {
//				System.out.println(97 <= pw[i] && pw[i] <= 122);
//				System.out.println("SMALL있음 : "+pw[i]);
//				small_flag = true;
//			} else if(48 <= pw[i] && pw[i] <= 57) {
//				System.out.println(48 <= pw[i] && pw[i] <= 57);
//				System.out.println("NUM있음 : "+pw[i]);
//				num_flag = true;
//			}
//		}
//
//		System.out.println("BIG FLAG : "+big_flag);
//		System.out.println("SMALL FLAG : "+small_flag);
//		System.out.println("NUM FLAG : "+num_flag);
//		
// 	}
		
		// 최종 문제풀이 
		// 임시 비밀번호를 만들거다. 총 10자리
		// 대문자 하나, 소문자 하나, 숫자 하나 이상으로 구성
		// HINT : 아스키코드, char
		System.out.println("----------------------");
		char[] pw = new char[10];
//		System.out.println(pw.length);
		
		// 대문자, 소문자, 숫자의 개수를 카운팅하기 위한 변수
		int big_cnt = 0;
		int small_cnt = 0;
		int num_cnt = 0;
		
		System.out.print("임시 비밀번호 : ");
		// 비밀번호 길이가 최소 4자리 이상인 경우에만 if 안으로 진행
		if(pw.length >= 4) {
			for(int i=0; i<pw.length; i++) {
				// Random으로 idx를 받아 1일경우 big, 2일경우 small, 3일경우 num
				int rand_idx = (int)(Math.random() * 3 + 1);
//				System.out.print(rand_idx);
				
				// ASCII 코드표를 보고 해당 범위 내에서만 값이 나오도록 지정
				// 대문자 알파벳 : 65~90 / 소문자 알파벳 : 97~122 / 숫자 : 48~57
				int pw_rand_big = (int)(Math.random() * ((90 - 65) + 1) + 65);
				int pw_rand_small = (int)(Math.random() * ((122 - 97) + 1) + 97);
				int pw_rand_num = (int)(Math.random() * ((57 - 48) + 1) + 48);
				
				// Random으로 생성한 ASCII 코드 값을 char로 변환해서 문자열 생성
				char big = (char)pw_rand_big;
				char small = (char)pw_rand_small;
				char num = (char)pw_rand_num;
				
				// 마지막 3자리를 제외한 나머지 자리는 랜덤으로 생성
				if(i < pw.length-3) {
					if(rand_idx == 1) {
						pw[i] = big;
						big_cnt++;
					} else if (rand_idx == 2) {
						pw[i] = small;
						small_cnt++;
					} else {
						pw[i] = num;
						num_cnt++;
					}
				// 마지막 3자리에서 부족한 문자 유형이 있으면 생성
				} else {
					// big(대문자 알파벳) 카운팅이 1보다 작을 때 대문자 추가
					if(big_cnt < 1) {
						pw[i] = big;
						big_cnt++;
					
					// small(소문자 알파벳) 카운팅이 1보다 작을 때 소문자 추가
					} else if (small_cnt < 1) {
						pw[i] = small;
						small_cnt++;
					
					// num(숫자) 카운팅이 1보다 작을 때 숫자 추가
					} else if (num_cnt < 1) {
						pw[i] = num;
						num_cnt++;
					
					} else {
						// 그 외 카운팅이 모두 검증되었을 때 나머지 랜덤 값 추가
						if(rand_idx == 1) {
							pw[i] = big;
							big_cnt++;
						} else if (rand_idx == 2) {
							pw[i] = small;
							small_cnt++;
						} else {
							pw[i] = num;
							num_cnt++;
						}
					}
				}
				// 제대로 생성 되었는지 pw배열 출력
				System.out.print(pw[i]);
				
			}
			// 카운팅 잘 나오는지 추가 검증 (10개 배열이므로, 10이 나와야 함)
			System.out.println();
			System.out.println("--------체크구간--------");
			System.out.println("big_cnt : "+big_cnt);
			System.out.println("small_cnt : "+small_cnt);
			System.out.println("num_cnt : "+num_cnt);
			System.out.println("Total Cnt : "+ (big_cnt + small_cnt + num_cnt));
			System.out.println("배열의 길이와 같은지 비교 : "+ ((big_cnt + small_cnt + num_cnt) == pw.length));
		// 배열 길이가 4미만일 경우 안내문구 출력
		} else {
			System.out.println("비밀번호는 4자리 이상으로 구성되어야 합니다.");
		}
		
 	}

}
