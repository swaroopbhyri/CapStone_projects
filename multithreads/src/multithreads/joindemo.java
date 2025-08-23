package multithreads;

public class joindemo {
	public static void main(String[]args) throws InterruptedException {
		a A=new a();
		b B=new b();
		A.c=B;
		A.start();
		B.start();
		A.join();
		System.out.println("em undi le enka");
		
		
	}

}

class a extends Thread{
	b c;
	
	@Override
	public void run() {
	 
	 try {
		c.join();
		System.out.println("hiii");
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}
	
}

class b extends Thread{
	@Override
	public void run() {
		System.out.println("bye");
	}
}
