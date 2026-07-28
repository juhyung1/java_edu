package interface03_메서드;



interface Calculator {
	default void add(int a, int b) {
		// 결과를 출력하는
		printResult(a + b);
	}
	
	default void multiply(int a, int b) {
		// 결과를 출력하는
		printResult(a * b);
	}
	
	
	// private 메서드 -> 인터페이스 내부에서만 호출이 가능
	// 구현 클래스에서 호출되거나 오버라이드 할 수 없음 -> default, static 공통 로직을 분리할 때
	private void printResult(int result) {
		System.out.println("결과 : " + result);
	}
}

class MyCalculator implements Calculator {
	
}



public class PrivateMethodTest {
	public static void main(String[] args) {
		MyCalculator calc = new MyCalculator();
		
		calc.add(10,20);
	}

}
