package Book;



public class BookTest {

	public static void main(String[] args) {
		Book book1 = new Book();
		book1.setIsbn("21424");
		book1.setTitle("Java Pro");
		book1.setAuthor("김하나");
		book1.setPublisher("jaen.kr");
		book1.setPrice(15000);
		book1.setDesc("Java 기본 문법");
		
		Book book2 = new Book("21425", "Java Pro2", "김하나",
				"jaen.kr", 25000, "Java 응용");
		Book book3 = new Book("35355", "분석설계", "소나무",
				"jaen.kr", 30000, "SW 모델링");		
		BookManager bm = BookManager.getManager();
		
		System.out.println("****************도서목록****************");
		bm.add(book1);
		bm.add(book2);
		bm.add(book3);
		System.out.println(book1);
		System.out.println(book2);
		System.out.println(book3);
		
		Book[] searchList = bm.searchByIsbn("21424");
		for(Book b : searchList) {
		System.out.println("***************도서조회:" + b.getIsbn() + "****************");
		System.out.println(b);
		}
		
		String delIsbn = "21424";
		bm.remove(delIsbn);
		
		System.out.println("****************도서삭제:" + delIsbn + "****************");
		System.out.println("****************도서목록****************");
		
		for (Book b : bm.getList()) {
		    System.out.println(b);
		}
		

				

	}

}
