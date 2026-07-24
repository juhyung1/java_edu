package com.ssafy.pjt; // 패키지 경로

//import	.* 올수도 있다. (의미를  명확하게 알고 있자)
// 내가 직접 작성은 안했지만.... -> import java.lang.*;

public class Person {
	// 클래스 다이어그램 -> 작성하는 것이 원칙
	// 보통은 고유 식별자가 있으면 좋아!
//	private int id;
	private String name; // 동명이인은 없다!
	private int age;
	private String mbti;
	private boolean hungry;
	
	
	// 기본 생성자
	public Person() {
		
	}
	
	public Person(String name, int age, String mbti, boolean hungry) {
		this.hungry = hungry;
	}
	// 필요한 것만 모아서 기본값은 그대로 두고 생성자를 만들 수도 있다.
	// alt + shift + s > O
	public Person(String name, int age, String mbti) {
		super();
		this.name = name;
		this.age = age;
		this.mbti = mbti;
	}
	
	
	// 접근자 & 설정자(getter, setter) (모든 필드가 전부 있어야 하나? -> 필요시)
	// alt + shift + s > O
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getMbti() {
		return mbti;
	}

	public void setMbti(String mbti) {
		this.mbti = mbti;
	}

	public boolean isHungry() {
		return hungry;
	}

	public void setHungry(boolean hungry) {
		this.hungry = hungry;
	}
	
	
	// toString() 메서드를 만들면 된다.
	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + ", mbti=" + mbti + ", hungry=" + hungry + "]";
	}
	
	// 객제 정보를 출력하자
//	public String info() {
//		return name + "....";
//	}
//	
	
	
	
	
	
	
	
	

}
