import java.util.*;


public class ws03_3 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		
		int[] row = { -1, 1, 0, 0, -1, -1, 1, 1 };
		int[] col = { 0, 0, -1, 1, -1, 1, -1, 1 };
		
		
		for(int TEST_CASE = 1; TEST_CASE <= T; TEST_CASE++) {
			
			int large = sc.nextInt();
			String[][] building = new String[large][large];
			
			
			for(int i = 0; i < large; i++) {
				for(int j = 0; j < large; j++) {
					building[i][j] = sc.next();
				}
				
			}
			int max = 0;
			
			
			for(int i = 0; i < large; i++) {
				for(int j = 0; j < large; j++) {
					
					if(building[i][j].equals("B")) {
						boolean isOk = false;
						
						for(int num = 0; num < 8; num++) {
							
							int nr = i + row[num];
							int nc = j + col[num];
							
							
							if(nr >= 0 && nr < large && nc >= 0 && nc < large) {
								
								if(building[nr][nc].equals("G" )) {
									isOk = true;
									break;
								}			
							}		
						}
						
						int height;
						
						if(isOk == true) {
							height = 2;
						}
						else {
							int count = 0;
							
							for(int a = 0; a < large; a++) {
								if(building[i][a].equals("B"))
									count++;
							}
							for(int b = 0; b < large; b++) {
								if(building[b][j].equals("B"))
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
