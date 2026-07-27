package ws_06_4;

public class RestaurantTest {
	public static void main(String[] args) {
		RestaurantManager manager = RestaurantManager.getManager();
		
		manager.addRestaurant(new Restaurant(401, "도마29", "대구", "연어초밥", 8));
		manager.addRestaurant(new Restaurant(301, "마포리 1987", "서울", "마포리스테이크", 7));
		manager.addRestaurant(new Restaurant(601, "성심당", "대전", "튀김소보로", 8));
		
		manager.addRestaurant(new KoreanRestaurant(101, "을밀대", "서울", "물냉면", 9, "02-717-1922", "No"));
		manager.addRestaurant(new KoreanRestaurant(102, "도꼭지", "서울", "도미솥밥", 8, "02-711-0431", "15:00 ~ 17:00"));
		
		
		manager.addReview(new Review(1, 601, "김싸피", "넘 맛있어요"));
		manager.addReview(new Review(2, 301, "이싸피", "넘 비싸요"));
		
		System.out.println("***************전체 맛집 목록***************");
		for(Restaurant r : manager.getRestaurantList()) {
			System.out.println(r);
		}
		
		
		System.out.println("\n***************한식 맛집 목록***************");
		for(Restaurant r : manager.getKoreanRestaurantList()) {
			System.out.println(r);
		}
		
		System.out.println("\n***************한식 제외 맛집 목록***************");
		for(Restaurant r : manager.getNonKoreanRestaurants()) {
			System.out.println(r);
		}
		
		System.out.println("\n***************리뷰 목록***************");
		for(Review r : manager.getReviewList()) {
			System.out.println(r);
		}
		
		System.out.println("\n***************resId가 301인 맛집***************");
		Restaurant res = manager.getRestaurant(301);
		if(res != null) {
			System.out.println(res);
		}
		else {
			System.out.println("해당 resId가 없음");
		}
		
		System.out.println("\n***************reviewId가 1인 리뷰***************");
		Review rev = manager.getReview(1);
		if( rev != null) {
			System.out.println(rev);
		}
		else {
			System.out.println("해당 reviewId가 없음");
		}		
	}
}