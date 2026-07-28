package interface01;

// 완벽히 추상화된 설계도
public interface Myinterface {
	// 작성되는 메서드는 모든 추상메서드가 기본
	// 구현부는 작성하지 않음 ;으로 대체
	public abstract void method1();
	void method2(); // public abstract이 생략되어있음
	
	// 필드를 작성 (상수)
	public static final int NUMBER1 = 0;
	int NUMBER2 = 100; // publbic abstract이 생략
	
}
