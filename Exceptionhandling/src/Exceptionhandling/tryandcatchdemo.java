package Exceptionhandling;
import java.util.InputMismatchException;
import java.util.Scanner;
public class tryandcatchdemo {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try {
			System.out.println("enter first number");
			int firstnum=sc.nextInt();
			System.out.println("enter second number");
			int secondnum=sc.nextInt();
			System.out.println(firstnum/secondnum);
		}
		catch(ArithmeticException x) {
			System.out.println("zero endk ichav bro");
		}
		catch(InputMismatchException x) {
			System.out.println("number ivu bro");
		}
	}

}
