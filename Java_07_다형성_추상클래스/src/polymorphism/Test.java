package polymorphism;

public class Test {
	public static void main(String[] args) {
//		Student st = new Student(); // (O)
//		Person p = new Student();	// (O)
////		Student st2 = new person();	// (X)
//		Object obj = new Student(); // (O)


		// 묵시적 형변환
		Student st = new Student();
		Person p = st; // 상속관계 이므로 학생을 사람이라고 부를 수 있음
		
		// 명시적 형 변환
		Person p2 = new Person();
//		Student st2 = (Student)p2; // 사람을 학생이라고 부르겠다.(X)
		
//		st2.study();
		
		Person p3 = new Student();
		Student st3 = (Student)p3; // 사람을 학생이라고 부르겠다(O)
		
		st3.study();
		
		// instanceof 연산자 : boolean 타입 반환
//		Person p4 = new Person();
		Person p4 = new Student();
		if(p4 instanceof Student) {
			Student st4 = (Student) p4;
			st4.study();			
		}
		// java16~
		if(p4 instanceof Student st5) {
			st5.study();
		}
		
		
		
	}
}
