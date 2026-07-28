package generic01_nomal_box;

import interface03_메서드.MyClass1;

class Box {
	private Object obj;

	public Object getObj() {
		return obj;
	}

	public void setObj(Object obj) {
		this.obj = obj;
	}
	
	
}


public class BoxTest {
	public static void main(String[] args) {
		// 기초 자료형 8가지 (byte, short, int, long, boolean, char float, double)
		// 참조 자료형으로 바꿀 수 있는가....
		// Wrapper 클래스
		Byte b;
		short s;
		Integer i;
		long l;
		Boolean bb;
		Character c;
		Float f;
		Double d;
		
		int i1 = 10; // 객체인가요? X
		Integer i2 = 10; // 객체인가요? O // AutoBoxing
		Integer i3 = Integer.valueOf(i1); // 객체인가요? O Boxing
		
		int i4 = i2; // 객체인가요? X AutoUnBoxing
		int i5 = i3.intValue(); // 객체인가요? X UnBoxing
		
		
		/////////////////////////////////////////////////////
		
		Box box = new Box(); // 상자 하나 만들었다!
		
		box.setObj("문자열");
		System.out.println(box.getObj());
		
		box.setObj(1000);
		System.out.println(box.getObj());
		
		// 넣을 때는 그냥 들어가네 좋았어!
		// 꺼내서 사용하려고 한다면..
		if(box.getObj() instanceof String st) {
			System.out.println("문자열로 되어있으니 관련 작업을 수행~");
		}
		else if(box.getObj() instanceof Integer iii) {
			System.out.println("정수 관련된 작업을 ~~");
		}
		else if(box.getObj() instanceof MyClass1 m) {
			System.out.println("관련 작업을 ~~");
		}
		else {
			System.out.println("아무것도 아니면 ~~");
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
	}


}
