package class05;

public class Dog {
	String name;
	int age;
	
	// 기본 생성를 컴파일러가 자동으로 만들어주었기 때문
//	public Dog() {	}
	
	
	// 기본 생성자는 습관처럼 만들자
	// Ctrl + Space + Enter
	
	public Dog() {
		
	} // 기본 생성자를 주석처리하면 에러발생, 매개변수 생성자를 작성하면 기본생성자 작성x
	// 그래서 기본 생성자를 습관처럼 만들자!!
	
	public Dog(String n, int a) {
		name = n;
		age = a;
	}
	
	
	public Dog(String name) {
		this.name = name;
	}
	
	public Dog(int age) {
		this("익명개", age);
	}

}
