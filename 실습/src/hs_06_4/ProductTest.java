package hs_06_4;

import java.util.Arrays;

public class ProductTest {
	
	public static void main(String[] args) {
		ProductManager manager = ProductManager.getManager();
		
		manager.addProduct(new Product("P00001", "우주폰S", 500000, 100, "삼성", "삼성에서 출시한 우주폰S입니다."));
		manager.addProduct(new Product("P00002", "우주폰L", 1000000, 10, "삼성", "삼성에서 출시한 우주폰L입니다."));
		manager.addProduct(new Product("P00003", "우주폰T", 300000, 30, "삼성", "삼성에서 출시한 우주폰T입니다."));
		manager.addProduct(new Product("P00004", "우주폰K", 400000, 20, "삼성", "삼성에서 출시한 우주폰K입니다."));
		manager.addProduct(new Product("P00005", "우주폰A", 700000, 50, "삼성", "삼성에서 출시한 우주폰A입니다."));
		
		
		
		
		manager.addProduct(new Refrigerator("R00001", "S냉장고", 1000000, 20, "삼성", "삼성에서 출시한 스마트 냉장고입니다.", "냉장고", 1000, true, 2021));
		manager.addProduct(new Refrigerator("R00002", "L냉장고", 100000, 10, "엘리스", "에리스 저가형 냉장고.", "냉장고", 300, false, 2022));
		manager.addProduct(new Refrigerator("R00003", "T냉장고", 3000000, 200, "로보", "로보에서 출시한 AI냉장고입니다.", "냉장고", 1200, true, 2022));
		manager.addProduct(new Refrigerator("R00004", "K냉장고", 500000, 50, "코라", "코라에서 출시한 보급형냉장고입니다.", "냉장고", 700, false, 2021));
		manager.addProduct(new Refrigerator("R00005", "A냉장고", 1000000, 10, "에이스", "에이스에서 출시한 스마트냉장고입니다.", "냉장고", 800, true, 2022));
		
		
		manager.addReview(new Review(1, "001", "김싸피", "훌륭해요"));
		manager.addReview(new Review(2, "002", "이싸피", "너무 비싸요"));
		manager.addReview(new Review(3, "003", "박싸피", "가성비 좋아요"));
		
		System.out.println("***************** 제품 목록 *****************");
//		System.out.println(Arrays.toString(manager.getProductList()));
		for(Product p : manager.getProductList()) {
			System.out.println(p);
		}
		
		System.out.println("\n***************** 냉장고 목록 *****************");
		for(Product p : manager.getProducts()) {
			System.out.println(p);
		}
		
		
		System.out.println("\n***************** 냉동고 있는 목록 *****************");
		for(Refrigerator r : manager.getRefrigeratorsFreezer(true)) {
			System.out.println(r);
		}
		
		System.out.println("\n***************** S 들어간 이름 검색 *****************");
		for(Product p : manager.searchByName("S")) {
			System.out.println(p);
		}
		
		System.out.println("\n***************** 리뷰 목록 *****************");
		for(Review r : manager.getProductReview(null)) {
			System.out.println(r);
		}
		
		System.out.println("\n***************** 재고 총 가격 *****************");
		System.out.println(manager.getTotalPrice());
		
		System.out.println("\n***************** R00001 5개 판매 *****************");
		int result = manager.sell("R00001", 5);
		
		for(Product p : manager.getProductList()) {
			System.out.println(p);
		}
		
	
		
		System.out.println("\n***************** 재고 총 가격 *****************");
		System.out.println(manager.getTotalPrice());
		
		
		
		
		
		
		
		
		
		
	}
	
	

}
