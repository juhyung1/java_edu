package modifier06_object_array;

public class Person {
	private String name;
	private int age;
	private String hobby;
	
	public Person() {
		
	}
	
	public Person(String name, int age, String hobby) {
		this.name = name;
		this.age = age;
		this.hobby = hobby;
	}
	
	
	// 나이를 수정해야 한다
	// 필드가 private라서 메서드를 통해
	public void updateAge(int age) {
		this.age = age;
	}
	
	// 필드를 직접 수정하는 것
	// 메서드를 통해서 수정하는 것의 차이는?
	public void setAge(int age) {
		// 코드를 통해 검증이 가능하다.
		if(age < 0) {
			System.out.println("그런건 안됨");
		}
		else if(age > 150) {
			System.out.println("혹시 뱀파이어?");
		}
		else {
			this.age = age;
		}
	}
	
	
	// 관례적으로 필드를 위해서 설정할때는 setXXXX 이름으로 만든다
	// 접근할때는 getxxxx 이름으로 만든다
	// 자료형이 boolean인 경우 접근할 때 get 대신 is를 쓴다
	
	public String getNate() {
		return this.name;
	}
	
	public void setName(String Name) {
		this.name = name;
	}

}
