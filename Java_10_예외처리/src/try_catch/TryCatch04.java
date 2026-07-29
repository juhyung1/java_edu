package try_catch;

public class TryCatch04 {
	public static void main(String[] args) {
		int[] nums = {10}; // 발생할 수 있는 예외가 여러개라면..
		
		try {
			System.out.println("정상 수행 코드 1");
//			System.out.println(nums[10] / 0);
			System.out.println("정상 수행 코드 2");
			Class.forName("클래스명");
		}catch(Exception e) {
			System.out.println("예외발생");
			return;
		}finally {
			System.out.println("무조건 수행하는 코드");
		}
		
		System.out.println("프로그램 종료");

		
		
	}
}
