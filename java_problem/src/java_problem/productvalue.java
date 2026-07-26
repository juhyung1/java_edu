package java_problem;
import java.util.*;

public class productvalue {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int product = sc.nextInt();
		int[] wonArr = new int[product];
		int[] rank = new int[product];		
		
		for(int i = 0; i < wonArr.length; i++) {
			int won = sc.nextInt();
			wonArr[i] = won;
			rank[i] = 1;
		}
		
		for(int i = 0; i < wonArr.length; i++) {
			for(int j = 0; j < wonArr.length; j++) {
				if(wonArr[i] < wonArr[j]) {
					rank[i]++;
				}
			}
		}		
		
		for(int i = 0; i < wonArr.length; i++) {
			System.out.print(rank[i] + " ");
		}	
		
	}

}
