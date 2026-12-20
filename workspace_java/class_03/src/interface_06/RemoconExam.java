package interface_06;

public class RemoconExam {

	public static void main(String[] args) {

		Tv tv = new Tv();
		tv.powerOn();
		
		// 부모가 2개이기 때문에 각각의 부모로 형변환이 가능
		RemoteControl rc = tv;
		OTT ott = tv;
		
	}

}
