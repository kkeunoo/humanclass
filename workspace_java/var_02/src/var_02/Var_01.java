package var_02;

public class Var_01 {

	/**
	 * JAVA DOC주석
	 * @param args
	 */
	public static void main(String[] args) {
		
		// 한 줄 주석
		/*
		 * 여러 줄 주석
		 * 범위 주석
		 */
		
		int a;
		a = 10;
		
		int b = 20;
		
		// syso 하고 Ctrl + Space 자동완성
		System.out.print(a);
		// println은 끝에 \n을 붙이는 것과 같음
		System.out.println(b);
		
		System.out.println(a + "," + b);
		
//		b = 3.5;
//		b = "a";
		
		// char는 유일하게 ''가 들어갈 수 있음, 한 글자만
		char c1 = 'A';
		System.out.println("c1 : "+ c1);
		
		// char ASCII코드로 저장되기 때문에 숫자로 써도 변경 됨
		char c2 = 65;
		System.out.println("c2 : "+ c2);
		
		char c3 = 65 + 3;
		System.out.println("c3 : "+ c3);
		
		// long에 22억을 그대로 넣으면 int로 인식해서 뒤에 L을 붙여야 함
		long l1 = 2200000000L;
		long l2 = 30; // int의 범위 내에 있다면 그냥 써도 됨
		
		String s1 = "정근욱";
		System.out.println("s1 : "+ s1);
	
		// 문자열 안에 "를 넣고 싶으면 \로 탈출문자로 사용 가능
		String s2 = "정\"근\"욱";
		System.out.println("s2 : "+ s2);
		
		String s3 = "정\n근\t욱";
		System.out.println("s3 : "+ s3);
		
		System.out.println("글씨" + 3);
		System.out.println("글씨" + 3 + 2);
		System.out.println("글씨" + (3 + 2));
		System.out.println("글씨" + 3 * 2);
		
		System.out.println(2 + 3 + "글씨");
		
		// float은 뒤에 f를 붙여줘야 함
		float f1 = 3.14f;
		double d1 = 3.14;
		
		boolean stop = true;
		boolean start = false;
		
		System.out.println("stop : "+ stop);
		
		// 문제1
		// 내 나이를 저장하고 출력하시오
		int age = 30;
		System.out.println("문제1 : "+ age);
		
		// 문제2
		// 운전면허가 있다 없다를 저장하고 출력하시오
		String license = "운전면허 보유";
		boolean have = true;
		System.out.println("문제2 : "+ license + have);
		
		// 문제3
		// 1평은 3.3제곱미터입니다
		// 5평이 몇 제곱미터인지 계산해서 저장하고 출력하시오
		double pyeong = 3.3;
		int value = 5;
		System.out.println("문제3 : "+ pyeong * value + "평");
		
		// 문제4
		// 두 변수 x, y에 각각 숫자를 넣고 
		// 출력 결과 : "3 > 4의 결과는 false 입니다."
		int x = 15;
		int y = 7;
		boolean result = x > y;
		System.out.println("문제4 : "+ x + " > " + y + "의 결과는 " + result + "입니다.");
		
		// 문제5
		// 회식비 78,500원이 나왔고
		// 참석인원은 3명, 인당 얼마인지?
		// 5-1 : 인당 원 단위 까지 출력
		// 5-2 : 만원 단위 까지만 출력 (천원 단위로 수정)
		// 5-3 : 나머지는 주최자가 낸다. 그럼 주최자가 낼 돈은?
		int total_price = 78500;
		int unit = 1000;
		int members = 15;
		
		int member_split = total_price / members;
		int member_pay = ((total_price / members) / unit) * unit;
		
		System.out.println("문제5-1 : "+ member_split + "원");
		System.out.println("문제5-2 : "+ member_pay + "원");
//		System.out.println("문제5-3 : "+ ((total_price - (member_pay * members)) + member_pay) + "원");
		System.out.println("문제5-3 : "+ (total_price - (member_pay * (members - 1))) + "원");
		
		// 문제6
		String left = "국밥";
		String right = "돈까스";
		String temp = "";
		
		temp = left;
		left = right;
		right = temp;
		
		System.out.println("문제6 : ");
		System.out.println("left > "+ left); // 돈까스
        System.out.println("right > "+ right); // 국밥
        
        int i1 = 10;
        long i2 = (long)i1;
        i2 = i1; // 생략가능
        
//        i1 = i2; // 생략불가능
        i1 = (int)i2;
        
        i2 = 2200000000L;
        i1 = (int)i2;
        System.out.println("i1 : "+ i1); // i1 : -2094967296
        // 8byte가 4byte로 가다 보니까 앞이 잘려서 맨 앞이 1이기에 '-'로 표시됨
        
        // 큰 것을 작은 것에 넣을 때 형변환 해줘야 함
        float ff1 = 1.23f;
        double ff2 = ff1;
        ff1 = (float)ff2;
        
        // 값을 넘어가면 최대치까지만 들어가고 잘림, 다만 에러가 나지 않음
        int i3 = 2100000000;
        int i4 = i3 * 3;
        System.out.println("i4 : "+ i4);
        
        int i5 = 10;
        double i6 = i5;
        
        int i7 = 33;
        int i8 = 10;
        double i9 = i7 / i8;
        // 3.3이 아니라, int / int기 때문에 int값인 3이 들어감
        System.out.println("i9 : "+ i9);
        
        double d2 = 10 / 4;
        System.out.println("d2 : "+ d2);
        
        // double과 연산하는 int는 무조건 double이 된다
        double d3 = 10.0 / 4;
        System.out.println("d3 : "+ d3);
        
        double d4 = (double)10 / 4;
        
        // String은 int로 형변환이 되지 않음
        String s4 = "123";
//        int ii1 = (int)s4; 
        
        int ii1 = Integer.parseInt(s4);
        System.out.println("ii1 + 1 : "+ (ii1 + 1));
        
        int ii2 = 0xFF;
        System.out.println("ii2 : "+ ii2);
		
	}

}
