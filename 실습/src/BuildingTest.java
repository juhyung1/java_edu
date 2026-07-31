
import java.util.*;

/**
 * B구획의 빌딩 최고 높이 구하기
 */ 
public class BuildingTest {

	public static void main(String[] args) throws Exception{
		
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();

		// 델타배열
		int[] row = {-1, 1, 0, 0, -1, -1, 1, 1};
		int[] col = {0, 0, -1, 1, -1, 1, -1, 1 };
	
		for(int TEST_CASE = 1; TEST_CASE <= T; TEST_CASE++) {
			int size = sc.nextInt();
			String[][] build = new String[size][size]; // N*N 배열 

			for(int i = 0; i < size; i++) {
				for(int j = 0; j < size; j++) {
					build[i][j] = sc.next();
				}
			}
			int max = 0;

			for(int i = 0; i < size; i++) {
				for(int j = 0; j < size; j++) {
					
					if(build[i][j].equals("B")) {
						boolean isOk = false;

						for(int a = 0; a < 8; a++) {
							int nr = i + row[a];
							int nc = j + col[a];

							if(nr >= 0 && nr < size &&
							nc >= 0 && nc < size) {
								isOk = true;
								break;
							}
						}
					
					int height;

					if(isOk == true) {
						height = 2;
					}
					else {
						int count = 0;
						for(int c = 0; i < size; i++) {
							if(build[i][c].equals("B"))
							count++;
						}
						for(int k = 0; k < size; k++) {
							if(build[k][j].equals("B"))
							count++;
						}

						count--;
						height = count;

					}

					if(height > max) {
						max = height;
					}




				}
			}
			

			


		}
			System.out.println("#" + TEST_CASE + " " + max);

	}
}
		}
