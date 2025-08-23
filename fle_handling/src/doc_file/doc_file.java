package doc_file;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class doc_file {
public static void main(String[] args) throws IOException {
	List<String> lines =new ArrayList<String>();
	FileInputStream r = new FileInputStream("Hello.docx");
	int line;
	while ((line=r.read())!=-1) {
		System.out.println((char)line);
	}
	for (String l:lines) {
		System.out.println(l);
	}
}
}
