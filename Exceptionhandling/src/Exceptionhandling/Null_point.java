package Exceptionhandling;


public class Null_point {
public static void main(String[] args) {
	try {
		int a=5;
		String s=null;
		Object o="Hii";
		int n = (int) o;
		System.out.println(a/0);
		System.out.println(s);
		System.out.println(n);
	}
	catch(ArithmeticException e) {
		System.out.println(e);
	}
	catch(NullPointerException e) {
		System.out.println(e);
	}
	catch(ClassCastException e) {
		System.out.println(e);
	}
}
}
