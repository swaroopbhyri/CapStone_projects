package fle_handling;

import java.util.List;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class listthoooo {
public static void main(String[] args) throws IOException {
	List<String> l=new ArrayList<String>();
	BufferedReader br=new BufferedReader(new FileReader("Sample.txt"));
	String line;
	while((line=br.readLine())!=null) {
		l.add(line);
	}
	for(String line1:l) {
		System.out.println(line1);
		br.close();
	}
}
}
