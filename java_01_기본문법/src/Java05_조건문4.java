//switch
public class Java05_조건문4 {
	public static void main(String[] args) {
		int month = 12;
		
		
		//345 봄, 678 여름, 91011 가을, 1212겨울
		//31일인 달 / 30일인 달 / 29일인 달
		
		
		if (month == 3 || month == 4 || month == 5) {
			System.out.println("봄");
		}
		if (month == 6 || month == 7 || month == 8) {
			System.out.println("여름");
		}
		if (month == 9 || month == 10 || month == 11) {
			System.out.println("가을");
		}
		if (month == 12 || month == 1 || month == 2) {
			System.out.println("겨울");
		}
		
		if (month % 2 == 1) {
			if(month < 8)
			System.out.println("31인 달");
		}
	}
}
