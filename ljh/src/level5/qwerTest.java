package level5;

public class qwerTest {
	public static void main(String[] args) {
		// 기본 생성자를 통해 사용자 객체 생성
				qwer user1 = new qwer();
				user1.id = "user1";
				user1.password = "user1";
				user1.name = "김싸피";
				user1.email = "ssafy1@ssafy.com";
				user1.age = 27;
				
				// 객체 생성과 동시에 멤버 변수를 초기화 하는 생성자 호출
				qwer user2 = new qwer("ssafy", "ssafy", "박싸피", "ssafy@ssafy.com", 28);
				
				System.out.println(user1.name);
				System.out.println(user2.name);
	}

}
