package sort.comparable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class PersonTest {
	public static void main(String[] args) {
		List<Person> list = new ArrayList<>();
		list.add(new Person("양", 45));
		list.add(new Person("양1", 40));
		list.add(new Person("양2", 20));
		
		
		Collections.sort(list);
		System.out.println(list);
	}

}
