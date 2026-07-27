package inheritance05_final;

import java.util.Arrays;

public class Test {
	public static void main(String[] args) {
		
		final String[] arr = new String[10];
		
		arr[0] = "Yang";
		arr[1] = "Yu";
		arr[2] = "Park";
		
		System.out.println(Arrays.toString(arr));
		
		// arr= new String[100]; 재할당 불가
		
		

		
	}
}
