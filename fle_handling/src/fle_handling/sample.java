package fle_handling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class sample {
public static void main(String[] args) throws IOException {
	Path P=Paths.get("Sample212");
	BufferedWriter bf=new BufferedWriter(new FileWriter("Sample212.txt") );
	bf.write("Hiiiiii");
	bf.newLine();
	bf.write("byeee");
	bf.newLine();
	bf.write("tata");
	bf.newLine();
	bf.write("See u");
	System.out.println("SUucessfully written");
	
	BufferedReader br=new BufferedReader(new FileReader("Sample212.txt"));
	String line;
	if((line=br.readLine())!=null) {   //gives one line
		System.out.println(line);
	}
	else {
		System.out.println("File not found");
	
	
}
}}
