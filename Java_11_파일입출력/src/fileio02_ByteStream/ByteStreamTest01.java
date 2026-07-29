package fileio02_ByteStream;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteStreamTest01 {
	public static void main(String[] args) {
		// 프로젝트 내의 dog.jpg 복붙하기
		FileInputStream fis = null;
		FileOutputStream fos = null;
		try {
			fis = new FileInputStream("dog.jpg");
			fos = new FileOutputStream("dog-copy.jpg");
			
			int b; // byte를 담을 변수
			while( (b=fis.read()) != -1) {
				fos.write(b);
			}
			
			
		} catch (FileNotFoundException e) {
			System.out.println("파일 없음 이슈");
		} catch(IOException e) {
			System.out.println("통로 입출력 이슈");
		} finally {
			// 통로를 닫는 코드를 쓰자
			try {
			if(fis != null) {
				fis.close();
			}
			if(fos != null) {
				fos.close();
			}
		}catch (IOException e) {
			e.printStackTrace();
		}
		
		
		// 더이상 수행할 코드가 없고, 예외도 안걸려서 잘 종료가 되었다.
		// 사실 문제가 있다 -> 통로를 닫지 않았다.
		
		
		
		
				
		
		
		
		
		
		
	}
}
}
