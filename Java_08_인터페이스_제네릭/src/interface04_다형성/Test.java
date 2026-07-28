package interface04_다형성;

public class Test {
	public static void main(String[] args) {
		KFoodChef k = new KFoodChef();
		k.cook();
		
		Chef c = new KFoodChef();
		c.cook();
		
		Chef c2 = new Chef() {

			@Override
			public void cook() {
				// TODO Auto-generated method stub				
			}
		};
	}
}

