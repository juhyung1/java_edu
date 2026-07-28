package list;

import java.util.LinkedList;
import java.util.List;

// List : 중복 O, 순서 O
public class List01_ArrayList {
	public static void main(String[] args) {
		LinkedList<String> names1 = new LinkedList<String>();
		List<String> names2 = new LinkedList<>();
		
		names2.add("유예린");
		names2.add("김예진");
		names2.add("진유진");
		names2.add(1, "김지원");
		
		System.out.println(names2);
		
		for(String name : names2) {
			System.out.println(name);
		}
		
		System.out.println(names2.size());
		
//		// names2 를 전부 비우고싶다
//		names2.clear();
//		names2 = new ArrayList<>();
		// 반복문을 사용하면서 remove()
		
		// 실시간으로 당겨지면서 size의 변화가 일어나서 다 안지워짐
		// 0번 인덱스 지우고 i는 1이 되는데 김예진 진유진 김지원 인덱스가 각각 0 1 2로 당겨짐
		// 이 상태로 i는 1(1번 인덱스 값 삭제)
//		for(int i = 0; i < names2.size(); i++ ) {
//			names2.remove(i);
//		}
//		System.out.println(names2);
		
		for(int i = names2.size() -1 ; i >= 0; i--) {
			names2.remove(i);
		}
		System.out.println(names2);
		
//		names2.set(1, "양");
		
		System.out.println(names2.isEmpty());
		
		
		
		
		
	}

}
