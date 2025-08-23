package multithreads;
class MyTask implements Runnable {
      boolean running = true;

    public void run() {
    	System.out.println("Thread started");
        while (running) {
            System.out.println("Thread is running...");
                try {
					Thread.sleep(500);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} 
            
        }
        System.out.println("Thread stopped.");
    }

    public void stop() {
        running = false;
    }
}

public class StopThreadExample {
    public static void main(String[] args) throws InterruptedException {
        MyTask task = new MyTask();
        Thread thread = new Thread(task);
        thread.start();
        
        task.stop();
    }
}

