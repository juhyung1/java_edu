package fileio02_ByteStream;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class CharacterStreamTest01 {
	public static void main(String[] args) {
		// 프로젝트 내의 dog.jpg 복붙하기
		
		try (FileInputStream fis = new FileInputStream("dog.jpg");
				FileOutputStream fos = new FileOutputStream("dog-copy2.jpg");){

			int b; // byte를 담을 변수
			while( (b=fis.read()) != -1) {
				fos.write(b);
			}
			
			
		} catch(IOException e) {
			System.out.println("통로 입출력 이슈");
		} 	
		
		
		
		
	}}



