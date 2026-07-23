package class04;

public class PersonTest {
	public static void main(String[] args) {
		// Person 클래스 생성
		// 클래스 이름(자료형) 변수 이름 = new 클래스이름();
		Person yang = new Person(); // 인스턴스
		
		yang.study(100); // 100은 argument(전달인자)
		
		short s = 10;
		
		yang.study(s); // 가능
		
		double d = 10.0;
//		yang.study(d); // 불가능
		
	}
	
	

}
