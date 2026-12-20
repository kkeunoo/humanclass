package game_04;

public class LOL_Exam {

	public static void main(String[] args) {

		VI 바이 = new VI();
		바이.move();
		바이.skill("R");
		
		Jax jax = new Jax();
		jax.move();
		
		// 같은 Champ를 상속 받았기 때문에 Auto와 같이 사용 가능
		// 부모에게 넣었을 때 자식이 Override한 것이 실행 됨
		// 부모가 자식으로 형변환 될 때는 앞에 써주지 않아도 자동 형변환 됨 (ex int > long)
		Champ champ1 = 바이;
		Champ champ2 = jax;
		
		champ1.move();
		champ2.move();
		
		Auto auto = new Auto();
		auto.run(바이);
		auto.run(jax);
		
		// 다시 자식의 형태로 변환하고 싶다고 하면 형변환을 써주면 됨
//		VI vi2 = (VI)champ2; // jax는 VI타입으로 형변환 불가
		VI vi2 = (VI)champ1;
		vi2.징크스랑놀기();
	}

}
