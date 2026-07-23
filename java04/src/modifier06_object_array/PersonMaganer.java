package modifier06_object_array;

// 싱글턴 패턴
public class PersonMaganer {
	private Person[] personArr = new Person[100];
	
	// 1. 외부에서 만들 수 있으니까 목록이 2개 생겨버린다
	// 기본 생성자 막기
	private PersonMaganer() {
		
	}
	
	// 2. 생성이 불가능하니 나라도 만들어야겠다
	private static PersonMaganer manager = new PersonMaganer();
	
	// 3. 필드가 private 이라서 외부에서 접근할 수 없다
	// 접근자를 만들어주자

//	public PersonMaganer getManager() {
//		return manager;
//	}
	
	// 4. 인스턴스 메서드는 접근할 수 없으니 static 메서드로 바꾸자
	// 5. 스태틱 영역은 non-static 영역 접근 불가
	public static PersonMaganer getManager() {
		return manager;
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
