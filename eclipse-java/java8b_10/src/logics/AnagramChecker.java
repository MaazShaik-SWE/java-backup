package logics;

import java.util.Arrays;

import java.util.Scanner;

/*public class Anagram {
	
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	
	
	System.out.println("please enter first string...");
	      String firststring=sc.next();
	  //String str1="begin";
	 // String str2="beiNg";
	      System.out.println("please enter second string...");
	      String secondstring=sc.next();
	      
	      
	  
	  String name1=firststring.toLowerCase();  //begin
	  String name2=secondstring.toLowerCase();  //being
	  
	  if(name1.length()==name2.length()) {
		                                  // 0 1 2 3 4
		 char[]ch1= name1.toCharArray(); //b e g i n
		 char[]ch2= name2.toCharArray(); //b e g i n
		 
		 Arrays.sort(ch1); //begin
		 Arrays.sort(ch2); //begin
		 
		boolean result= Arrays.equals(ch1, ch2);
		
		if(result=true) {
			
			
			System.out.println("it is anagram");
		}else {
			System.out.println("not anagram");
		}
	  }else {
		  System.out.println("not anagram");
	  } 
	}
}
*/

import java.util.Arrays;
import java.util.Scanner;

public class AnagramChecker {
    public static boolean areAnagrams(String str1, String str2) {
        // Remove whitespace and convert to lowercase
        str1 = str1.replaceAll("\\s", "").toLowerCase();
        str2 = str2.replaceAll("\\s", "").toLowerCase();

        // Check if lengths are the same
        if (str1.length() != str2.length()) {
            return false;
        }

        // Convert strings to character arrays
        char[] charArray1 = str1.toCharArray();
        char[] charArray2 = str2.toCharArray();

        // Sort the character arrays
        Arrays.sort(charArray1);
        Arrays.sort(charArray2);

        // Compare sorted arrays
        return Arrays.equals(charArray1, charArray2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first string:");
        String str1 = scanner.nextLine();

        System.out.println("Enter the second string:");
        String str2 = scanner.nextLine();

        if (areAnagrams(str1, str2)) {
            System.out.println("The strings are anagrams.");
        } else {
            System.out.println("The strings are not anagrams.");
        }

        scanner.close();
    }
}


