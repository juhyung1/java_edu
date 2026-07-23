package modifier02_default2;

import modifier02_default1.Person;

public class PersonTest {
	public static void main(String[] args) {
		Person p = new Person();
		
		// 다른 패키지라서 접근 불가능
		p.name = "Yang";
		p.age = 100;
		
		p.info();
	}

}
