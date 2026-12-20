package class_01;

// public은 다른 패키지에서는 사용할 수 없고, 같은 폴더 내에 사용할 수 있도록
public class StudentExam {

	public static void main(String[] args) {
		
		// 새로운 Class 생성
		// 변수에 담는다고 하면 해당 Class Type을 써주면 됨
		// 같은 패키지에 있을 경우 다른 파일에 있는 Class를 import없이 사용할 수 있음
		Student s1 = new Student();
		Teacher t1 = new Teacher();
		
	}

}
