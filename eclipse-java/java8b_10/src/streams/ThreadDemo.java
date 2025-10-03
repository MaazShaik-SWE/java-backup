package streams;

public class ThreadDemo implements Runnable {

	@Override
	public void run() {
		System.out.println("thread method");
		
	}

	
	public static void main(String[] args) {
		Thread t=new Thread(() -> System.out.println("thread using lambda "));
		t.start();
		//ThreadDemo t1=new ThreadDemo();
		//t1.run();
		Thread t1=new Thread(new ThreadDemo());
		t1.start();
		
	}
}

	


