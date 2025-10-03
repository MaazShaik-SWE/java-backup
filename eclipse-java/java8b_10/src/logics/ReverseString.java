package logics;

public class ReverseString {
	public static void main(String[] args) {
		String name="sumiya is a good girl";
		String reverse="";
		         //array index from 0-5
		         //here we get length as 6 but we dont have any 6letter so (-1)...
		for(int i=name.length()-1 ; i>=0; i--) {  // a y i m u s 
			
			reverse=reverse+name.charAt(i);
			     //concatinating 
			     //""+a
			    // a+ s                      space will not consider
			    //as+y ....
			
	  //	System.out.print(reverse);	
	}
		System.out.println(reverse);

		StringBuffer sb=new  StringBuffer(name);
		System.out.println(sb.reverse());
		
		StringBuilder sbu=new  StringBuilder(name);
		System.out.println(sbu.reverse());
}
}