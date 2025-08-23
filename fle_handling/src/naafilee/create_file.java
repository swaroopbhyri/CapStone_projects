package naafilee;

import java.io.File;
import java.io.IOException;

public class create_file {
public static void main(String[] args) {
	File f=new File("DEMO.txt");
	try {
		f.createNewFile();
		System.out.println("File created");
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
