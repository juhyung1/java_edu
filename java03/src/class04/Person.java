package class04;

public class Person {
	String name;
	int age;
	String hobby;
	
	public void info() {
		System.out.println(name + ":" + age);
	}
	
	// 파라미터 작성
	public void study(int time) { // ()안에 있는 int time -> parameter
		System.out.println(time + "만큼 공부를 했어요.");
	}
	
	// 파라미터 자료형 다른 것 인정
	public void study(double time) {
		
	}
	
	// 반환 타입만 다른건 노인정(안됨)
//	public double study(double time) {
//		
//	}
	
	// 파라미터 개수가 다른 것 인정
	public void study(int time1, double time2) {
		
	}
	
	public void info(String name, String hobby) {
		
	}
	
	// 변수명을 보는 것이 아닌 자료형을 봄
	// 타입의 순서와 개수가 같고, 파라미터 이름만 다른 것은 인정X
//	public void info(String hobby, String name) {
//		
//	}
	

}
