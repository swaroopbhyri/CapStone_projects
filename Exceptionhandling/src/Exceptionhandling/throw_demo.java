package Exceptionhandling;

public class throw_demo {
public static void main(String[] args) {
	String name="hii";
	if(name==null) {
		throw new NullPointerException("Name is not null");
	}
	System.out.println(name.length());
}
}
