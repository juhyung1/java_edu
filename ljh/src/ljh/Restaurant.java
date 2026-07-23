package ljh;

public class Restaurant {
	int resId;
	String name;
	String address;
	String signatureMenu;
	int rate;



	public Restaurant() { // 기본 생성자

	}

	public Restaurant(int resId, String name, String address,
		String signatureMenu, int rate) {
		this.resId = resId;
		this.name = name;
		this.address = address;
		this.signatureMenu = signatureMenu;
		this.rate = rate;

	}

	public String toString() {
		return "Restaurant [resId=" + resId + ", name=" + name + ", address=" + address +
		", signatureMenu=" + signatureMenu + ", rate=" + rate + "]";
	}
	
}
