package exception_user;


// Checked 계열
public class FruitNotFoundException extends Exception{
	
	private String name;

		
	// 실습
	// 필드가 있는 경우
	
	public FruitNotFoundException(String name) {
		super(name + ": 해당 과일 없음");
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
	
	
}
