package java_01_기본문법;

import java.util.Arrays;

public class A6 {
	public static void main(String[] args) {
		// 샘플 테스트케이스 -> 답은 15가 나와야 할 것 같다
		int[][] arr = new int[][] {
			{1,2,3,4},
			{1,2,3,4},
			{1,2,3,4},
			{1,2,3,4} };
			
			
		int ans = 0;
		int N = arr.length;
		
		for(int i = 0; i < N; i++) {
			for(int j = 0; j < N; j++) {
				int sum = arr[i][j];
				
				if(j-1 >= 0) sum += arr[i][j-1]; // 좌
				if(j+1 < N)sum += arr[i][j+1]; // 우
				if(i-1 >= 0)sum += arr[i-1][j]; // 상
				if(i+1 < N)sum += arr[i+1][j]; // 하
				
				if(sum > ans) {
					ans = sum;
				}
				
			}
		}
		System.out.println(ans);
		

			
	}

}
