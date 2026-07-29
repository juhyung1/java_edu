package throws_test;

import java.io.FileNotFoundException;
import java.io.IOException;


class Parent {
	void method1() throws IOException {
		
	}
	
	void method2() throws ClassNotFoundException{
		
	}
	
}

class Child extends Parent {
	@Override
	void method1() throws FileNotFoundException {
		
	}
	
//	@Override
//	void method2() throws Exception {
//// 자식을 부모보다 더 큰 예외를 던질 수 없다.
//	}
	
}


public class ThrowsTest03 {

	

}
