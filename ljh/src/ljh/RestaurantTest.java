package ljh;

public class RestaurantTest {
	public static void main(String[] args) {
		Restaurant res1 = new Restaurant();
		Review rev1 = new Review();
		
		
		res1.resId = 101;
		res1.name = "을밀대";
		res1.address = "서울";
		res1.signatureMenu = "냉면";
		res1.rate = 4;
		
		rev1.reviewId = 1;
		rev1.resId = 101;
		rev1.writer = "김싸피";
		rev1.content = "너무 맛있네요.";
		
		Restaurant res2 = new Restaurant(401, "도마29", "대구", "연어초밥", 3);
		
		Review rev2 = new Review(2, 401, "나싸피", "연어 초밥은 여기가 최고!");
	


		System.out.println("**********************맛집목록**********************");
		System.out.println(res1.toString());
		System.out.println(res2.toString());

		System.out.println("**********************리뷰목록**********************");
		System.out.println(rev1.toString());
		System.out.println(rev2.toString());
		


	}
}