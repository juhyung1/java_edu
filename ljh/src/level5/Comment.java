package level5;

import java.util.Date;

public class Comment {
	
	int commentId;
	int articleId;
	int userSeq;
	String content;
	Date regDate;
	
	public Comment() {
		
	}
	
	
	public Comment(int commentId, int articleId, int userSeq, String content, Date regDate) {
		this.commentId = commentId;
		this.articleId = articleId;
		this.userSeq = userSeq;
		this.content = content;
		this.regDate = regDate;
	}
	
	public String toString() {
		return "commentId=" + commentId + ", articleId=" + articleId + ", userSeq=" 
				+ userSeq + ", content=" + content + ", regDate=" + regDate; 
	}

}
