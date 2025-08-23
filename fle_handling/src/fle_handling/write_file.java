package fle_handling;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class write_file {
public static void main(String[] args) {
	try {
		BufferedWriter w=new BufferedWriter(new FileWriter("Sample.txt"));
		w.write("Hello");
		w.newLine();
		w.write("Welcome to java");
		w.close();
		System.out.println("write file successfully");
	}
	catch(IOException e) {
		e.printStackTrace();
	}
}
}
