package basiccodes;

import java.util.Scanner;

public class positiveornegative {
	public static void main(String[] args) {
		Scanner Scannerobject=new Scanner(System.in);
		System.out.println("enter a");
		int a=Scannerobject.nextInt();
		if (a>0) {
			System.out.println("positive");
		}
		else if(a==0) {
			System.out.println("0");
		}
		else {
			System.out.println("Negative");
		}
	}


}
