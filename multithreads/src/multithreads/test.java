package multithreads;
class test1 extends Thread{
	public void run() {
		for(int i=1;i<=5;i++) {
			System.out.println("Welcome");
			try {
				Thread.sleep(5);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
public class test extends Thread {
	public void run() {
		for (int i=1;i<=5;i++) {
			System.out.println("Hello");
		}
		try {
			Thread.sleep(5);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
 public static void main(String[] args) throws InterruptedException {
	test1 t1=new test1();
	test t2=new test();
	t1.start();
	t2.join();
	
	t2.start();
	
	t1.join();
}
}
