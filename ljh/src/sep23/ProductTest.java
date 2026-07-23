package sep23;

public class ProductTest {
	public static void main(String[] args) {

		Product p1 = new Product();
		p1.pCode = "R00001";
		p1.pName = "S냉장고";
		p1.price = 1000000;
		p1.quantity = 20;
		p1.brand = "삼성";
		p1.desc = "삼성에서 출시한 스마트냉장고입니다.";


		
		Product p2 = new Product("P00001", "우주폰S", 500000, 100, "삼성", "삼성에서 출시한 우주폰S입니다.");


		Review r1 = new Review(1, "P00001", "yang", "성능이 아주 좋습니당~!");

		System.out.println("****************제품목록****************");
		System.out.println("Product [" + p1.toString() + "]");
		System.out.println("Product [" + p2.toString() + "]");
		System.out.println("****************리뷰내용****************");
		System.out.println("Review [" + r1.toString() + "]");
	}
}
