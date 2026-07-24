package com.ssafy.pjt;

import java.util.Arrays;

// 사람 목록을 관리할건데 > 싱글톤으로 만들자
public class PersonManager { // CRUD 메서드
	
	// 외부에서 생성하지 못하게 기본 생성자를 private로 바꾼다.
	private PersonManager() {
		
	}
	
	// 외부에서 생성할 수 없으니 나라도 가지고 있자.
	private static PersonManager manager = new PersonManager();
	
	// 외부에서 manager를 가져다 쓸 수 있도록 접근자를 만들어야겠다.
	// 외부에서 인스턴스를 생성할 수 없다. 미리 메모리에 올려두자
	// static 영역에서는 non-static 을 사용할 수 없다. -> 필드도 미리 메모리에 올려두자
	public static PersonManager getManager() {
		return manager;
	}
	
	// 사람 목록을 관리하자!
	private final int MAX_SIZE = 10; // 상수 처리(변하지 않는 수)
	private Person[] arr = new Person[MAX_SIZE];
	int size = 0; // 채울 위치가 되면서, 사람이 들어있는 수가 된다.
	
	// CRUD 기능 완성
	// 1. CREATE 기능(반환타입 1. void 2. boolean, String, int, Person)
	public void addPerson(Person p) {
		arr[size] = p;
		size += 1;
		// arr[size++] = p;

		
		// return;   void 라서 생략 가능함
	}
	
	// 2. READ 조회 (보통 2가지)
	// 2-1. 전체 조회
//	public Person[] getAll() {
//		return arr; // 해당 코드는 빈 박스들도 전부 다 반환 
//	}
	
	public Person[] getAll() {
		Person[] tmp = new Person[size];
		for(int i = 0; i < size; i++) {
			tmp[i] = arr[i]; // 얕은 복사
		}
		
		return tmp; // 실제 인간만큼의 배열을 생성하여 반환
		
//		return Arrays.copyOf(arr, size);
		
	}
	
	
	
	// 2-2. 상세 조회(고유식별자를 통한)
	// 동명이인이 없다고 가정했으므로 우리의 고유 식별자는 이름이 되겠다
	public Person getDetail(String name) {
		for(int i = 0; i < size; i++) {
			Person tmp = arr[i];
//			if(name.equals(tmp.getName()))
			if(tmp.getName().equals(name)) {
				return tmp;
			}
			
		} // 검색 for문
		
		return null;
	}
	
	
	// 2-3. 검색(검색내용) -> 선택하기 나름 여러개/1개
	
	// 3. UPDATE 수정 (반환타입 1. void 2. ...)
	// 수정 파라미터 수정할 객체, + 고유한 값도
	public boolean updatePerson(Person p) {
		for(int i = 0; i < size; i++) {
			// 이름이 고유하다고 했으므로 이름 비교
			if(arr[i].getName().equals(p.getName())) {
//				tmp = p; // 메모리 그림을 그려가면서 확인해볼것
				arr[i] = p;
				
//				arr[i].setAge(p.getAge());
//				arr[i].setMbti(p.getMbti());
				return true;
			}
		}
		return false; // 수정 못했다!
	}
	
	// 4. DELETE 삭제 (반환타입 1. void 2. ....)
	// 고유한 식별자가 인자로 주로 들어온다.
	public void remove(String name) {
		// 삭제
		for(int i = 0; i < size; i++) {
			if(arr[i].getName().equals(name)) {
				// 지운다 (앞으로 밀착) for문
			}
		}
		
		
		// 삭제 (순서가 중요치 않다면...) -> 해당 위치에 가장 마지막 친구를 갖다 놓겠다.
		for(int i = 0; i < size; i++) {
			if(arr[i].getName().equals(name)) {
//				arr[i] = arr[size-1];
//				size -= 1;
				arr[i] = arr[--size];
			}
			
		}
	}
	
	
}
