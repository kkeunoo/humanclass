package abstract_05;

// abstract를 abstract로 받으면 다음 자식에게 넘길 수 있음
//public abstract class Keunuk extends Student {
public class Keunuk extends Student {

	@Override
	void study() {
		System.out.println("콧물을 아껴야겠다");
	}

}
