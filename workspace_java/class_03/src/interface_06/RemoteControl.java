package interface_06;

// 아래와 같은 특성이 있기 때문에 interface는 부모 전용으로 사용함
public interface RemoteControl {
	public static final int 보증기간 = 3;
	// interface의 경우
	// 모든 필드는 public static final (상수)
	// 그래서 생략할 수 있음
	String company = "휴먼전자";
	
	public abstract void powerOn();
	// 모든 메소드는 public abstract (추상) 메소드
	// 그래서 생략할 수 있음
	void powerOff();
	
	// abstract를 없애주는 default를 사용하면 사용하던 곳에서 override만 하면 됨
//	void mic(String text);
	default void mic(String text) {
		System.out.println(text + " 를 틀었습니다.");
	}
}
