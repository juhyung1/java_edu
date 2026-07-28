package interface03_메서드;

public class Test {
	public static void main(String[] args) {
		MyClass1 c = new MyClass1();
		
//		c.method1();
//		c.method2();
		
		MyClass3 c2 = new MyClass3();
		
		// 조상 클래스의 method3와 MyInterface2의 기본 메서드인 method3가
		// 이름이 충돌하고 있지만 조상클래스의 메서드로 자동으로 정의됨
		c2.method3();
		
		MyInterface2.method4();
		
		
		
	}

}
