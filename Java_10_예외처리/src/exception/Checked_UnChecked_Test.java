package exception;

public class Checked_UnChecked_Test {
	public static void main(String[] args) {
		
		int[] nums = {10};
		
		// 런타임 계열의 예외 발생 / 프로그래머의 실수 / 컴파일 시 문제 없음 -> 문법적 이슈는 없다
		// UnChecked
		System.out.println(nums[10]);
		
		
		//Checked -> 컴파일 시 대처코드가 필요함!
//		Class.forName("풀 패키지 클래스명");
		
		
		
	}
}
