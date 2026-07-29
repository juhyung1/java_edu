package fileio04_보조스트림;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedTest {
	public static void main(String[] args) {
		method1();
		method2();
		
	}
	
	
	
	// 그냥 Reader 일단 노드 트스림 이용한 경우
	public static void method1() {
		try(FileReader fr = new FileReader("big_input.txt");
				FileWriter fw = new FileWriter("big_input_copy3.txt")) {
			
			// 시간 측정 후 비교를 해보자
			long start = System.nanoTime();
			int b;
			while((b = fr.read())!= -1) {
				fw.write(b);
			}
			long end = System.nanoTime();
			System.out.println("노드스트림 이용 : " + (end-start));	

		} catch (FileNotFoundException e) {	
			System.out.println("파일 없음 이슈");
		}catch (IOException e) {
			System.out.println("입출력 통로 이슈");
		}
	}
		
	
	// Bufferd 보조 스트림을 이용한 경우	
	
	public static void method2() {
		try(BufferedReader br = new BufferedReader(new FileReader("big_input.txt")); 
				BufferedWriter bw = new BufferedWriter(new FileWriter("big_input.copy4.txt"))) {
			
			// 시간 측정 후 비교를 해보자
			long start = System.nanoTime();
			String str;
			while((str = br.readLine())!= null) {
				bw.write(str);
				bw.newLine();
			}
			long end = System.nanoTime();
			System.out.println("노드스트림 이용 : " + (end-start));	

		} catch (FileNotFoundException e) {
			System.out.println("파일 없음 이슈");
		}catch (IOException e) {
			System.out.println("입출력 통로 이슈");

		}
	}
	

}
