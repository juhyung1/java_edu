import java.util.Arrays;

public class Array_05 {
	public static void main(String[] args) {
		// 2차원 배열 : 1차원 배열을 요소로 갖는 배열(1차원의 크기는 달라도 된다)
		// 배열 선언
		int[][] arr1; // 해당 방식으로 작성한다
		int[] arr2[];
		int arr3[][];

		// 배열 초기화
		int[][] arr4 = new int[2][];
//		int[][] arr5 = new int[][4]; 불가능
		int[][] arr6 = new int[3][3];

		// 값 지정
		int[][] arr7 = new int[][] { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
		int[][] arr8 = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
		
		// 출력
		for(int i = 0; i < arr7.length; i++) { // 행의 길이
			for(int j = 0; j < arr7[i].length; j++) {
				System.out.print(arr7[i][j] + " ");				
			}
			System.out.println();
		}
		
		// ..................................
		// 향상된 for문
		// for(자료형 변수명 : 반복할 것-배열)
		for(int[] arr : arr7) { // 자료형 변수형에는 1차원으로
			System.out.println(Arrays.toString(arr));
		}
		System.out.println(Arrays.deepToString(arr7));

	} // main

}
