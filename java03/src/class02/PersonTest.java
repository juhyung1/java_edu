package class02;

public class PersonTest {
	public static void main(String[] args) {
		// Person 클래스 생성
		// 클래스 이름(자료형) 변수 이름 = new 클래스이름();
		Person yang = new Person(); // 인스턴스
		yang.name = "Yang";
		yang.age = 45;
		yang.hobby = "Youtube";
		
//		System.out.println(yang.name + ":" + yang.age);
		info(yang.name, yang.age);
		
		Person kim = new Person(); // 인스턴스
		kim.name = "Kim";
		kim.age = 25;
		kim.hobby = "Study";
		
//		System.out.println(kim.name + ":" + kim.age);
		info(kim.name, kim.age);
	}
	
	public static void info(String name, int age) {
		System.out.println(name + ":" + age);
	}

}
