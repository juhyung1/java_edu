package interface02_다중;

public class Duck implements Flyable, Swimmable{

	@Override
	public void swim() {
		System.out.println("오리는 수영을 할 수 있다");
		
	}

	@Override
	public void fly() {
		System.out.println("날개로 하늘을 난다.");
		
	}
	

}
