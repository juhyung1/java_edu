package level5;

import java.util.Date;

public class BoardTest {

	public static void main(String[] args) {
		User u1 = new User();
		Article a1 = new Article();
		Comment c1 = new Comment();
		
		u1.userSeq = 0;
		u1.userId = "ssafy";
		u1.password = "1234";
		u1.userName = "김싸피";
		u1.nickName = "김싸피";
		u1.email = "ssafy@ssafy.com";
		
		a1.articleId = 0;
		a1.title = "공지사항";
		a1.content = "게시글 내용";
		a1.userSeq = 0;
		a1.viewCnt = 0;
		a1.regDate = new Date();
		
		c1.commentId = 0;
		c1.articleId = 1;
		c1.userSeq = 5;
		c1.content = "잘 보았습니다.";
		c1.regDate = new Date();
		
		User u2 = new User(1, "hong", "123", "홍싸피", "ssafy.hong", "hong@ssafy.com");
		User u3 = new User(2, "samsic", "samsic", "김삼식", "삼식이", "kim@ssafy.com");
		User u4 = new User(3, "happy", "happy", "이싸피", "해피바이러스", "lee@ssafy.com");
		
		Article a2 = new Article(1, "코딩테스트란", "게시글 내용", 1, 0, new Date());
		Article a3 = new Article(2, "취뽀는 나에게", "게시글 내용", 2, 0, new Date());
		Article a4 = new Article(3, "완전정복", "게시글 내용", 3, 0, new Date());
		
		Comment c2 = new Comment(1, 1, 4, "좋은 글 입니다~~", new Date());
		
		
		
		System.out.println("User 출력\n----------------------");
		System.out.println(u1.toString());
		System.out.println(u2.toString());
		System.out.println(u3.toString());
		System.out.println(u4.toString() + "\n");
		
		System.out.println("게시글\n----------------------");
		System.out.println(a1.toString());
		System.out.println(a2.toString());
		System.out.println(a3.toString());
		System.out.println(a4.toString() + "\n");
		
		System.out.println("게시글 댓글 출력\n----------------------");
		System.out.println(c1.toString());
		System.out.println(c2.toString());
		
		
		
	}

}
