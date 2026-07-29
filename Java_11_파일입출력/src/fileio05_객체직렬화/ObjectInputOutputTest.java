package fileio05_객체직렬화;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class ObjectInputOutputTest {
	public static void main(String[] args) {
//		Person p = new Person("Yang", 45);
//		
//		
//		// 메모리 상에 저장되어 있는 Yang 이라는 사람을 파일로 저장하자
//		// 프로그램 -> 파일 이동 (출력)
//		try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("person.txt")); ) {
//		oos.writeObject(p);	
//	
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
		
		
		// 파일 -> 프로그램 (입력)
		// 파일에서 데이터를 읽어서 메모리상에 올리겠다
		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream("person.txt"));) {
			Object obj = ois.readObject();
			System.out.println(obj); // 인간의 정보가 나옴 / 역직렬화 + 동적 바인딩에 의해서 나옴
			
//			if(obj instanceof Person p) {
//				System.out.println(p);
//			} -> 정석
			
			
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
		
		
		
		
		
		
	}

}
