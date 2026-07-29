package ws_07_3;

public class BookManagerImpl implements IBookManager{
	
	private BookManagerImpl() {
		
	}
	
	private static IBookManager instance;

	
	private final int MAX_SIZE = 100;
	private Book[] books = new Book[MAX_SIZE];
	int size = 0;
	
	
	public static IBookManager getInstance() {
		if(instance == null) {
			instance = new BookManagerImpl();
		}
		return instance;
	}

	
	// CRUD
	public void add(Book book) {
		if(size < books.length) {
			books[size++] = book;
		}
	}
	
	public void remove(String isbn) {
		int idx = -1;
		for(int i = 0; i < size; i++) {
			if(books[i].getIsbn().equals(isbn)) {
				idx = i;
				break;
			}
		}
		if(idx == -1) {
			System.out.println("해당 isbn 책 없음");
			return;
		}
		
		for(int i = idx; i < size; i++) {
			books[i] = books[i + 1];
		}
		
		books[size - 1] = null;
		size--;		
	}
	
	public Book[] getList() {
		Book[] bok = new Book[size];
		for(int i = 0; i < size; i++) {
			bok[i] = books[i];
		}
		return bok;
	}
	
	public Book searchByIsbn(String isbn) {
		for(int i = 0; i < size; i++) {
			if(books[i].getIsbn().equals(isbn)) {
				return books[i];
			}
		}
		return null;
	}
	
	public Book[] searchByTitle(String title) {
		int count = 0;
		for(int i = 0; i < this.size; i++) {
			if(books[i].getTitle().contains(title)) {
				count++;
			}
		}
		Book[] bok = new Book[count];
		int idx = 0;
		for(int i = 0; i < this.size; i++) {
			if(books[i].getTitle().contains(title)) {
				bok[idx++] = books[i];
			}
		}
		return bok;
	}
	
	public Magazine[] getMagazines() {
		int count = 0;
		for(int i = 0; i < size; i++) { 
			if(books[i] instanceof Magazine) {
				count++;
			}
		}
		Magazine[] mag = new Magazine[count];
		int idx = 0;
		for(int i = 0; i < size; i++) {
			if(books[i] instanceof Magazine) {
				mag[idx++] = (Magazine) books[i];
			}
		}
		return mag;
	}
	
	public Book[] getBooks() {
		int count = 0;
		for(int i = 0; i < size; i++) {
			if(!(books[i] instanceof Magazine)) {
				count++;
			}
		}
		Book[] bok = new Book[count];
		int idx = 0;
		for(int i = 0; i < size; i++) {
			if(!(books[i] instanceof Magazine)) {
				bok[idx++] = books[i];
			}
		}
		return bok;
	}
	
	public int getTotalPrice() {
		if(size == 0) return 0;
		
		int total = 0;
		for(int i = 0; i < size; i++) {
			total += books[i].getPrice();
		}
		return total;
	}
	
	public double getPriceAvg() {
		if(size == 0) return 0;
		
		int total = 0;
		for(int i = 0; i < size; i++) {
			total += books[i].getPrice();
		}
		return (double)total/size;
	}


}
