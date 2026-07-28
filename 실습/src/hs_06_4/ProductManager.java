package hs_06_4;

public class ProductManager {
		
		private ProductManager () {
			
		}
		
		private static ProductManager manager = new ProductManager();
		public static ProductManager getManager() {
			return manager;
		}
		
		public final int MAX_PRODUCT_SIZE = 100;
		public final int MAX_REVIEW_SIZE = 100;
		
		Product[] products = new Product[MAX_PRODUCT_SIZE];
		Review[] reviews = new Review[MAX_REVIEW_SIZE];
		
		
		int pCount = 0;
		int rCount = 0;
		
		//CRUD
		public boolean addProduct(Product product) {
			if(pCount < products.length) {
				products[pCount++] = product;
				return true;
			}
			return false;
		}
		
		public boolean updateProduct(Product product) {
			for(int i = 0; i < pCount; i++) {
				if(products[i].getpCode().equals(product.getpCode())) {
					products[i] = product;
					return true;
				}
			}
			return false;
		}
		
		public boolean removeProduct(String pCode) {
			int idx = -1;
			for(int i = 0; i < this.pCount; i++) {
				if(products[i].getpCode().equals(pCode)) {
					idx = i;
					break;
				}
			}
			if(idx == -1) {
				System.out.println("해당 pCode가 없음");
			}
			for(int i = 0; i < this.pCount; i++) {
				if(products[i].getpCode().equals(pCode)) {
					products[i] = products[i + 1];
				}
				products[pCount - 1] = null;
				pCount--;
				return true;
			}
			return false;
		}
		
		
		public int sell(String pCode, int cnt) {
			for(int i = 0; i < pCount; i++) {
				if(products[i].getpCode().equals(pCode)) {
					if(products[i].getQuantity() < cnt) {
						System.out.println("상품 개수보다 판매 개수가 더 커서 팔 수 없습니다.");
						return -1;
					} // 작은 if
					else {
						products[i].setQuantity(products[i].getQuantity() - cnt);						
					} // else
				} // 큰 if
				
				
			}	
			return -1;			
		}
		
		// 전체 리스트
		public Product[] getProductList() {
			Product[] pro = new Product[pCount];
			for(int i = 0; i < pCount; i++) {
				pro[i] = products[i];
			}
			return pro;
		}
		
		
		public Product searchByCode(String pCode) {
			for(int i = 0; i < pCount; i++) {
				if(products[i].getpCode().equals(pCode)) {
					return products[i];
				}
			}
			return null;
		}
		
		
		public boolean addReview(Review review) {
			if(rCount < reviews.length) {
				reviews[rCount++] = review;
				return true;
			}
			return false;
		}
		
		public boolean removeReview(int reviewId) {
			int idx = -1;
			for(int i = 0; i < rCount; i++) {
				if(reviews[i].getReviewId() == reviewId) {
					idx = i;
					break;
				}
			}
			if(idx == -1) {
				System.out.println("해당 reviewId가 없습니다.");
			}
			for(int i = idx; i < rCount; i++) {
				reviews[i] = reviews[i + 1];				
			}
			reviews[rCount - 1] = null;
			rCount--;
			return true;			
		}
		
		public Review[] getProductReview(String pCode) {
			Review[] rev = new Review[rCount];
			for(int i = 0; i < rCount; i++) {
				rev[i] = reviews[i];
			}
			return rev;
		}
		
		
		public Product[] searchByName(String name) {
			int count = 0;
			for(int i = 0; i < pCount; i++) {
				if(products[i].getpName().contains(name)) {
					count ++;
				}
			}
			Product[] pro = new Product[count];
			int idx = 0;
			for(int i = 0; i < pCount; i++) {
				if(products[i].getpName().contains(name)) {
					pro[idx++] = products[i];
				}
			}
			return pro;			
			
		}
		
		public long getTotalPrice() {
			long total = 0;
			for(int i = 0; i < pCount; i++) {
				total += (long) products[i].getPrice() * products[i].getQuantity();
			}
			return total;
		}
		
		
		public Product[] getProducts() {
			int count = 0;
			for(int i = 0; i < pCount; i++) {
				if(products[i] instanceof Refrigerator) {
					count ++;
				}
			}
			Product[] pro = new Product[count];
			int idx = 0;
			for(int i = 0; i < pCount; i++) {
				if(products[i] instanceof Refrigerator) {
					pro[idx++] = products[i];
				}
			}
			return pro;			
		}
		
		public Refrigerator[] getRefrigerators() {
			int count = 0;
			for(int i = 0; i < pCount; i++) {
				if(!(products[i] instanceof Refrigerator)) {
					count ++;
				}
			}
			Refrigerator[] ref = new Refrigerator[count];
			int idx = 0;
			for(int i = 0; i < pCount; i++) {
				if(!(products[i] instanceof Refrigerator)) {
					ref[idx++] = (Refrigerator) products[i];
				}
			}
			return ref;			
		}
		
		public Refrigerator[] getRefrigeratorsFreezer(boolean freezer) {
			int count = 0;
			for(int i = 0; i < pCount; i++) {
				if(products[i] instanceof Refrigerator r) {
					if(r.isFreezer() == freezer) {
						count ++;
					}
				}
			}
			int idx = 0;
			Refrigerator[] ref = new Refrigerator[count];
			for(int i = 0; i < pCount; i++) {
				if(products[i] instanceof Refrigerator r) {
					if(r.isFreezer() == freezer) {
						ref[idx++] = r;
					}
				}
			}
			return ref;
		}
		
		
	

}
