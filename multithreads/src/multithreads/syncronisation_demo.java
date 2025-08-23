package multithreads;

import java.util.Iterator;

public class syncronisation_demo {
	public static void main(String[] args) {
		Goodmorning gm = new Goodmorning();
		goodevening ge = new goodevening();
		Displayinfo di = new Displayinfo();
		gm.display = di;
		ge.display = di;
		gm.start();
		ge.start();
	}

}

class Goodmorning extends Thread {
	Displayinfo display;

	public void run() {
		display.displaymessage("goodmorning", 5);
	}
}

class goodevening extends Thread {
	Displayinfo display;

	public void run() {
		display.displaymessage("goodevening", 5);
	}
}

class Displayinfo {
	void displaymessage(String message, int count) {
		synchronized (this) {
			for (int i = 1; i <= count; i++) {
				System.out.println(message + i);
			}
		}
	}
}
