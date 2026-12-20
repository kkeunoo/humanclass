package game_04;

// class에 final을 적용하면 내가 최종이기 때문에 상속 불가
//public final class Champ {
public class Champ {
	
	void attack() {
		System.out.println("기본 공격 합니다.");
	}
	
	// 메소드에 final을 적용하면 Override를 막아준다
//	final void move() {
	void move() {
		System.out.println("이동 합니다.");
	}
	
	void skill(String key) {
		if(key.equals("R")) {
			System.out.println("궁극기를 사용합니다.");
		} else if(key.equals("F")) {
			System.out.println("점멸을 사용합니다.");
		}
	}
	
	void recall() {
		System.out.println("마을로 귀환합니다.");
	}
}
