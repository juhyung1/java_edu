package inheritance04_override;

public class Person {
	String name;
	private int age;
	
	public Person() { // 기본 생성자
		System.out.println("Person 기본생성자 호출");
	}
	
	// 전체 생성자
	public Person(String name, int age) {
		super(); // 조상 클래스의 기본 생성자 호출
		this.name = name;
		this.age = age;
	}


	void eat() {
		System.out.println("냠냠 먹는다.");
	}

}
