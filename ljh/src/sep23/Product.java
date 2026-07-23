package sep23;

public class Product {
	//코드를 작성하세요.
	String pCode;
	String pName;
	int price;
	int quantity;
	String brand;
	String desc;


	public Product() {

	}

	public Product(String pCode, String pName, int price, int quantity,	String brand, String desc) {
		this.pCode = pCode;
		this.pName = pName;
		this.price = price;
		this.quantity = quantity;
		this.brand = brand;
		this.desc = desc;

	}

	public String toString() {
		return "pCode=" + pCode + ", pName=" + pName + ", price=" + price + ", quantity=" + quantity +
		", brand=" + brand + ", desc=" + desc;
	}
	

}
