package modifier03_protected;

// protected : 같은 패키지 안에서 접근 가능 + 다른 패키지라면 상속 관계일 때 접근 가능
public class Person {
	protected String name;
	protected int age;
	protected String hobby;
	
	
	protected void info() {
		System.out.println(this.name);
	}

}
