package algorism;

import java.util.*;

public class swea1986 {
	public static void main(String[] args) {
		
		
		
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		
		
		for(int TEST_CASE = 1; TEST_CASE <= T; TEST_CASE++) {
			int Num = sc.nextInt();
			int result = 0;

			switch(Num) {
			case 1:
				result = 1;
				break;
			case 2:
				result = -1;
				break;
			case 3:
				result = 2;
				break;
			case 4:
				result = -2;
				break;
			case 5:
				result = 3;
				break;
			case 6:
				result = -3;
				break;
			case 7:
				result = 4;
				break;
			case 8:
				result = -4;
				break;
			case 9:
				result = 5;
				break;
			case 10:
				result = -5;
				break;
			} 
			
			System.out.println("#" + TEST_CASE + " " + result);		
			
			
		}sc.close();
		
		
	}
}
