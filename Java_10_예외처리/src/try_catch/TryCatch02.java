package try_catch;

public class TryCatch02 {
	public static void main(String[] args) {
		int[] nums = {10}; // 발생할 수 있는 예외가 여러개라면..
		
		try {
			System.out.println("정상 수행 코드 1");
			System.out.println(nums[0] / 0);
			System.out.println("정상 수행 코드 2");
		}catch (ArrayIndexOutOfBoundsException | ArithmeticException e) {
			System.out.println("인덱스 에러 발생!");
			System.out.println("수학적인 이슈 발생");
		}
		
		
		System.out.println("프로그램 종료");
	}
}
