package fileio01_file;

import java.io.File;

public class FileTest {
	public static void main(String[] args) {
		// File 클래스 : 파일 & 폴더 관리하기 위한 클래스
		File f1 = new File("dog.jpg");
		
		System.out.println(f1.exists());
		System.out.println(f1.isFile());
		System.out.println(f1.isDirectory());
		
		System.out.println(f1.isAbsolute());
		System.out.println(f1.getAbsolutePath());
		
		File f2 = new File("C:\\java_workspace\\Java_11_파일입출력\\dog.jpg");
		System.out.println(f2.isAbsolute());
		
		
		File folder = new File("folder");
		System.out.println(folder.exists());
//		folder.mkdir();
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
