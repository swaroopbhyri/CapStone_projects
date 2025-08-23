package fle_handling;

import java.io.File;
import java.io.IOException;

public class creteNew_file {
public static void main(String[] args) {
	File f=new File("Sample.txt");
	try {
		f.createNewFile();
		System.out.println(f.setWritable(true));
	} catch (IOException e) {
		System.out.println("File not found");
		System.out.println(e);
	}
}
}
