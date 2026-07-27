package inheritance05_final;

import java.util.Objects;

public final class Student extends Person { 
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
	
	
	// 메서드 재정의
	// 메서드의 이름, 매개변수, 반환타입이 같아야 한다.
//	@Override
//	public void eat() {
//		System.out.println("지식을 먹는다");
//	}


	void study() {
		System.out.println("공부를 한다.");
	}



	@Override
	public int hashCode() {
		return Objects.hash(major);
	}



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return Objects.equals(major, other.major);
	}



	@Override
	public String toString() {
		return "Student [major=" + major + ", name=" + name + "]";
	}
	
	
	

}
