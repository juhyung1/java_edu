package sort.comparator;

import java.util.Comparator;

public class PersonComparator implements Comparator<Person>{

	
	// 나이를 오름차순으로 정렬하고 만약 나이가 같다면 이름을 오름차순으로 정렬하자
	@Override
	public int compare(Person o1, Person o2) {
		if(o1.age == o2.age) {
			return o1.name.compareTo(o2.name);
		}
		return o1.age - o2.age;
	}

}
