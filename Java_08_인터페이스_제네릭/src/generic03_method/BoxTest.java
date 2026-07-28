package generic03_method;



// 직접 내용물을 저장한 박스
class Box<T> {
	private T obj;

	public T getObj() {
		return obj;
	}

	public void setObj(T obj) {
		this.obj = obj;
	}	
}


public class BoxTest {
	public static void main(String[] args) {
		
//		Box box = new Box(); // Object가 자동으로 들어간다 -> 비권장!
		
		Box<String> stringBox1 = new Box<String>(); // 정석
		Box<String> stringBox2 = new Box<>(); // 생성자 쪽에서 타입을 생략해도 괜찮다
//		Box<> stringBox3 = new Box<String>(); // 해당 방식으로는 작성 불가
		
		stringBox1.setObj("문자열");
//		stringBox2.setObj(1000); // 문자열 넣는 박스에 정수를 넣으려고 하니까 에러가 난다.
		
		
		// 넣을 때 확실하게 검사를 이미 마쳤으므로
		// 꺼낼 대는 무조건 문자열이다 라는 것을 알 수 있음
		System.out.println(stringBox1.getObj()); 
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}


}
