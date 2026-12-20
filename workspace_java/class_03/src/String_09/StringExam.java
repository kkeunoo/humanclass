package String_09;

public class StringExam {

	public static void main(String[] args) {

		String s = "영일이삼사오육칠팔구삼사";
		
		char c = s.charAt(3);
		System.out.println(c);
		
		System.out.println(s.length());
		
		int i = s.indexOf("삼사");
		System.out.println(i);
		
		// lastIndexOf는 뒤에서부터 문자열 검사
		int i2 = s.lastIndexOf("삼사");
		System.out.println(i2);
		
		// indexOf를 사용하지 않고 구현하시오
		String email = "jkw200@naver.com";
		// [@]하나, [.]하나 이상 있으면 "이메일 맞음", 하나라도 없으면 "이메일 아님"
		
		// 방법1
		int cnt = 0;
		for(i=0; i<email.length(); i++) {
			char check = email.charAt(i);
			
			if(check == '@') {
				cnt++;
			} else if(check == '.') {
				cnt++;
			}
		}
		
		if(cnt == 2) {
			System.out.println("이메일 맞음");
		} else {
			System.out.println("이메일 아님");
		}
		
		// 방법2
		if(email.indexOf("@") != -1 && email.indexOf(".") != -1) {
			System.out.println("이메일 맞음");
		} else {
			System.out.println("이메일 아님");
		}
		
		// Java에서 Replace는 모두를 바꿔줌, 원본은 바꾸지 않음
		String s2 = s.replace("삼사", "34");
		System.out.println(s);
		System.out.println(s2);
		
		s2 = s.substring(5,8);
		System.out.println(s2);
		
		s2 = s.substring(5);
		System.out.println(s2);
		
//		String[] s3 = s.split("[.]"); // Split시 .은 정규표현식 의미가 있어 []를 써줘야 함
		String[] s3 = s.split("삼");
		for(String a : s3) {
			System.out.println(a);
		}
		
		
	}

}
