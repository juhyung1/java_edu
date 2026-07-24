package com.ssafy.pjt;

public class PersonTest {
	public static void main(String[] args) {
//		new PersonManager();
		PersonManager pm1 = PersonManager.getManager();
		PersonManager pm2 = PersonManager.getManager();
		PersonManager pm3 = PersonManager.getManager();
		
		Person p = new Person("Yang", 45, "ISTP", false);
		pm1.addPerson(p);
		Person p2 = new Person("Kim", 25, "ENFJ", true);
		pm3.addPerson(p2);
		System.out.println(pm2.size);
		
		for(Person tmp : pm2.getAll()) {
			System.out.println(tmp);
			System.out.println(tmp.toString());
			
			System.out.println(pm3.getDetail(null));
		}
	}

}
