package Exceptionhandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class throwdemo {
	public static void main(String[]args) throws FileNotFoundException {
		throwdemo f=new throwdemo();
		f.ramesh();
	
	}
	void ramesh() throws FileNotFoundException {
		this.suresh();
		
	}
	void suresh() throws FileNotFoundException { 
		this.kamesh();
		
	}
	void kamesh() throws FileNotFoundException {
		FileInputStream f =new FileInputStream("fkbsk");
		
	}

}
