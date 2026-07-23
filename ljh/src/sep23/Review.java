package sep23;

public class Review {
	//코드를 작성하세요.

	int reviewId;
	String pCode;
	String writer;
	String content;

	public Review() {

	}

	public Review(int reviewId, String pCode, String writer, String content) {
		this.reviewId = reviewId;
		this.pCode = pCode;
		this.writer = writer;
		this.content = content;

	}

	public String toString() {
		return "reviewId=" + reviewId + ", pCode=" + pCode + ", writer=" + writer + ", content=" + content;
}
}
