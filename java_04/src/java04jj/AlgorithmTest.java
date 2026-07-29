package java04jj;

public class AlgorithmTest {

	public static void main(String[] args) {
		
		AlgorithmTest test = new AlgorithmTest();
		
		
		
		test.add(10,20); 
		add2(10,20); // static 영역에서 static이 아닌 영역에서 불러올 수 없다.
		
				
		
		
		
	}
	
	// 일반 메서드
	int add(int a, int b) {
		return a + b;
	}
	
	// 정작 메서드
	static int add2(int a, int b) {
		return a + b;
	}
	

}
