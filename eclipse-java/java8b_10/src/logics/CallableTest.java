package logics;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;



public class CallableTest implements Callable<String> {

	@Override
	public String call() throws Exception {
		
		return "Call Method..";
	}
	
	public static void main(String[] args) throws InterruptedException, ExecutionException {
	ExecutorService ec = Executors.newSingleThreadExecutor(); //thread creation-executorservice will run the threads in asynchronus mode
	        // CallableTest c=new CallableTest();
	        Future<String>  fut = ec.submit(new CallableTest()); //starting a thread
	       System.out.println(fut.get()); //calling thread
	        
			
	
	}
	

}
