package Book;

public class BookManager {
	
	private BookManager() {
		
	}
	
	private static BookManager manager = new BookManager();
	
	public static BookManager getManager() {
		return manager;
	}
	
	private final int MAX_SIZE = 100;
	private Book[] booklist = new Book[MAX_SIZE];
	int size = 0;
	
	// CRUD
	public void add(Book book) {
		if(size < booklist.length) {
			booklist[size++] = book;
	}	
}
	
	public void remove(String isbn) {
		for(int i = 0; i < size; i++) {
			if(booklist[i].getIsbn().equals(isbn)) {
				booklist[i] = booklist[--size];
				booklist[size] = null;
				break;
			}
		}
	}
	
	public Book[] getList() {

		Book[] bok = new Book[size];
		for(int i = 0; i < size; i++) {
			bok[i] = booklist[i];
		}
		return bok;
	}
	
	public Book[] searchByIsbn(String isbn) {
		int count = 0;
		for(int i = 0; i < this.size; i++) {
			if(booklist[i].getIsbn().contains(isbn))
			count++;
		}

		Book[] bok = new Book[count];
		int idx = 0;
		for(int i = 0; i < this.size; i++) {
			if(booklist[i].getIsbn().contains(isbn))
			bok[idx++] = booklist[i];
		}
		return bok;
	}
	
	
}
