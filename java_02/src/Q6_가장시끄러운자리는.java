
public class Q6_가장시끄러운자리는 {
	public static void main(String[] args) {
		// 샘플테스트케이스 -> 답은 15가 나와야할것 같다.
		int[][] arr = new int[][] { { 1, 2, 3, 4 }, { 1, 2, 3, 4 }, { 1, 2, 3, 4 }, { 1, 2, 3, 4 } };

		int ans = 0; // 지금은 양수상황인것 같으니 시끄러운 소리 ->그래서 자연스럽게 0으로 했지만.. 이거 안될수도 있음
		int N = arr.length;

		for (int i = 0; i < N; i++) {
			for (int j = 0; j < N; j++) {
				int sum = arr[i][j];
				if (j - 1 >= 0)
					sum += arr[i][j - 1]; // 좌
				if (j + 1 < N)
					sum += arr[i][j + 1]; // 우
				if (i - 1 >= 0)
					sum += arr[i - 1][j]; // 상
				if (i + 1 < N)
					sum += arr[i + 1][j]; // 하

				if (sum > ans) {
					ans = sum;
				}
			}
		}//행우선탐색
		System.out.println(ans);

	}
}
