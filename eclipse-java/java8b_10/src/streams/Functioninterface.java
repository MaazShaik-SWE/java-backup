package streams;

import java.util.function.Function;


public class Functioninterface {
	public static void main(String[] args) {
		
	
	
	/*Function<String,Integer> fi=new Function<String,Integer>(){

		@Override
		public Integer apply(String t) {
			
			return t.length();
		}
		
	};
   Integer i	=fi.apply("java stop...");
   System.out.println(i); */ 
    
    Function<String,Integer> f2= (t )-> t.length();
    
    Integer i1	=f2.apply("teja it..");
    System.out.println(i1);
		
		
	
    
    
    

}
}
