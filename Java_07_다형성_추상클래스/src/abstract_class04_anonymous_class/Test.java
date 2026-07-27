package abstract_class04_anonymous_class;

public class Test {
	public static void main(String[] args) {
		// 추상클래스 -> 인스턴스 생성 불가능
		// Chef 잘 만든 클래스 -> cook() 메서드가 추상메서드라서 -> 추상클래스가 됨
		// 1회 한정으로 사용하기 위해서 미완성이 부분을 구현하여
		// 객체를 생성할 수 있게 해준다.
		
		Chef chef = new Chef() {

			@Override
			public void cook() {
				System.out.println("중식을 요리한다.");
			}			
		};
		System.out.println(chef.age);
		System.out.println(chef.name);
		chef.eat();
		chef.cook();
		
	}
}
