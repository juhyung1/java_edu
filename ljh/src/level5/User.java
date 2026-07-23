package level5;

public class User {
	int userSeq;
	String userId;
	String password;
	String userName;
	String nickName;
	String email;


	User() { // 기본 생성자

	}

	User(int userSeq, String userId, String password, String userName,
	String nickName, String email) {

		this.userSeq = userSeq;
		this.userId = userId;
		this.password = password;
		this.nickName = nickName;
		this.email = email;

	}

	public String toString() {
		return "userSeq=" + userSeq + ", userId=" + userId + ", password=" 
		+ password + ", userName=" + userName + ", nickName=" + nickName 
		+ ", email=" + email;
	}
}