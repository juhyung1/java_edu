package java_01_기본문법;

import java.util.Arrays;

public class Q4 {
	public static void main(String[] args) {
		int[] arr1 = new int[7];
		int start1 = 3;
		int value = 1;
		int left = start1;
		int right = start1;
		
		// 조건식
		// 1. 둘 다 벗어나면 멈춰
		// 2. 둘 중 하나라도 내부에 있으면 계속해
		while(left >= 0 || right < arr1.length) {
			if(left >= 0) {
				arr1[left] = value;
			}
			
			if(right < arr1.length) {
				arr1[right] =  value;
			}
			left--;
			right++;
			value++;
			
			
			
			
		} // while
		System.out.println(Arrays.toString(arr1));
		
		int[] arr2 = new int[7];
		int start2 = 2;
		
		for(int i = 0; i < arr2.length; i++) {
			arr2[i] = Math.abs(i-start2)+1;
		}
		System.out.println(Arrays.toString(arr2));
		
		
		
		
	}

}
