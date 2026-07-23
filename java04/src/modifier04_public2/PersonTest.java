package modifier04_public2;

import modifier04_public1.Person;

public class PersonTest {
	public static void main(String[] args) {
		Person p = new Person();
		
		// 다른 패키지이지만 오픈되어 있기 때문에 가능
		p.name = "Yang";
		p.age = 100;
		
		p.info();
	}

}
