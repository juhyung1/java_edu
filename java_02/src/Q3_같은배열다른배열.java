
public class Q3_같은배열다른배열 {
	public static void main(String[] args) {
		int[] arr1 = {1,2,3,4,5};
		int[] arr2 = {1,2,3,4,5};
		
		System.out.println(arr1 == arr2);
		
		boolean isOk = true;
		
		for(int i = 0; i<arr1.length; i++) {
			if(arr1[i] != arr2[i]) {
				isOk = false;
				break;
			}
		}
		//문자열은 == 로 될수도 있고 안될수도 있음
		System.out.println("pig" == "pig");
		//그래서 equals라는 메서드를 이용하여 비교할것
		System.out.println("pig".equals("pig"));
		
	}
}
