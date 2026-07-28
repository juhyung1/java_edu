package sort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SortTest {
	public static void main(String[] args) {
		List<String> names = new ArrayList<>();
		
		names.add("유");
		names.add("김");
		names.add("김");
		names.add("고");
		names.add("양");
		names.add("김");
		names.add("박");
		
		System.out.println(names);
		
		
		Collections.sort(names); // 오름차순
		System.out.println(names);
		
		Collections.reverse(names); // 내림차순
		System.out.println(names);
		
		
		int[] nums = {45, 88, 40, 22, 33, 99};
		Arrays.sort(nums);
		System.out.println(Arrays.toString(nums));
		
		
		
		
		
		
		
		
		
		
	}

}
