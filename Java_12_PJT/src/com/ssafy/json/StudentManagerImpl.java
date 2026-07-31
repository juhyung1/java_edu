package com.ssafy.json;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;


// 싱글톤으로 설계
public class StudentManagerImpl implements StudentManager {
	
	// 학생들의 목록(리스트, 배열)
	private List<Student> studentList = new ArrayList<>();
	private static StudentManager manager;
	private File file = new File("data/student.json");
	private Gson gson = new Gson();
	
	
	// 싱글톤 하려고 private 선언
	private StudentManagerImpl() {
		// TODO Auto-generated constructor stub
	}	
	
	

	@Override
	public boolean add(Student student) {
		if(studentList.size() >= 100) {
			System.out.println("더이상 학생을 관리할 수 없다.");
			return false;
		}
		studentList.add(student);
		return true;
	}
	
	// manager를 쓰게 해줘야됨
	public static StudentManager getManager() {
		if(manager == null) {
			manager = new StudentManagerImpl();
		}
		return manager;
	}
	
////////////////////////////////////////////////////////////////////

	@Override
	public List<Student> getAll() {
		return studentList;
	}

	@Override
	public Student getStudent(int studentId) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	
	// 일치 검색(정확하게 name과 동일해야만 검색이 된다.)
	// 보통 '양'이라고 검색을 하면 '양'을 포함한 모든 친구들이 전부 다 검색이 가능하다.
	@Override
	public Student[] searchName(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void update(Student student) throws StudentNotFoundException {
		// 반복문을 통해 찾아서 갈아끼고 return
		
		
		// 반복문에서 못찾았다면
		throw new StudentNotFoundException(student.getStudentId());
	}

	@Override
	public boolean delete(int studentId) {
		// 앞에서부터 탐색
		// 뒤에서부터 탐색
		// 1명만 지울꺼면 상관없음
		// 여러명 지울꺼면 뒤에서 부터 하는게 안전하다.
		return false;
	}

	@Override
	public void saveData() {
		// 저장을 프로그램 메모리에 있는 내용을 JSON으로 변경하고 파일로 내보내겠다. (출력)
		try(BufferedWriter bw = new BufferedWriter(new OutputStreamWriter( new FileOutputStream(file)))) {
			bw.write(gson.toJson(studentList));
			System.out.println("저장완료");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} 
		
	}

	@Override
	public void loadData() {
		// 파일에서 프로그램으로 데이터를 불러온다 (입력)
		if(file.exists()) {
			try(BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file)))) {
				String line;
				StringBuilder sb = new StringBuilder();
				while((line = br.readLine()) != null	) {
					sb.append(line);
				}
				
				
				// sb -> JSON 파일을 문자열로 바꾼 형태
				java.lang.reflect.Type studentListType = new TypeToken<ArrayList<Student>>() {					
				}.getType();
				
				
				studentList = gson.fromJson(sb.toString(), studentListType );		
				
				
				
				
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
			
			
			
			
			
		} // 파일이 존재하면 이거 수행하자
		
	}

}
