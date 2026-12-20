package override_03;

import melon_02.Song;

public class PhoneExam {

	public static void main(String[] args) {

		Phone phone1 = new Phone("010-1234-5678");
		Phone phone2 = new Phone("010-5678-1234");
		
		phone1.setPower(true);
		// phone1의 벨소리 바꾸기
		Song song = new Song("링마벨", "홍길동");
		phone1.ringtone(song);
		
		phone2.setPower(true);
		
		if(phone2.call( phone1.getNumber() )) {
			phone1.ring();
			phone1.recieve();
		}
		
		SmartPhone s1 = new SmartPhone("010-1111-1111");
		SmartPhone s2 = new SmartPhone("010-2222-2222");
		
		if(s2.call( s1.getNumber() )) {
			s1.ring();
			s1.recieve();
		}
		
		s1.message(s2.getNumber(), "자니?");
		s1.search("검색어");
		
	}

}
