package streams;

import java.util.function.Predicate;

public class Predicateinterface {
	public static void main(String[] args) {
		
	
	Predicate<String> p=new Predicate<String>() {

		@Override
		public boolean test(String t) { //input..returns always boolean value
			
			return t.equals("java22");
		}

	};	
	Boolean  b =p.test("java")	;
	 System.out.println(b);
	
	 Predicate<String> p1= t ->  t.equals("java22");
			

		
		Boolean  b1 =p.test("java")	;
		 System.out.println(b1);
	}
}
		
		
	
		
	
	


