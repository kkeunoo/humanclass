package abstract_05;

import java.util.ArrayList;
import java.util.List;

// abstract(추상) 클래스
// 부모 전용 클래스라서 new 할 수 없다
// abstract 메소드를 가질 수 있다
public abstract class Student {

	List skills = new ArrayList();
	
	Student() {
		System.out.println("Student 생성자 실행");
	}
	
	void eat() {
		System.out.println("우걱 우걱 밥 먹는다");
	}
	
	// 추상 메소드
	// abstract 메소드는 {}(실행블럭)이 있으면 안 된다
	// 나는 구현하지 않는다
	// 자식이 무조건 Override 하여 구현하도록 떠넘긴다
//	abstract void study() {}
	abstract void study();
	
}
