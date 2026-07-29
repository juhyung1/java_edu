package ws_09_2;

public class TitleNotFoundException extends Exception{
	private String title;
	
	public TitleNotFoundException(String title) {
		super(title + "을(를) 포함하는 영화 제목 없음");
		this.title = title;
	}
	
	public String getTitle() {
		return title;
	}
	
	

}
