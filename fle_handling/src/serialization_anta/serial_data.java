package serialization_anta;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class serial_data {
public static void main(String[] args) {
	employee e=new employee();
	try {
		FileWriter fw=new FileWriter("employee.txt");
		BufferedWriter bf=new BufferedWriter(fw);
		bf.newLine();
		bf.write(e.toString());
		bf.newLine();
		bf.close();
		fw.close();
	} catch (IOException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}
}
}
