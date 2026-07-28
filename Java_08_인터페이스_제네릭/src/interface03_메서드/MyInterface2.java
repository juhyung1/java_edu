package interface03_메서드;

public interface MyInterface2 {
	default void method2() {
		System.out.println("MyInterface2 -> default2");
	}
	
	default void method3() {
		System.out.println("MyInterface3 -> default3");
	}
	
	static void method4() {
		System.out.println("MyInterface2 -> static");
	}

}
