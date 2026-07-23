package java04jj;

public class Person {
	// 인스턴스 변수(객체마다 고유한 값을 가짐)
	String name;
	int age;
	String hobby;
	
	// 클래스 변수
	static int pCount = 1; // 지역변수가 아닌 이상 초기화하지 않아도 0
	
	// 그냥 블록
	{
		System.out.println("나는 몇 번 초훌이 될까요?");
	}
	
	// 초기화 블록
	static{
		System.out.println("나 statc블록은 몇 번 호출 될까요?");
		
	}
	
	// 메서드
	void eat() {
		System.out.println("냠냠");
	}
	
	
	// 정적 메서드(static)
	static void study() {
		System.out.println("공부를 한다");
	}
	
}
