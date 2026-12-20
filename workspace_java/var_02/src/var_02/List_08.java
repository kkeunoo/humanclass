package var_02;

import java.util.ArrayList;
import java.util.List;

public class List_08 {

	public static void main(String[] args) {

		// 배열 선언, list[0]은 사용하지 못 함
		ArrayList list = new ArrayList();
		
		// 배열에 값 추가
		list.add(1);
		list.add("글씨");
		list.add(true);
		
		// 꺼내기, 무조건 get을 이용해서 가져와야 함
		System.out.println(list.get(0));
		System.out.println(list.get(1));
		System.out.println(list.get(2));
		
		// 크기
		System.out.println(list.size());
		
		// 반복문으로 list의 모든 내용을 출력하시오
		for(int i=0; i<list.size(); i++) {
			System.out.println(list.get(i));
		}
		// JAVA에서 객체는 Class기반, 모든것의 부모는 Object
		// 모든 것은 부모로 바뀔 수 있음
		// 오브젝트는 equals와 toString이 기본 내장되어 있기에 println에서 나옴
		for( Object obj : list ) {
			System.out.println(obj);
		}
		
		// indexOf : 리스트의 index반환, 없으면 -1
		// remove(객체) 또는 remove(인덱스)로 지울 수 있음
		
		// Object기 때문에 부모를 자식으로 바꾸면 형변환을 해줘야 함
//		int a = list.get(0);
//		int a = (int)list.get(0);
		
		// ArrayList에 들어가는 값 고정(제네릭, 타입을 제한시킬 수 있다)
		ArrayList<String> list2 = new ArrayList<String>();
		list2.add("문자");
//		list2.add(1);
		
		String b = (String)list.get(1);
		// list2는 String으로 지정해두었기 때문에 형변환 해주지 않아도 됨
		String c = list2.get(0); 
		
		// import java.util.List;
		// List는 ArrayList의 부모
		List list3 = new ArrayList();
		
//		list2.get(100);
		
	}

}
