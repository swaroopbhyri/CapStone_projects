package Exceptionhandling;

public class throws_ex {
void add(int a,int b) {
	int sum=a+b;
	System.out.println("sum is "+sum);
}
void div(int a, int b) throws ArithmeticException{
	 int div=a/b;
	 System.out.println(div);
}
public static void main(String[] args) {
	throws_ex d= new throws_ex();
	d.add(10, 20);
	d.div(100,0);
}
}
