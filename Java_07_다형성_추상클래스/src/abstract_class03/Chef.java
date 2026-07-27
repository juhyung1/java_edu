package abstract_class03;

public abstract class Chef {
	String name;
	int age;
	
	public void eat() {
		System.out.println("음식을 먹는다");
		
	}
	
	// 구현부가 사용되지 않아서 body 를 ;으로 대체
	// 미완성의 기능이 있으므로 인스턴스를 생성하면 안된다.
	public abstract void cook();
	// 추상메서드가 있어서 추상클래스로 할 수 밖에 없었다.
	// 추상 메서드가 없는데 추상 클래스로 지정할 수 있을까?

}
