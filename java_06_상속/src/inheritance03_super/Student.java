package inheritance03_super;

public class Student extends Person { 
	String major;
	
	public Student() {
		super(); // 기본 생성자를 주석처리하면 오류발생
		System.out.println("Student 기본생성자 호출");
	}
	
	
	
	public Student(String name, int age, String major) {
		super(name, age);
		// name과 age가 있는 생성자 호출
		// 생성자의 최상단에 있어야 한다 but java25버전 이후부터 관대해졌다
		// this() -> 나의 생성자 호출
		// super() -> 조상 생성자 호출
		// 둘다 원래 첫 줄에 쓰여져야함 -> 같이 쓸 수 없음
		this.major = major;
	}



	void study() {
		System.out.println("공부를 한다.");
	}

}
