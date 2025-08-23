package Exceptionhandling;

import java.util.Scanner;

public class voting {

	public static void main(String[] args) {
		System.out.println("please enter your age");
		Scanner sc = new Scanner(System.in);
		int age = sc.nextInt();
		try {
			if(age<18) {
				throw new minorageexception ("pillal ra meeru");
			
			}	System.out.println("voke ki notu");
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		

		
	}

}
