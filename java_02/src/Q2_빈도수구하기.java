import java.util.Arrays;

public class Q2_빈도수구하기 {
	public static void main(String[] args) {
		// 0 ~ 9까지의 숫자가 적힌 배열이 주어진다.
		int[] nums = {3,3,4,5,2,1,2,4,5,6,7,8};
		//카운트를 하기 위한 배열을 생성
		int[] count = new int[10];
		for(int i = 0; i<nums.length; i++) {
//			int idx = nums[i];
//			count[idx] += 1;
			count[nums[i]]++;
		}//count 완료
//		System.out.println(Arrays.toString(count));
		
		//출력
		for(int i =0; i<count.length; i++) {
			if(count[i] != 0) {
				System.out.println(i+":"+count[i]+"번");
			}
		}
		
		
		
		
		
		
		
		
		
		
	}
}
