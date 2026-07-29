package fileio03_CharacterStream;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CharacterStreamTest02 {
	public static void main(String[] args) {
		// 프로젝트 내의 big_input.txt 복붙하기
		
		try (FileReader fr = new FileReader("big_input.txt");
				FileWriter fow = new FileWriter("big_input_copy.jpg");){

			int b; // 문자를 전달한 크기
			while( (b = fr.read()) != -1) {
				fow.write(b);
			}
			
			
		} catch(IOException e) {
			System.out.println("통로 입출력 이슈");
		} 	
		
		
		
		
	}}



