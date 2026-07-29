package fileio05_객체직렬화;

import java.io.Serializable;

// Java Bean 형태
public class Person implements Serializable{
	
	// 7414153875214438095L
	// 2_101_922_556_610_954_472L; hobby 필드를 추가하니 UID가 달라졌다
	
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 10_000_000_000L;
	private String name;
	private int age;
	
	public Person() {
		// TODO Auto-generated constructor stub
	}

	public Person(String name, int age) {
		
		this.name = name;
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + "]";
	}
}
