import java.util.Arrays;

public class Q5_3의배수는나의적 {
	public static void main(String[] args) {
		int[][] arr = { { 1, 2, 3, 4, 5 }, { 1, 2, 3, 4, 5 }, { 1, 2, 3, 4, 5 }, { 1, 2, 3, 4, 5 }, { 1, 2, 3, 4, 5 } };
		int N = 5;

		// 행우선순회방식
		for (int i = 0; i < N; i++) {
			for (int j = 0; j < N; j++) {
				if (arr[i][j] % 3 == 0) {
					arr[i][j] = 0;
				} // 3의 배수쳌
			}
			System.out.println(Arrays.toString(arr[i]));
		}
		// 열우선순회방식
		for (int i = 0; i < N; i++) {
			for (int j = 0; j < N; j++) {
				if (arr[j][i] % 3 == 0) {
					arr[j][i] = 0;
				} // 3의 배수쳌
			}
		}

	}
}
