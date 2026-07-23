package level5;

import java.util.Date;


public class Article {

	int articleId;
	String title;
	String content;
	int userSeq;
	int viewCnt;
	Date regDate;
	
	public Article() {
		
	}
	
	
	public Article(int articleId, String title, String content, int userSeq,
			int viewCnt, Date regDate) {
		this.articleId = articleId;
		this.title = title;
		this.content = content;
		this.userSeq = userSeq;
		this.viewCnt = viewCnt;
		this.regDate = regDate;
	}
	
	public String toString() {
		return "articleId=" + articleId + ", title=" + title + ", content=" 
				+ content + ", userSeq=" + userSeq + ", viewCnt=" + viewCnt 
				+ ", regDate=" + regDate;
	}
	
	
}