package java_01_기본문법;

import java.util.Scanner;

public class gameTest {
	
	public static void main(String[] args) {
		System.out.println("가위바위보 게임을 시작합니다. 아래 보기 중 하나를 고르세요\n");
		System.out.println("1. 5판 3승");
		System.out.println("2. 3판 2승");
		System.out.println("3. 1판 1승\n");
		System.out.println("번호를 입력하세요. ");
		
		Scanner sc = new Scanner(System.in);
		int Num = sc.nextInt(); // 판수 고르기 (1 -> 5/3	2 -> 3/2	3 -> 1/1)		
		int com = (int)(Math.random() * 3) + 1; // 컴퓨터 가위바위보 무작위 선정
		int user = 0; // 유저의 가위바위보 int로 전환
		int lose = 0; // 진 횟수
		int win = 0; // 이긴 횟수
		
		switch(Num) {
		case 1:
			for(int i = 0; i < 5; i++) {
				System.out.println("가위바위보 중 하나 입력 : ");
				String rock = sc.next(); // 사용자 가위바위보 입력
				if(rock == "가위") user = 1;
				if(rock == "바위") user = 2;
				if(rock == "보") user = 3;
			
				
				if(com == user) {
					System.out.println("비겼습니다!!");
				}
				else if(com == 1 && user == 2 || com == 2 && user == 3 || com == 3 && user == 2) {
					System.out.println("이겼습니다!!");
					win += 1;
				}
				else if(com == 1 && user == 3 || com == 2 && user == 1 || com == 3 && user == 1) {
					System.out.println("졌습니다!!");
					lose += 1;
				}
				
				if(win == 3) {
					System.out.println("### 유저 승!!!");
					break;
				}
				if(lose == 3) {
					System.out.println("### 컴퓨터 승!!!");
					break;
				}
				
				
			}		
			break;
		
		case 2:
			for(int i = 0; i < 3; i++) {
				System.out.println("가위바위보 중 하나 입력 : ");
				String rock = sc.next(); // 사용자 가위바위보 입력
				if(rock == "가위") user = 1;
				if(rock == "보") user = 3;
				else user = 2;
				
				if(com == user) {
					System.out.println("비겼습니다!!");
				}
				else if(com == 1 && user == 2 || com == 2 && user == 3 || com == 3 && user == 2) {
					System.out.println("이겼습니다!!");
					win += 1;
				}
				else if(com == 1 && user == 3 || com == 2 && user == 1 || com == 3 && user == 1) {
					System.out.println("졌습니다!!");
					lose += 1;
				}
				
				if(win == 2) {
					System.out.println("### 유저 승!!!");
					break;
				}
				if(lose == 2) {
					System.out.println("### 컴퓨터 승!!!");
					break;
				}
				
				
			}
		
		break;
		
		case 3:
			for(int i = 0; i < 1; i++) {
				System.out.println("가위바위보 중 하나 입력 : ");
				String rock = sc.next(); // 사용자 가위바위보 입력
				if(rock == "가위") user = 1;
				if(rock == "보") user = 3;
				else user = 2;
				
				if(com == user) {
					System.out.println("비겼습니다!!");
				}
				else if(com == 1 && user == 2 || com == 2 && user == 3 || com == 3 && user == 2) {
					System.out.println("이겼습니다!!");
					win += 1;
				}
				else if(com == 1 && user == 3 || com == 2 && user == 1 || com == 3 && user == 1) {
					System.out.println("졌습니다!!");
					lose += 1;
				}
				
				if(win == 1) {
					System.out.println("### 유저 승!!!");
					break;
				}
				if(lose == 1) {
					System.out.println("### 컴퓨터 승!!!");
					break;
				}
				
				
			}
		
		break;
		}
		
		
		
		
				
		
		
	}

}