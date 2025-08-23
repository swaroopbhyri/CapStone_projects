package Exceptionhandling;

import java.util.Scanner;

public class boothubomalu {
	public static void main(String []args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("ni age entra tammudu");
		int age=sc.nextInt();
		try {
			if(age<18) {
				throw new agrade("pora pilla pichuka");
			}System.out.println("rara rasika raja");
		} catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
