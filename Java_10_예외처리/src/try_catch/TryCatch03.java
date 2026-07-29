package try_catch;

public class TryCatch03 {
	public static void main(String[] args) {
		int[] nums = {10}; // 발생할 수 있는 예외가 여러개라면..
		
//		try {
//			System.out.println("정상 수행 코드 1");
//			System.out.println(nums[0] / 0);
//			System.out.println("정상 수행 코드 2");
//			Class.forName("클래스명");
//		}catch (ArrayIndexOutOfBoundsException e) {
//			System.out.println("인덱스 에러 발생!");
//		}catch (ArithmeticException e) {
//			System.out.println("수학적 에러 발생!");
//		}
//		catch(Exception e) {
//			System.out.println("예외발생");
//		}		
//		
//		System.out.println("프로그램 종료");
		
		try {
			System.out.println("정상 수행 코드 1");
//			System.out.println(nums[0] / 0);
			System.out.println("정상 수행 코드 2");
			Class.forName("클래스명");
		}catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("인덱스 에러 발생!");
		}catch (ArithmeticException e) {
			System.out.println("수학적 에러 발생!");
		}
		
		
		System.out.println("프로그램 종료");
		

		
		
	}
}
