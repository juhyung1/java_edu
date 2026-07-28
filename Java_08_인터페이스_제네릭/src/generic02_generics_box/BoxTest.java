package generic02_generics_box;



// 직접 내용물을 저장한 박스
class Box<T> {
	private T obj;

	public T getObj() {
		return obj;
	}

	public void setObj(T obj) {
		this.obj = obj;
	}	
	
	// 메서드에서만 사용할 제네릭을 지정하겠다.
	public <A> void printClassName(A item) {
		System.out.println(item.getClass().getName());
		
	}
	
	
	
	
}


public class BoxTest {
	public static void main(String[] args) {
		Box<Integer> box = new Box<>();
		box.printClassName("String");
		box.printClassName(12.5);
		box.<Long>printClassName(1000L);

		
		
		
		
		
		
		
		
	}


}
