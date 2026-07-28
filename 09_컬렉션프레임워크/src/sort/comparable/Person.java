package sort.comparable;

public class Person implements Comparable<Person>{
	String name;
	int age;
	
	
	public Person() {
	}


	public Person(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}


	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + "]";
	}


	@Override
	public int compareTo(Person o) {
		// 나이만 가지고 비교를 해보자
		// 반환값이 0이면 같다
		// 양수면 크다
//		// 음수면 작다
//		if(this.age == o.age) return 0;
//		else if(this.age > o.age) return 1;
//		else return -1;
		
		
		
		return this.age - o.age; // 오름차순 정렬
		// return Integer.compare(this.age, o.age);
		
		// 내림차순
//		return o.age - this.age
//		return -(this.age - o.age);
	}
	
	

}
