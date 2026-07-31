package com.ssafy.json;

import com.google.gson.Gson;

public class GsonTest01 {
	// GSON 라이브러리를 직접 등록
	public static void main(String[] args) {
		
		Gson gson = new Gson(); // 객체를 통해 JSON <-> Java 객체
		
		// 1. 자바 객체 -> JSON 데이터(문자열)로 만들기
		Student st = new Student("Yang", "Computer", "JavaB");		
		System.out.println(st);
		
		String jsonData = gson.toJson(st);
		System.out.println(jsonData);
		String jsonData2 = "{\"studentId\":1,\"name\":\"Yang\",\"major\":\"Computer\",\"track\":\"JavaB\"}";
		
		// 2. JSON 데이터(문자열) -> 자바객체로 만들기
		Student st2 = gson.fromJson(jsonData, Student.class);
		System.out.println(st2);
		
		
		
		
		
		
		
		
		
	
}
}
