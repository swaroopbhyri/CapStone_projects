package flmques;
import java.util.Scanner;
public class days {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int day=sc.nextInt();
		if(day>0 && day<=7) {
			if(day==1) {
				System.out.println("sunday");
			}
				if(day==2) {
					System.out.println("monday");
				}
					if(day==3) {
						System.out.println("tueday");
					}
						if(day==4) {
							System.out.println("wednesday");
			}
		}
	}
}
