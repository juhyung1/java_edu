package class05;

public class DogTest {
	private void maing() {
		Dog d = new Dog(); // d라는 인스턴스 생성, 생성자를 호출해야한다
		// 기본 생성를 컴파일러가 자동으로 만들어주었기 때문에 사용 가능
		
		d.name = "마루";
		d.age = 5;
		
		Dog d2 = new Dog("마리", 5);
		Dog d3 = new Dog(10);
		System.out.println(d3.name);

	}

}
