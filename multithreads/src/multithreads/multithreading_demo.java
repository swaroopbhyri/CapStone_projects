package multithreads;
class byextends extends Thread{
	public void run() {
		for(int i=1;i<=10;i++) {
			System.out.println(i);
			
		}
	}

}
class Hiextends extends Thread{
	public void run() {
		for(int i=1;i<=10;i++) {
			System.out.println(i);
			
		}
	}

}


public class multithreading_demo {
	public static void main(String[] args) {
		
	//by extending Thread
	byextends mt1=new byextends();
	mt1.start();
	Hiextends mt2=new Hiextends();
	mt2.start();
	//by implementing Runnable interface
	ideeasyra mt4=new ideeasyra();
	Thread mt3=new Thread(mt4);
	mt3.start();
	
	for (int i=1;i<=10;i++) {
		System.out.println("Hi");
	}
//	
	}

}
