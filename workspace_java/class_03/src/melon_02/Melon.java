package melon_02;

import java.util.ArrayList;
import java.util.List;

public class Melon {

	// 필드
//	Song[] songs = new Song[0];
	List<Song> songs = new ArrayList<Song>();
	
	// 생성자
	
	// 메소드
	/**
	 * 목록 보여주기
	 * 메소드명 : showList
	 * @param 
	 * - int count 보여 줄 갯수
	 * 
	 * @return
	 * - void
	 * 
	 * songs의 내용 count 만큼만 필요한 정보만 출력하기
	 */
	
	void showList(int count) {
		// 방어코딩
		// songs의 크기보다 count가 큰 경우
		if(count > songs.size()) {
			count = songs.size();
		}
		
		for(int i=0; i<count; i++) {
			Song song = songs.get(i);
			System.out.println("title : " + song.title);
			System.out.println("singer : " + song.singer);
		}
	}
	
	/**
	 * 곡 추가
	 * 받은 Song을 songs에 add
	 * 단, 제목과 가수가 같으면 추가하지 않는다
	 * 
	 * 메소드명 : addSong
	 * @param
	 * - Song
	 * 
	 * @return
	 * - boolean추가 성공 여부
	 */
	boolean addSong(Song song) {
		boolean result = false;
		
		if(this.songs.size() == 0) {
			songs.add(song);
			result = true;
			
		} else {
			for(int i=0; i<this.songs.size(); i++) {
				Song s = songs.get(i);
				
				// String이기 때문에 equals로 비교
				if(!(s.title.equals(song.title) 
						&& s.singer.equals(song.singer))) {
					
					songs.add(song);
					result = true;
				} 
			}
		}
		
		return result;
	}
	
	void playAll() {
		for(int i=0; i<this.songs.size(); i++) {
//			Song s = songs.get(i);
//			s.play();
			// 제네릭에서 Song을 형지정해주었기 때문에 play()를 사용할 수 있음
			songs.get(i).play();
		}
	}
}




