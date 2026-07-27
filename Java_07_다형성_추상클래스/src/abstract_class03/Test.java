package abstract_class03;

public class Test {
	public static void main(String[] args) {
		
		Chef[] chefs = new Chef[2];
		
		chefs[0] = new KFoodChef();
		chefs[1] = new JFoodChef();

		
		// Chef 클래스에 cook() 메서드가 있엇다면 동적바인딩에 의해서 잘 동작을 한다.
//		for(Chef chef : chefs) {
//			
//			chef.eat();
//			chef.cook();
//		}
		
		
		for(Chef chef : chefs) {
			chef.eat(); // 이건 그냥 가능함
			chef.cook();
			// cook() 동작시키고 싶다.
//			if(chef instanceof KFoodChef) {
//				KFoodChef k = (KFoodChef)chef;
//				k.cook();
//			}
//			else if(chef instanceof JFoodChef) {
//				JFoodChef j = (JFoodChef)chef;
//				j.cook();
//				((JFoodChef)chef).cook();
//			}
//			
//		else if(chef instanceof KFoodChef k) {
//				k.cook();
//			}
		}
		
		
		
	}

}
