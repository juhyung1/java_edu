package com.ssafy.json;

public class StudenManagerTest {

	public static void main(String[] args) {
//		do {
//			System.out.println("메뉴를 선택해주세요.");
//			System.out.println("1. 학생 등록");
//			System.out.println("2. 학생 전체조회");
//			System.out.println("3. 학생 상세조회");
//			
//		} while();
		
		
		
		StudentManager mgr = StudentManagerImpl.getManager();
		
		mgr.add(new Student("Yang", "Computer", "JavaB"));
		
		mgr.saveData();
		
		mgr.loadData();
		
		System.out.println(mgr.getAll());
		
		
		

		
		
		
		
		
		
		
		
		
		
		
		

	}

}
