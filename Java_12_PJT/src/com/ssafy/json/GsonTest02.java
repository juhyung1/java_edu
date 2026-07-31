package com.ssafy.json;

import java.awt.Window.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class GsonTest02 {
	// GSON 라이브러리를 직접 등록
	public static void main(String[] args) {
		
		Gson gson = new Gson(); // 객체를 통해 JSON <-> Java 객체
		
		// 1. 자바 객체배열 -> JSON 데이터(문자열)로 만들기
		Student st1= new Student("Yang", "Computer", "JavaB");		
		Student st2 = new Student("You", "Math", "JavaB");		
		Student st3 = new Student("Me", "Soccer", "JavaB");		
		Student st4 = new Student("He", "Computer", "JavaB");		
		
		Student[] sArr = new Student[4];
		sArr[0] = st1;
		sArr[1] = st2;
		sArr[2] = st3;
		sArr[3] = st4;
		
		System.out.println(Arrays.toString(sArr));
		String arrJson = gson.toJson(sArr);
		System.out.println(arrJson);
		

		
		// 2. JSON 데이터(문자열) -> 자바 객체배열로 만들기
		Student[] sArr2 = gson.fromJson(arrJson, Student[].class);
		System.out.println(Arrays.toString(sArr2));
		
		// 3. 리스트 -> JSON 형태로
		List<Student> sList = new ArrayList<>();
		sList.add(st1);
		sList.add(st2);
		sList.add(st3);
		sList.add(st4);
		System.out.println(sList);
		
		String listJson = gson.toJson(sList);
		System.out.println(listJson);
		
		// 4. JSON -> 리스트 형태로
		java.lang.reflect.Type studentListType = new TypeToken<ArrayList<Student>>() {			
		}.getType();
		
		
		ArrayList<Student> sList2 = gson.fromJson(listJson, studentListType );		
	
}
}
