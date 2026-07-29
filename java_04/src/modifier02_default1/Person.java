package modifier02_default1;

// (default) : 같은 패키지 안에서 접근 가능
public class Person {
	String name;
	int age;
	String hobby;
	
	
	 void info() {
		System.out.println(this.name);
	}

}
