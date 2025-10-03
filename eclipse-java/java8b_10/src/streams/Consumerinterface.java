package streams;

import java.util.function.Consumer;

//it takes input but wont return any value..
//it have accept(T)..
public class Consumerinterface{
	
	public static void main(String[] args) {
/*		Consumer<String> c=new Consumer<String>() {
   //consumer is predefined interface. ..so we are creating object for it...input -no return value
			@Override
			public void accept(String t) {
				System.out.println("this is consumer " +t);
				
				
				
			}
			
		};
		c.accept("testing..."); */
		
		Consumer<String> c1=  t -> System.out.println("this is consumer " +t);
		c1.accept("using lamda...");
	}
}
				
				
				
			
			
		
		
	


