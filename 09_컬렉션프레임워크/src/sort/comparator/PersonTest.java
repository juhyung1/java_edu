package sort.comparator;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PersonTest {
	public static void main(String[] args) {
		List<Person> list = new ArrayList<>();
		list.add(new Person("양", 45));
		list.add(new Person("양1", 40));
		list.add(new Person("양0", 40));
		list.add(new Person("양2", 20));
		
		
		Collections.sort(list, new PersonComparator());
		System.out.println(list);
		
		
		// 한번만 쓴다
		Collections.sort(list, new Comparator<Person>() {

			@Override
			public int compare(Person o1, Person o2) {
				// TODO Auto-generated method stub
				return o1.age - o2.age;
			}
			
		});
		
		Collections.sort(list, (p1, p2)-> Integer.compare(p1.age, p2.age));
	}

}
