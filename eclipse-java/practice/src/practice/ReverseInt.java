package practice;

import java.util.Arrays;

public class ReverseInt {
	public static void main(String[] args) {
		int n1=1234;
		int n2=344211;
		
		String s1=Integer.toString(n1);
		String s2=Integer.toString(n2);
	//	we convert each integer (num1 and num2) into a String (str1 and str2). This conversion is important because:

			//Character Manipulation: In Java, integers cannot be directly split into individual digits for
		//easy manipulation. By converting an integer to a String, we make each digit a char in the string,
		//allowing us to work with each digit as a separate character.
		
		if(s1.length()==s2.length()) {
		char[] ch1	= s1.toCharArray();
		char[] ch2	= s2.toCharArray();
		
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		
		boolean r=Arrays.equals(ch1, ch2);
		   if(r=true) {
			   System.out.println("anagram..." );
		   }
		
		
		}else {
			System.out.println("not anagarm...");
		}
		
	}

}
