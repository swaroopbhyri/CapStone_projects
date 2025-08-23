package Type_casting;
class Test{
	void show() {
		System.out.println("Hello");
	}
}
class Test1 extends Test{
	void display() {
		System.out.println("Welcome");
	}
	void show() {
		System.out.println("How are you?");
	}
}
public class TestDemo {
public static void main(String[] args) {
	Test t1=new Test();
	t1.show();
	Test t=new Test1();
	t.show();
	Test1 tt=(Test1)t;
	tt.display();
	tt.show();
} 
}
