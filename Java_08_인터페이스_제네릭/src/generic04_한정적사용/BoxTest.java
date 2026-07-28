package generic04_한정적사용;



// 직접 내용물을 저장한 박스

// 숫자만 넣을 수 있도록 제한을 걸어버림
class Box<T extends Number> {
	private T obj;

	public T getObj() {
		return obj;
	}

	public void setObj(T obj) {
		this.obj = obj;
	}	
}
//////////////////////////////////////////
/// 아래의 친구들로 ? (와일드카드 연습해보면 도움됨)
class Parent{}
class Child extends Parent{}
class GrandChild extends Child{}











/// ////////////////////////////////////////



public class BoxTest {
	public static void main(String[] args) {
		Box<Integer> box1 = new Box<>();
		Box<Double> box2 = new Box<>();
//		Box<String> bo32 = new Box<>(); // 안됨
		
		
		Box<?> box4 = new Box<Integer>();
		
		// Integer를 포함한 상속받고 있는 클래스들만 가능하다.
		Box<? extends Integer> box5 = new Box<>();
		
		// Double를 포함한 상속받고 있는 클래스들만 가능하다.		
		Box<? super Double> box6 = new Box<>();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}


}
