package product;


public class ProductManager {
	
private ProductManager() {
		
	}
	
	private static ProductManager manager = new ProductManager();
	
	public static ProductManager getManager() {
		return manager;
	}
	
	private final int MAX_PRODUCT_SIZE = 100;
	private final int MAX_REVIEW_SIZE = 1000;
	
	private Product[] productList = new Product[MAX_PRODUCT_SIZE];
	int pCount = 0;
	
	private Review[] reviewList = new Review[MAX_REVIEW_SIZE];
	int rCount = 0;
	
	
	// CRUD
	// create
	public void addProduct(Product product) {
		if(pCount < productList.length) {
			productList[pCount++] = product;
	}	else {
		System.out.println("상품 등록 개수 초과");
	}
}
	
	//read
	public Product[] getProductList() {
		Product[] list = new Product[pCount];
		for(int i = 0; i < pCount; i++) {
			list[i] = productList[i];
		}
		return list;
	}
	
	// read
	public Product searchByCode(String pCode) {
		for(int i = 0; i < pCount; i++) {
			if(productList[i].getpCode().equals(pCode)) {
				return productList[i];
			}
		}
		
		return null;
	}
	
	// update
	public boolean updateProduct(Product product) {
		for(int i = 0; i < pCount; i++) {
			if(productList[i].getpCode().equals(product.getpCode())) {
				productList[i].setpName(product.getpName());
				productList[i].setPrice(product.getPrice());
				productList[i].setQuantity(product.getQuantity());
				productList[i].setBrand(product.getBrand());
				productList[i].setDesc(product.getDesc());
				return true;
			}
		}
		return false;
	}
	
	// delete
	public boolean removeProduct(String pCode) {
		for(int i = 0; i < pCount; i++) {
			if(productList[i].getpCode().equals(pCode)) {
				productList[i] = productList[--pCount];
				productList[pCount] = null;
				return true;
			}
		}
		return false;
	}
	
	// 판매
	public boolean sell(String pCode) {
		for(int i = 0; i < pCount; i++) {
			if(productList[i].getpCode().equals(pCode)) {
				if(productList[i].getQuantity() <= 0) {
					System.out.println("판매 불가능");
					return false;
				}
				productList[i].setQuantity(productList[i].getQuantity() - 1);
				return true;
			}
		}
		return false;
	}
	
	// review
	// create
	public void addReview(Review review) {
		if(rCount < reviewList.length) {
			reviewList[rCount++] = review;
	}	else {
		System.out.println("리뷰 등록 개수 초과");
	}
}
	
	// read
	public Review[] getProductReview(String pCode) {
		int count = 0;
		for(int i = 0; i < rCount; i++) {
			if(reviewList[i].getpCode().equals(pCode)) {
				count ++;
			}
		}
		
		Review[] result = new Review[count];
		int idx = 0;
		for (int i = 0; i < rCount; i++) {
			if(reviewList[i].getpCode().equals(pCode)) {
				result[idx++] = reviewList[i];
			}
		}
		return result;
	}
	
	// delete
	public boolean removeReview(int reviewId) {
		for(int i = 0; i < rCount; i++) {
			if(reviewList[i].getReviewId() == reviewId) {
				reviewList[i] = reviewList[--rCount];
				reviewList[i] = null;
				return true;
			}
		}
		return false;
	}
	
		

}
