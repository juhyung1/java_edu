package java_01_기본문법;

public class DigitTest1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i = 1; i < 16; i++) {
			System.out.print(i + "	");
			
			if (i == 5) {
				System.out.println();
				System.out.print("	");
			} 
			if (i == 9) {
				System.out.println();
				System.out.print("		");
			}
			if (i == 12) {
				System.out.println();
				System.out.print("			");
			}
			if (i == 14) {
				System.out.println();
				System.out.print("				");
			}
		}

	}

}
