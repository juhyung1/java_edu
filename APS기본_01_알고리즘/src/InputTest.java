import java.util.*;

public class InputTest {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		
		// 1. nextInt()
		// 2. next();
		// 3. nextLine(); // 비권장
		// 번외) 문자 1개를 입력받는 방법 char를 받는 방법은 없다.
		// 문자열로 받아서 한개를 뜯어서 char에 저장하는 형태를 이용해야함.
		
		
		
		// 정수입력받기
//		int T = sc.nextInt(); // 정수 1개 입력 받는 메서드
//		System.out.println(T);
		
		
		// 정수가 여러개 들어온다
//		int R = sc.nextInt();
//		int C = sc.nextInt();
//		
//		System.out.println(R + "," + C);
		
		
		// 문자열
//		String str = sc.next(); // 공백기준으로 한 단어를 입력 받음
//		System.out.println(str);
		
//		String str1 = sc.next();
//		String str2 = sc.next();
//		System.out.println(str1 + str2);
		
		
//		String str3 = sc.nextLine(); // 한줄 통으로 읽어서 공백과 개행 구분
//		String str4 = sc.nextLine();
//		System.out.println(str3);
//		System.out.println(str4);
		
		
		// 입력
		// 10
		// 양명균
		int age = sc.nextInt();
		
		sc.nextLine();
		String name = sc.nextLine();
		
//		String name = sc.next(); // nextInt
		
		System.out.println(name + " : " + age);
		
		
		
		
		

	}

}
