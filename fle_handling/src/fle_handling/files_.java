package fle_handling;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class files_ {
public static void main(String[] args) throws IOException {
	Path path=Paths.get("SampleDemo");
	Files.createFile(path);
	System.out.println("File Created");
	
	//copyfile
	Path copypath=Paths.get("Samplecopy.txt");
	Files.copy(path,copypath,StandardCopyOption.REPLACE_EXISTING);
	System.out.println("File copied");
	
	//copyfile
		Path movedpath=Paths.get("Samplecopy.txt");
		Files.move(copypath,movedpath,StandardCopyOption.REPLACE_EXISTING);
		System.out.println("File copied");
	//deletefiles
		Files.delete(path);
		Files.delete(movedpath);
}
}
