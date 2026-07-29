package throws_test;

//Checked
public class ThrowsTest01 {
	// main 메서드에서는 무조건 처리해야 하는가??
//	public static void main(String[] args) throws ClassNotFoundException{
//		method1();
//	}
	public static void main(String[] args){
		try {
			method1();
		} catch (ArrayIndexOutOfBoundsException | ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	
	// 예외를 여러개 던지고 싶다. ,를 이용하여 여러개의 예외도 던질 수 있다.
	public static void method1() throws ClassNotFoundException, ArrayIndexOutOfBoundsException {
		// 예외처리 책임이 전달됐는데 니가 처리 할래 말래?
		method2();
	}
	
	public static void method2() throws ClassNotFoundException{
		// 특정한 코드 작업이 블라블라
		// Checked 계열은
		// 빨간줄이 뜬다 1. 직접처리, 2. 간접처리
		Class.forName("클래스명");
		
		
		
		
		
		
		
		
	}

}
