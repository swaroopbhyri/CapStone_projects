package comparisionoperatorsdemo;
import java.util.Scanner;

public class Terinaryoperatordemo {
	public static void main(String[] args) {
	Scanner scannerobject=new Scanner(System.in);
	System.out.println("enter a");
	int a=scannerobject.nextInt();
	System.out.println("enter b");
	int b=scannerobject.nextInt();
	int c=(a>b)?a:b;
	System.out.println("highest number is"+c);
	
	}

}
