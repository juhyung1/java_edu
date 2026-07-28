package set;

import java.util.LinkedHashSet;
import java.util.Set;



// Set : 순서x, 중복x
public class Set03_LinkedHashSet {
	public static void main(String[] args) {
		Set<String> set = new LinkedHashSet<>();
		
		// 추가
		set.add("김예진");
		set.add("유예린");
		set.add("유예린");
		set.add("유예린");
		set.add("유예린");
		set.add("김지원");
		set.add("김지원");
		set.add("김지원");
		set.add("김지원");
		set.add("김지원");
		set.add("김지원");
		set.add("김지원");
		set.add("김지원");
		set.add(null);
		set.add(null);
		set.add(null);
		
		System.out.println(set);
		
		System.out.println(set.contains("유예린"));
		
		for(String name : set) {
			System.out.println(name);
		}
		
		set.size();
		
		
		
	}
}
