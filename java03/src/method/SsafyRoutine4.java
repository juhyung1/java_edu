package method;

import java.util.Random;

public class SsafyRoutine4 {
	public static void main(String[] args) {
		// 0722 일상
		System.out.println("아침에 일어난다.");
		이동("역삼캠퍼스", "지하철");
		boolean 과제여부 = 교육();
		이동("집", "버스");
//		if(과제여부 == true) {
//			System.out.println("과제를 해결한다");
//		}
//		if(과제여부) {
		

		if(교육()) {
			System.out.println("과제를 해결한다");
		}
		
		System.out.println("잠을 잔다.");
		System.out.println("------------------");

	} // main
	
	// 함수 
	// 관련된 문장(코드)들을 하나로 묶어서 이름을 붙인 것
	// 실행가능한 단위(필요에 따라서 입력과 출력이 있을 수도 있음)
//	public static void 교육() {
//		System.out.println("오전 수업(Live)을 듣는다.");
//		System.out.println("점심을 먹는다.");
//		System.out.println("오후 수업(실습)을 진행한다.");
//	} // 교육 메서드
	
	
	public static boolean 교육() {
		System.out.println("오전 수업(Live)을 듣는다.");
		System.out.println("점심을 먹는다.");
		System.out.println("오후 수업(실습)을 진행한다.");
		// 열심히 어떤 수행을 하고 난 뒤의 결과를 바탕으로 true or false
		return new Random().nextBoolean();
	} // 교육 메서드
	
	
	// 입력이 있는 함수
	public static void 이동(String 장소, String 교통수단) {
		System.out.println(장소 + "(으)로 " + 교통수단 + "을(를) 이용하여 이동한다");
	}
	
	
	
	
	
	
	
	
	
	
} 
