
public class Q1_최대최소합평균구하기 {
	// 입력을 받고 처리하는 형태
	public static void main(String[] args) {
		// 숫자는 아무거나 입력할 것! //범위는 1~1000
		int[] nums = { 64, 53, 123, 23, 444, 98, 12 };
		// 길이는 7
		int N = nums.length;

		// 1. 최솟값을 구하자. (큰 값으로 초기화)
//		int min = Integer.MAX_VALUE;
//		int min = 987654321;
//		int min = 1000; //주어진 범위에서 가장 큰 값을 
		int min = nums[0]; // 첫번째 인덱스로 결정
		for (int i = 0; i < N; i++) {
			if (min > nums[i]) {
				min = nums[i];
			}
		} // 전체를 순회하는 코드
		System.out.println(min);

		// 2. 최댓값을 구하자
		int max = 0; // 범위를 잘 살펴보고 결정하자!
		for (int i = N - 1; i >= 0; i--) {
//			max = Math.max(max, nums[i]);
			max = max < nums[i] ? nums[i] : max;
		}
		System.out.println(max);
		
		// 3. 총합
		int sum = 0;
		for(int i = 0; i<N; i++) {
			sum += nums[N-1-i];
		}
		System.out.println(sum);
		
		// 4. 평균(산술평균): 총합/배열의길이
		int avg = sum / N;
		double avg2 = (double)sum / N;
		
		System.out.println(avg);
		System.out.println(avg2);
		
		
		
		
		
		
		
		
		

	}// main
}
