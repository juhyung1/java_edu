package level5;

public class Person {
	
	String name;
    int age;
    double height;
    String hobby;

    public Person() {

    }
    
    public Person(String name, int age, double height, String hobby) {
    	this.name = name;
    	this.age = age;
    	this.height = height;
    	this.hobby = hobby;
    }

    void showInformation() {
        System.out.println("저의 이름은 " + name + " 입니다.");
        System.out.println("저의 나이는 " + age + " 입니다.");
        System.out.println("저의 키는 " + height + " 입니다.");
        System.out.println("저의 취미는 " + hobby + " 입니다.");   

    }

}
