package ws_06_4;

public class RestaurantManager {
	
	private RestaurantManager() {
		
	}
	
	private static RestaurantManager manager = new RestaurantManager();
	public static RestaurantManager getManager() {
		return manager;
	}
	
	private final int MAX_RESTAURANT_SIZE = 100;
	private final int MAX_REVIEW_SIZE = 100;
	
	Restaurant[] restaurants = new Restaurant[MAX_RESTAURANT_SIZE];
	Review[] reviews = new Review[MAX_REVIEW_SIZE];
	
	int restaurantSize = 0;
	int reviewSize = 0;
	
	
	public KoreanRestaurant[] getKoreanRestaurantList() {
		int count = 0;
		for(int i = 0; i < restaurantSize; i++) {
			if(restaurants[i] instanceof KoreanRestaurant) {
				count ++;
			}
		}
		KoreanRestaurant[] korres = new KoreanRestaurant[count];
		int idx = 0;
		for(int i = 0; i < restaurantSize; i++) {
			if(restaurants[i] instanceof KoreanRestaurant) {
				korres[idx++] = (KoreanRestaurant) restaurants[i];
			}
		}
		return korres;		
	}
	
	
	public Restaurant[] getNonKoreanRestaurants() {
		int count = 0;
		for(int i = 0; i < restaurantSize; i++) {
			if(!(restaurants[i] instanceof KoreanRestaurant)) {
				count ++;
			}
		}
		Restaurant[] res = new Restaurant[count];
		int idx = 0;
		for(int i = 0; i < restaurantSize; i++) {
			if(!(restaurants[i] instanceof KoreanRestaurant)) {
				res[idx++] = restaurants[i];
			}
		}
		return res;		
	}
	
	
	
	public void addRestaurant(Restaurant restaurant) {
		if(restaurantSize < restaurants.length) {
			restaurants[restaurantSize++] = restaurant;
		}
	}
	
	public void addReview(Review review) {
		if(reviewSize < reviews.length) {
			reviews[reviewSize++] = review;
		}
	}
	
	public void removeRestaurant(int resId) {
		int idx = -1;
		for(int i = 0; i < restaurantSize; i++) {
			if(restaurants[i].getResId() == resId) {
				idx = i;
				break;
			}
		}
		if(idx == -1) {
			System.out.println("해당 resId 레스토랑 없음");
		}
		for(int i = idx; i < restaurantSize; i++) {
			restaurants[i] = restaurants[i + 1];
		}
		restaurants[restaurantSize - 1] = null;
		restaurantSize--;		
	}
	
	public void removeComment(int reviewId) {
		int idx = -1;
		for(int i = 0; i < reviewSize; i++) {
			if(reviews[i].getReviewId() == reviewId) {
				idx = i;
				break;
			}
		}
		if(idx == -1) {
			System.out.println("해당 reviewId 리뷰 없음");
		}
		for(int i = idx; i < reviewSize; i++) {
			reviews[i] = reviews[i + 1];
		}
		reviews[reviewSize - 1] = null;
		reviewSize--;		
	}
	
	public Restaurant[] getRestaurantList() {
		Restaurant[] res = new Restaurant[restaurantSize];
		for(int i = 0; i < restaurantSize; i++) {
			res[i] = restaurants[i];
		}
		return res;
	}
	
	public Review[] getReviewList() {
		Review[] rev = new Review[reviewSize];
		for(int i = 0; i < reviewSize; i++) {
			rev[i] = reviews[i];
		}
		return rev;
	}
	
	public Restaurant getRestaurant(int resId) {
		for(int i = 0; i < restaurantSize; i++) {
			if(restaurants[i].getResId() == resId) {
				return restaurants[i];
			}
		}
		return null;
	}
	
	public Review getReview(int reviewId) {
		for(int i = 0; i < reviewSize; i++) {
			if(reviews[i].getReviewId() == reviewId) {
				return reviews[i];
			}
		}
		return null;
	}
	

}
