package streams;

import java.util.Comparator;

public class Comparatortest {
 public static void main(String[] args) {
	Comparator<Integer> s=new Comparator<Integer>() {

		@Override
		public int compare(Integer o1, Integer o2) {
			
			return o1.compareTo(o2);
		}
		
		
		
		
	};
	System.out.println(s.compare(77, 66));
	
	Comparator<Integer> s1= 

		(Integer o1, Integer o2) ->  o1.compareTo(o2) ;
		System.out.println(s1.compare(55, 55) );
		
		
		
	
	//System.out.println(s1.compare(56, 66));
	
	
	
}
}
