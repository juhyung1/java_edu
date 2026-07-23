
public class Java04_Operator {
	public static void main(String[] args) {
		// 산술연산자 : 수학적인 연산
		//  +, -, *, /, %(나머지)
		// 정수와정수를 연산 -> 정수
		// 정수와실수를 연산 -> 실수
		System.out.println(10+5);
		System.out.println(10-5);
		System.out.println(10*5);
		System.out.println(10/5);
		System.out.println(10%5);
		// 거듭제곱 연산 ** -> 자바는 없음
		System.out.println(Math.pow(10, 5));

		
		// 비교연산자 : 결과가 true/ false 값으로 나온다.
		int a = 100;
		System.out.println(a == 10);
		System.out.println(a != 10);
		System.out.println(a > 10);
		System.out.println(a < 10);
		System.out.println(a >= 10);
		System.out.println(a <= 10);
		

		
		// 논리연산자 : 해당 결과들고 t/f 형태로
		int b = 1000;
		System.out.println(a < 100 && b > 100);
		System.out.println(a < 100 || b > 100);
		
		// && : 둘 다 참 -> 참
		// || : 적어도 하나 참 -> 참
		// ! : 결과를 반대로
		// 단축평가를 잘 생각해보자 (생각보다 순서 중요함 : 알고리즘 풀 때)
		
			
		// 대입 복합 연산자
		int c = 10; // 대입 연산자
		c += 10; // 복합대입연산자 c = c + 10;
		
		
		// 단항 연산자(증감)
		int d = 100;
		d = -d;
		
		int e = 10;
		System.out.println(e++);
		System.out.println(++e);
		int aa = 10;
		int bb = ++aa;
		int cc = bb++;
		
		
		
		// 삼항 연산자 (조건)? (참):(거짓) 
		boolean isOk2 = (cc > 50) ? true : false;
		System.out.println(isOk2);
		
		
	}
}
