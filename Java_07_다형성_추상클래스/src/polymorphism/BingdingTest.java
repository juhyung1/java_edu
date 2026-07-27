package polymorphism;

class Parent {
	String x = "parent";
	
	public String method() {
		return "Parent method";
	}
	
	
	public static String method2() {
		return "parent static method";
	}
}

class Child extends Parent {
	String x = "Child";
	
	@Override // 부모의 메서드 재정의
	public String method() {
		return "Child method";
	}
	
	
	public static String method2() {
		return "Child static method";
	}
}

public class BingdingTest {
	public static void main(String[] args) {
		Parent p = new Child();
		Child c = new Child();
		
//		System.out.println(p.x);
//		System.out.println(c.x);
		
		// 메서드(동적바인딩)
		System.out.println(p.method());
		System.out.println(c.method());
		
		
		
		
		
		
		
		// 정적메서드 호출
		System.out.println(p.method2());
		System.out.println(Parent.method2());
		System.out.println(c.method2());
		System.out.println(Child.method2());
		
	}

}
