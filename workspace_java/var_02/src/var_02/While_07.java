package var_02;

public class While_07 {

	public static void main(String[] args) {

		// while ±âº»Çü
		int i = 3;
		while(i < 10) {
			System.out.println(i);
			i++;
		}
		
		i = 3;
		do {
			System.out.println("do : "+i);
			i++;	
		} while (i < 10);
		
		System.out.println("--------------------------");
		i = 0;
		while(i < 10) {
			i++;
			if(i % 2 != 0) {
				continue;
			}
			System.out.println(i);
		}

	}

}
