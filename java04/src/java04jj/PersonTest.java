package java04jj;

public class PersonTest {

	public static void main(String[] args) {
		Person p1 = new Person();
		p1.name = "Yang";
		
		Person p2 = new Person();
		
		
		System.out.println(p1.pCount++);
		System.out.println(p2.pCount);
		System.out.println(Person.pCount);
		
		p1.eat();
		p2.eat();
		
		p1.study();
		p2.study();
		Person.study();
		

	}

}
