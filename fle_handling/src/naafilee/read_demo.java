package naafilee;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class read_demo {
public static void main(String[] args) throws IOException {
	File f=new File("DEMO.txt");
	try {
		f.createNewFile();
		System.out.println("File created");
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	
	
	BufferedWriter bw=new BufferedWriter(new FileWriter("DEMO.txt"));
	bw.write("hey man");
	bw.newLine();
	bw.write("bye ");
	System.out.println("sucessfully written");
	bw.close();
	
	PrintWriter pw=new PrintWriter(new FileWriter("DEMO.txt",true)); //to append to the current file we use true
	pw.println("hellooo");
	pw.println("tatataaaaaa");
	System.out.println("Sucessfully printed");
	pw.close();
	
	
	
	List<String> list = new ArrayList<String>();
	BufferedReader br=new BufferedReader(new FileReader("DEMO.txt"));
	String line;
	while((line=br.readLine())!=null) {
		list.add(line);
	}
	for(String l:list) {
		System.out.println(l);
		br.close();
	}
}
}
