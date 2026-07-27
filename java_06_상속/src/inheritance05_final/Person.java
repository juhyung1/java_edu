package inheritance05_final;

public class Person {
	String name;
	private int age;
	
	// 변수에 final을 붙이자 -> 상수처리
//	final String fName; // 값을 할당하지 않음
	final String fName = "익명";
	
	final String fName2;
	
	
	
	
	public Person() { // 기본 생성자
		fName2 = "생성자이름";
		System.out.println("Person 기본생성자 호출");
		
	}
	
	// 전체 생성자
	public Person(String name, int age) {
		super(); // 조상 클래스의 기본 생성자 호출
		fName2 = "생성자이름2";
		this.name = name;
		this.age = age;
	}

	// 메서드 final 키워드를 붙이면 오버라이딩 금지XXX
	final void eat() {
		System.out.println("냠냠 먹는다.");
	}

}
