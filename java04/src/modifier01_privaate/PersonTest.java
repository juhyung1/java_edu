package modifier01_privaate;

public class PersonTest {
	public static void main(String[] args) {
		Person p = new Person();
		
		// 외부에서 접근 불가능 (private로 선언했기 때문)
		p.name = "Yang";
		p.age = 100;
		
		p.info();
	}

}
