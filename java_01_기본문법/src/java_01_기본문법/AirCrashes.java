package java_01_기본문법;

import java.util.*;

public class AirCrashes {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int airplane = sc.nextInt(); // 비행기 수 입력받기
		
		int[] people = new int[airplane]; // 비행기 수 만큼 배열크기
		
		int max = 0;  // 최대 사상자 수
		int min = 0;  // 마지막 사고자 수 - 작은 사상자 수
		
		
		for(int i = 0; i < airplane; i++) {
			people[i] = sc.nextInt(); 
			if(people[i] > max) { // 최댓값 구하기
				max = people[i];
			}
			
			if(people[i] <= min) { // 최솟값 구하기
				min = people[airplane] - people[i];
			}
			
						
		}
		System.out.println(max - min);
		// 가장 큰 수 - (마지막 수 보다 작은 수 (값이 여러개면 최근의 값))

	}

}
