package ljh;

public class Book {
	String isbn;
	String title;
	String author;
	String publisher;
	int price;
	String desc;
	
public Book() {
		
	}
	
	
	public Book(String isbn, String title, String author, String publisher,	int price, String desc) {
		
	this.isbn = isbn;
	this.title = title;
	this.author = author;
	this.publisher = publisher;
	this.price = price;
	this.desc = desc;		
	
	}
	
	public String toString() {
		return isbn + "\t|\t" + title + " \t|\t" + author + "\t|\t"	+ publisher + "\t|\t" + price + "\t|\t" + desc;
	}

}
