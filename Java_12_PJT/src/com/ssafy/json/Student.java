package com.ssafy.json;

import java.io.Serializable;

public class Student implements Serializable, Comparable<Student> { // 객체 직렬화, 비교기준 명시(나와 너)

	private static final long serialVersionUID = 1L;
	
	private static int number = 1; // 클래스 변수(모든 인스턴스가 공유
	
	// 인스턴스 변수
	private int studentId; // number를 이용하여 고유한 학번을 부여함
	private String name;
	private String major;
	private String track;
	
	public Student() {
	}

	public Student(String name, String major, String track) {
		this.studentId = number++;
		this.name = name;
		this.major = major;
		this.track = track;
	}
	
	
//	public Student(int studentId, String name, String major, String track) {
//		number = studentId+1;
//		this.studentId = studentId;
//		this.name = name;
//		this.major = major;
//		this.track = track;
//	}

	public static int getNumber() {
		return number;
	}

//	public static void setNumber(int number) {
//		Student.number = number;
//	}

	public int getStudentId() {
		return studentId;
	}

//	public void setStudentId(int studentId) {
//		this.studentId = studentId;
//	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMajor() {
		return major;
	}

	public void setMajor(String major) {
		this.major = major;
	}

	public String getTrack() {
		return track;
	}

	public void setTrack(String track) {
		this.track = track;
	}

	// toString
	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", name=" + name + ", major=" + major + ", track=" + track + "]";
	}

	
	// 나와 너를 비교할 때
	@Override
	public int compareTo(Student o) {
		// 학번의 오름차순
		return this.studentId - o.studentId;
	}

}
