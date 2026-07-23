package level5;

public class aaaaaa {
	public static void main(String[] args) {
System.out.println("클래스는 관련 있는 변수와 함수를 묶어서 만든 사용자 정의 자료형 입니다."); // hint2. "type"의 한글 명칭
		
		System.out.println("클래스의 속성(Attribute) == 필드");
		System.out.println("클래스의 동작(Behavior) == 메서드");
		
		System.out.println("클래스를 통해 생성된 객체를 인스턴스라고 합니다.");
		
		System.out.println("클래스 선언 방법은 [접근제한자] [활용클래스] class 클래스이름 { ... } 과 같은 형식입니다.");
		
		System.out.println("사람을 객체로 표현 했을 때, 사람의 이름, 나이, 취미 같은 것들은 필드라고 할 수 있습니다.");
		System.out.println("사람을 객체로 표현 했을 때, 자기 소개를 한다, 공부를 한다 같은 것들은 메서드라고 할 수 있습니다.");
		
		System.out.println("메서드의 선언 방법은 [접근제한자] [활용클래스] [반환타입] 메서드이름 ( [매개변수] ) { ... } 과 같은 형식입니다. ");
		
		System.out.println("반환타입은 메서드를 선언할 때 지정되고, 없으면 void 가 됩니다."); // hint3. 마지막 밑줄은 영문(alphabet)입니다.
		
		// hint4. 아래 두 줄은 같은 주어(subject)를 서술하고 있습니다.
		System.out.println("메서드를 호출하기 위해서는 인스턴스가 선언되어 있는 클래스에 접근해야 합니다.");
		System.out.println("메서드를 호출하는 방법은 클래스/객체이름.메서드이름( [인자] ) 과 같은 형식으로 호출합니다.");
		
		// hint5. 아래 두 줄은 같은 주어(subject)를 서술하고 있습니다.
		System.out.println("생성자는 객체를 생성할때 실행되는 메서드 입니다. new 키워드와 함께 호출되며 클래스 이름과 동일합니다."); // hint6. 마지막 밑줄은 영문(alphabet)입니다.
		System.out.println("생성자는 번환타입을 갖지 않으며, 객체가 생성될 때 반드시 호출됩니다. 만약 하나도 정의되어 있지 않다면 default 생성자가 호출됩니다.");
		
		System.out.println("this는 참조 변수로써 객체 자신을 가리킵니다.");
	}

}
