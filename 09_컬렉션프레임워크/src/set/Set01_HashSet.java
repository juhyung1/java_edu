package set;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

class Person{
	String name;
	int age;
	
	
	public Person() {
		
	}
	
	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}

	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(age, name);
	}
	
	@Override
	public boolean equals(Object obj) {
		Person p = (Person)obj;
		if(p.name.equals(this.name) && p.age == this.age)
			return true;
		return false;
	}
	
	
	
	
}


// Set : 순서x, 중복x
public class Set01_HashSet {
	public static void main(String[] args) {
		Set<Person> set = new LinkedHashSet<>();
		
		// 추가
		set.add(new Person("양띵균", 45));
		set.add(new Person("양띵균", 44));
		set.add(new Person("양띵균", 44));
		set.add(new Person("양띵균", 43));
		set.add(new Person("양띵균", 43));
		
		System.out.println(set.size()); // 객체가 따로 만들어지기 때문에 5가 출력
	
		Person p1 = new Person("양띵균", 43);
		Person p2 = new Person("양띵균", 43);
		
		
		System.out.println(p1.equals(p2));
		
		
	}
}
