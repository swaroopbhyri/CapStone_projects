package flmques;
import java.util.Scanner;
public class voting {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		if(a>18) {
			System.out.println("eligible for voting");
		}
		else {
			System.out.println("not eligible");
		}
	}

}
