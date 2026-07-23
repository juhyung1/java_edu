package java_01_기본문법;

import java.util.Arrays;

public class Q5 {
	public static void main(String[] args) {
		int[][] arr = {
				{1,2,3,4,5},
				{1,2,3,4,5},
				{1,2,3,4,5},
				{1,2,3,4,5},
				{1,2,3,4,5}	};
		
		int N = 5;
		
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				if(arr[i][j] % 3 == 0) {
					arr[i][j] = 0;
				}
			}
			System.out.println(Arrays.toString(arr[i]));
		}
		
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				if(arr[j][i] % 3 == 0) {
					arr[j][i] = 0;
				}
			}
			System.out.println(Arrays.toString(arr[i]));
		}
		
		
		
		
	} // main

}
