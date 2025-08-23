package fle_handling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class readFile_demo {
	public static void main(String[] args) throws IOException {

			BufferedReader r =new BufferedReader(new FileReader("Sample.txt"));

		String line;
		if((line=r.readLine())!=null) {   //gives one line
			System.out.println(line);
		}
		else {
			System.out.println("File not found");
		}
		
//		while((line=r.readLine())!=null) {   //gives all lines
//			System.out.println(line);
//		}
		r.close();
		
	}
}
