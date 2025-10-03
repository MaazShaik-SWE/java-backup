package streams;

import java.util.function.Supplier;

//
//

public class Supplierinterface {
	public static void main(String[] args) {
		
	
	Supplier<Integer> s1=new Supplier<Integer>() {

		@Override
		public Integer get() {
			
			return 2*2;
		}
		
	};
	Integer result=s1.get();
	System.out.println(result);
	
	
	Supplier<Integer> s2= () -> 5*5;
	Integer result2 =s2.get();
	System.out.println(result2);
		
	}
	
	 

}
	
	
	
	


