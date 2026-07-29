package exception_user;


// Checked 계열
public class FruitNotFoundRuntimeException extends RuntimeException{

		
	// 실습
	// 필드가 있는 경우
	
	public FruitNotFoundRuntimeException(String name) {
		super(name + ": 해당 과일 없음");
	}
	
	
	
}
