package ljh;

public class BookTest {
	public static void main(String[] args) {
		
		Book a = new Book( );
		a.isbn = "21424";
		a.title = "Java Pro";
		a.author = "김하나";
		a.publisher = "jaen.kr";
		a.price = 15000;
		a.desc = "Java 기본 문법";

		Book b = new Book("35355", "분석설계", "소나무", "jaen.kr",
		30000, "SW 모델링");
		
		System.out.println(a.toString());
		System.out.println(b.toString());
		
	}

}
