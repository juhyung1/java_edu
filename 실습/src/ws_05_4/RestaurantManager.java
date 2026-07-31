package ws_05_4;

public class RestaurantManager {
	
	private RestaurantManager() {
		
	}
	
	private static RestaurantManager manager = new RestaurantManager();
	
	public static RestaurantManager getManager() {
		return manager;
	}
	
	
	private final int MAX_RESTAURANT_SIZE = 100;
	private final int MAX_REVIEW_SIZE = 1000;
	
	private Restaurant[] restaurants = new Restaurant[MAX_RESTAURANT_SIZE];
	private Review[] reviews = new Review[MAX_REVIEW_SIZE];
	
	
	int restaurantSize = 0;;
	int reviewSize = 0;
	
	
	// CRUD
	public boolean addRestaurant(Restaurant restaurant) {
		if(restaurantSize < MAX_RESTAURANT_SIZE) {
			restaurants[restaurantSize++] = restaurant;
			return true;
		}
		return false;
	}
	
	public boolean addReview(Review review) {
		if(reviewSize < MAX_REVIEW_SIZE) {
			reviews[reviewSize] = review;
			return true;
		}
		return false;
	}
	
	public boolean updateRestaurant(Restaurant restaurant) {
		for(int i = 0; i < restaurantSize; i++) {
			if(restaurants[i].getResId() == restaurant.getResId()) {
				restaur
			}
			
		}
		
	}
	
	public boolean removeRestaurant(int resId) {
		
	}
	
	

}
