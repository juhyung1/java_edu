package java_01_기본문법;

import java.util.Scanner;

public class DayCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("월과 일을 입력하세요.");
		
		Scanner sc = new Scanner(System.in);
		
		int month = sc.nextInt();
		int date = sc.nextInt();
		
		int day = 0;
		int totalDay = 0;
		
		
		
		for(int i = 1; i < month; i++) {
			switch(i) {
			case 1:
			case 3:
			case 5:
			case 7:
			case 8:
			case 10:
			case 12:
				day = 31;
				break;
			case 2:
				day = 28;
				break;
			case 4:
			case 6:
			case 9:
			case 11:
				day = 30;
				break;
			}
			totalDay += day;
		}
		totalDay = totalDay + date;
		
		
		
		
		System.out.println(month + "월 " + date + "일은 " + totalDay + "번째 날입니다.");

	}

}
