package comparisionoperatorsdemo;
import java.util.Scanner;

public class comparisionoperatorsdemo {
	public static void main(String[] arg) {
		Scanner scannerobject=new Scanner(System.in);
		System.out.println("enter a value");
		int a=scannerobject.nextInt();
		System.out.println("enter b value");
		int b=scannerobject.nextInt();
		if (a==b) {
			System.out.println("both are equal");
			
		}
		else if(a!=b) {
			System.out.println("both are not equal");
		}
		if (a>b) {
			System.out.println("a>b");
		}
		else if (a<b) {
			System.out.println("a<b");
		}
	}

}
