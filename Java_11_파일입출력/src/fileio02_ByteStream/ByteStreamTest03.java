package fileio02_ByteStream;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteStreamTest03 {
	public static void main(String[] args) {
		// 프로젝트 내의 dog.jpg 복붙하기
		
		try (FileInputStream fis = new FileInputStream("dog.jpg");
				FileOutputStream fos = new FileOutputStream("dog-copy3.jpg");){

			int b; // byte를 담을 변수
			// 버퍼(바구니)를 준비해서 한번에 확확 보내자
			byte[] buffer = new byte[100];
			
			while( (b=fis.read(buffer)) != -1) {
				fos.write(buffer, 0, b);
			}
			
			
		} catch(IOException e) {
			System.out.println("통로 입출력 이슈");
		} 	
		
		
		
		
	}}



