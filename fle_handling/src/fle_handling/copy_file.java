package fle_handling;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class copy_file {
public static void main(String[] args) throws IOException {
	Path path = Paths.get("Sample212.txt");
	Path path2=Paths.get("copies.txt");
	//create file
	Files.createFile(path);
	System.out.println("FIle Created");
	//copy file
	Path copyPath = Paths.get("Samplecopy.txt");
	Files.copy(path, copyPath, StandardCopyOption.REPLACE_EXISTING);
	System.out.println("FIle Copied");
}
}
