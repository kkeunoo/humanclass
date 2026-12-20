package var_02;

// Ctrl + Shift + O 로 하면 자동으로 import해줌 (이클립스 한정)
import java.util.Scanner;

public class Switch_05 {

	public static void main(String[] args) {
		
		// input처럼 Scanner로 사용할 수 있음 (실무에서는 주로 사용하지 않음)
		System.out.print("숫자를 입력하세요 : ");
		Scanner scan = new Scanner(System.in);
		int a = scan.nextInt(); // nextInt는 int로 형변환 해주는 것, 문자열은 next로 받음
		System.out.println("a : "+ a);
		
		switch(a) {
			case 1 :
				System.out.println("a는 1이다.");
				break;
			case 2 :
				System.out.println("a는 2이다.");
				break;
			default :
				System.out.println("그 외");
		}
		
		// 사용가능 : byte, char, short(2byte), int, String
		// 사용불가 : boolean, long, float, double
		switch(a) {
			case 12: 
			case 1: 
			case 2: 
				System.out.println("겨울");
				break;
			case 3:
			case 4:
			case 5:
				System.out.println("봄");
				break;
		}
	}

}
