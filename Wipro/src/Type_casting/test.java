package Type_casting;


public class test {
public static void main(String[] args) {
	System.out.println(1);
	System.out.println(2);
	int a=5;
	try {
		System.out.println(3/0);
	}
	catch(ArithmeticException e){
		System.out.println(e);
	}
	finally {
		System.out.println("IMPORTANTT");
	}
}
}
