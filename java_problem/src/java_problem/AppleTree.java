package java_problem;
import java.util.*;

public class AppleTree {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int apple = sc.nextInt();
		
		int[][] appletree = new int[apple][apple];
		
		int[] dr = {-1, 1, 0, 0}; // 상하좌우 델타배열
		int[] dc = {0, 0, -1, 1};
		
		int Max = 0; // 최댓값 0으로 초기화
		
		for(int i = 0; i < apple; i++) { // 영양상분 키 입력받기
			for(int j = 0; j < apple; j++) {
				int value = sc.nextInt();
				appletree[i][j] = value;
			}
		}
		
		for(int i = 0; i < apple; i++) {
			for(int j = 0; j < apple; j++) {
				int sum = appletree[i][j];
				
				for(int a = 0; a < 4; a++) { // 상하좌우 탐색
					int nr = i + dr[a];
					int nc = j + dc[a];
					
					if(nr >= 0 && nr < apple && nc >= 0 && nc < apple) { // 배열 내에서
						sum += appletree[nr][nc];
					}
				}
				
				if(sum > Max) {
					Max = sum;
				}				
			}
		}
		
		System.out.println(Max);	
		
	}

}
