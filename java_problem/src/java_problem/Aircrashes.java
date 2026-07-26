package java_problem;

import java.util.*;

public class Aircrashes {
	// N개의 비행기 사고의 사상자 수
	// 전체 사고중 가장 높은 사상자 수 - (마지막 사고의 사상자 수보다 작은 사상자)
	// 비행기 사고 수 입력
	// 사상자 수 입력
	// 마지막 비행기 사상자수가 제일 크면 -1
	// 마지막 비행기 사상자수보다 작은 값이 여러개면 최근값
	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		int airplane = sc.nextInt();
		
		int[] people = new int[airplane];
		
		int max = 0; // 가장 큰 수 0으로 초기화
		
		for(int i = 0; i < airplane; i++) {
			int num = sc.nextInt();
			people[i] = num;
		}
		
		int last = people[airplane - 1]; // 마지막 비행기 사고의 사상자 수 
		
		for(int i = 0; i < people.length; i++) { // 가장 큰 값 찾기
			if(people[i] > max) {
				max = people[i];
			}
		}
		
		int recent = 0;
		for(int i = airplane - 2; i >= 0; i--) {
			if(people[i] < last) {
				recent = people[i];
				break;
			}
		}
		
		if(recent == 0) {
			System.out.println(-1);
		}
		else {
			System.out.println(max - recent);
		}
			

		
	}
}
