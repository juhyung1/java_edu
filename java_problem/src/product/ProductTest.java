package product;

public class ProductTest {

	public static void main(String[] args) {
		ProductManager pm = ProductManager.getManager();
		
		
		Product p1 = new Product("pr001", "버즈", 180000, 30, "삼성", "노이즈 캔슬링");
		Product p2 = new Product("pr002", "워치", 270000, 50, "삼성", "무선 충전");
		Product p3 = new Product("pr003", "폴더블", 1800000, 10, "삼성", "최신 핸드폰");
		
		pm.addProduct(p1);
		pm.addProduct(p2);
		pm.addProduct(p3);
		
		// 전체 상품 폭록
		System.out.println("********************* 상품 목록 *********************");
		for(Product p : pm.getProductList()) {
			System.out.println(p);
		}
		
		// 코드로 조회
		System.out.println("\n********************* 상품 조회: pr002 *********************");
		Product find = pm.searchByCode("pr002");
		System.out.println(find);
		
		// 상품 수정
		System.out.println("********************* 상품 수정: pr002 *********************");
		Product update = new Product("pr002", "기계식 키보드 Pro", 135000, 30, "SsafyKey", "적축 스위치로 변경");
		pm.updateProduct(update);
		System.out.println(pm.searchByCode("pr002"));
		
		// 상품 판매
		System.out.println("********************* 상품 판매: pr001 *********************");
		pm.sell("pr001");
		System.out.println(pm.searchByCode("pr001"));
		
		// 리뷰 등록
		Review r1 = new Review(1, "r001", "김싸피", "제품이 너무 훌륭해요!");
		Review r2 = new Review(2, "r002", "이싸피", "제품이 너무 별로에요");
		Review r3 = new Review(3, "r003", "박싸피", "가격이 너무 비싸요");
		
		pm.addReview(r1);
		pm.addReview(r2);
		pm.addReview(r3);
		
		// 리뷰 목록
		
		
		
		

	}

}
