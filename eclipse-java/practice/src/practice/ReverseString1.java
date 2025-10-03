package practice;

public class ReverseString1 {
	public static void main(String[] args) {
		String rev="";
		
		
		String s="ABCDEF";
		
		for(int i=s.length()-1;i>=0;i--) {
			 //6-1=5;                 //5-1=4
			rev =rev+s.charAt(i);
			      
		}
		System.out.println(rev); //FE....
			
			if(s.equals(rev)) {
				System.out.println("palindrome");
			}else {
				System.out.println("not palindrome");
			}
			
		
	}
	
    
}
