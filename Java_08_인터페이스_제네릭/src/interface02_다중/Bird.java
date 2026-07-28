package interface02_다중;

// 인터페이스는 다중 상속 가능 -> 메서드에 구현부가 없기때문
public interface Bird extends Swimmable, Flyable {
	void eat();

}
