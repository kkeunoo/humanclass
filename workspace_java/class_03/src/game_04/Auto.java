package game_04;

public class Auto {

	void run(Champ champ) {
		champ.attack();
		champ.move();
		champ.skill("F");
		champ.skill("R");
		champ.recall();
		
		// instanceof 는 해당 객체의 일부분인지 확인
//		if(champ instanceof VI) {
//			VI vi = (VI)champ;
//		} else if (champ instanceof Jax) {
//			Jax jax = (Jax)champ;
//		}
	}
	
}
