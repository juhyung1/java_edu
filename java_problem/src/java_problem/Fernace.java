	package java_problem;
	import java.util.Scanner;
	
	public class Fernace {
		public static void main(String[] args) {
			/*  현재 시간 0초(600초 초과면 -1출략)
			 * A는 1이상(현재온도) B는 1000 미만(바꾸고싶은 온도)
			 * A != B
			 * N (온도의 개수) (N개 만큼 임의의 온도 입력)
			  */
			
			Scanner sc = new Scanner(System.in);
			int currentTem = sc.nextInt();
			int wantTem = sc.nextInt();
			
			int button = sc.nextInt();
			
			int time = Math.abs(currentTem - wantTem);
			
			for(int i = 0; i < button; i++) {
				int num = sc.nextInt();
				
				int btnTime = 1 + Math.abs(num-wantTem);
				if (btnTime < time) {
					time = btnTime;
				}
				
			}
			
			
			if(time > 600) {
				System.out.println("-1");
			}
			else {
				System.out.println(time);
			}
			sc.close();
		}
	
	}
