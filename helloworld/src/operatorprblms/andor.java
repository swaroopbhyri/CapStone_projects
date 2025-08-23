package operatorprblms;
import java.util.Scanner;

public class andor {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		if( a>0 && b>0) {
			System.out.println("both are positive");
		}
		if(a>0 || b>0) {
			System.out.println("atleat one is +ve");
		}
	}

}
