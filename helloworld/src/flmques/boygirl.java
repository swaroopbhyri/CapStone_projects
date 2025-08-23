package flmques;
import java.util.Scanner;
public class boygirl {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int msg=sc.nextInt();
		int g=sc.next().charAt(0);
		
		if(msg<18 && g=='m') {
			System.out.println("boy");
		}
		if(msg>18 && g=='m') {
			System.out.println("man");
		}
		if(msg<18 && g=='f') {
			System.out.println("girl");
		}
		if(msg>18 && g=='f') {
			System.out.println("woman");
		}
	}
}
