package java_01_기본문법;

import java.util.Arrays;
import java.util.Scanner;

public class SwitchTest {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt(); // N개의 스위치
		int[] status = new int[N]; // 모든 배열의 값 0 기본값
		
		
		
		int M = sc.nextInt(); // M개의 입력받기
		
		for(int i = 0; i < M; i++) {
			int num = sc.nextInt(); 
			for(int j = num; j <= N; j+=num) {
			status[j-1] = 1 - status[j-1];				
			}
		}
		
		for(int i = 0; i < N; i++) {
			System.out.print(status[i] + " ");
		}
		

	} // main

}
