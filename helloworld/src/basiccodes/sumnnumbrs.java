package basiccodes;
import java.util.Scanner;

public class sumnnumbrs {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int a=sc.nextInt();
		int sum=0;
		for (int i=1;i<=a;i++) {
			sum+=i;
		}
			System.out.println(sum);
	}

}
