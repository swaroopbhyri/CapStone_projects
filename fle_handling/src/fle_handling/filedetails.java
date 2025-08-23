package fle_handling;

import java.io.File;

public class filedetails {
public static void main(String[] args) {
	File f=new File("Sample.txt");
	if(f.exists()) {
		System.out.println(f.getName());
		System.out.println("adress"+ f.getAbsolutePath());
		System.out.println();
	}
}
}
