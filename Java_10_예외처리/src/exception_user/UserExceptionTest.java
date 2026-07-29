package exception_user;

public class UserExceptionTest {
	public static String[] fruits = {"딸기", "망고", "복숭아", "샤인머스캣", "두리안", "블루베리"};
	

	public static void main(String[] args) {
		try {
			sell2("복숭아");
			sell2("복숭아");
		} catch (FruitNotFoundRuntimeException e) {
			System.out.println(e.getMessage());
//			System.out.println(e.getName());
		}
		

	}
	
	// 과일판매
	public static void sell(String name) throws FruitNotFoundException {
		// 과일 전체 목록 순회
		for(int i = 0; i < fruits.length; i++) {
//			if(fruits[i].equals(name)) {
				if(name.equals(fruits[i])) {
				System.out.println("판매완료");
				fruits[i] = null; // 빵꾸 생김 -> 앞으로 밀착해도 좋음
				return; // void이기 때문에 return이 가능
			}
		}// 과일 탐색 for문
		
		// return;
		
		// 중간에 return이 되지 않았다면 해당 과일은 없음
		
		throw new FruitNotFoundException(name);
		
	}
	
	public static boolean sell2(String name) {
		for(int i = 0; i < fruits.length; i++) {
			if(name.equals(fruits[i])) {
				System.out.println("런타임 판매완료");
				fruits[i] = null;
				return true;
			}
		}
//		return false; // 중간에 판매가 되지 않았다면 판매 실패
		throw new FruitNotFoundRuntimeException(name);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
