package modifier03_protected2;

import modifier03_protected.Person;

public class PersonTest extends Person{
	public static void main(String[] args) {
		Person p = new Person();
		
		// 다른 패키지라 접근 불가능
		
//		p.name = "Yang";
//		p.age = 100;
//		
//		p.info();
		
//		Child ch = new Child();
//		ch.age = 100;
		
		PersonTest pt = new PersonTest();
		pt.age = 100;
		pt.info();
		
		
	}

}
