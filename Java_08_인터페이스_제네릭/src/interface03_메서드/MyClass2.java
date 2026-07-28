package interface03_메서드;

public class MyClass2 implements MyInterface1, MyInterface2 {


	@Override
	public void method2() {
		// MyInterface1 에도, 2 에도 있는 메서드(이름이 동일)
		// 충돌이 나서 구현 클래스에서 구현의 강제성이 부여된다.
	}
	
	@Override
	public void method1() {
		// 추상 메서드 이므로 구현의 강제성은 원래 부여가 된다.
	}
	

}
