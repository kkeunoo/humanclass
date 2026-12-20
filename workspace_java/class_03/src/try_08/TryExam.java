package try_08;

import java.io.FileInputStream;
import java.io.IOException;

public class TryExam {

	// throws는 에러가 발생하면 main을 실행하는 주체에게 넘겨줌 (JVM)
	public static void main(String[] args) throws Exception {

		FileInputStream fis = null;
		
		/*
		 * java.io.FileNotFoundException: c:\test.txt (??d?? Æ???; ?; ¼? ¾ø)
					at java.base/java.io.FileInputStream.open0(Native Method)
					at java.base/java.io.FileInputStream.open(FileInputStream.java:219)
					at java.base/java.io.FileInputStream.<init>(FileInputStream.java:157)
					at java.base/java.io.FileInputStream.<init>(FileInputStream.java:112)
					at try_08.TryExam.main(TryExam.java:15)
					
			위 에러를 보면 아래부터 위로 실행이 되기 때문에 StackTrace는 후입선출이라는 것
		 */
		try {
			// 파일이 없을 수도 있으니 무조건 try/catch로 묶어줘야 함
			fis = new FileInputStream("c:\\test.txt");
			System.out.println("뭔가 함");
			
		} catch(Exception e) {
			// 큐, 스택의 '스택' 후입선출
			e.printStackTrace();
			
		} finally {
			if(fis != null) {
				// close하다 에러 날 수 있으니 이것도 try/catch로 묶어줘야 함
				try {
					fis.close();
				} catch(IOException e) {
					e.printStackTrace();
				} catch(Exception e) {
					e.printStackTrace();
				}
			}
		}
		
		// 아래처럼 코딩 시 close()를 대신해줌 단, try() 안에 적어주어야 함
		// closable을 가지고 있는 자식들임
		try(
			FileInputStream fis2 = new FileInputStream("c:\\test.txt");	
		) {
			System.out.println("뭔가 함");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		throw new Exception("내가 만든 에러");
		
	}

}
