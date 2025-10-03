package practice;

import java.util.Scanner;

public class ReverseString {
	 public static void main(String[] args) {    
		 String rev="";                          //for string reverse
		 Scanner sc=new Scanner(System.in);
		   
		    
		    System.out.println("please enter a string...");
		    String     str    =sc.next();
		   
		   for( int i=str.length()-1; i>=0;i--) {
			   
			   rev=rev+str.charAt(i);
		   }
			   System.out.println(rev);  
			   
			   if (str.equals(rev)) {
				   System.out.println("palindrom");
			   }else {
				   System.out.println("not paindrom");
			   } 
		 
		 
		 
		   
	/*	 int num ,rev=0,c,rem; //to store the input number
		    System.out.println("please enter a number...");
		    Scanner sc=new Scanner(System.in); //to take input from user
		    num =sc.nextInt(); //nextin to pass input to it..and store result in no var
		    
		    c=num; //c is for storing inital value
		   
		    while(num>0) {              //to iterate each element of input number ..if n>0 it enter into loop
		    	
		    	 rem=num%10;
		    	rev  = (rev*10)+rem;         //s is for storing result
		    	num=num/10;
		    }
		    
		    System.out.println(rev);  //givS A  reverse of string ...
		    
		    if(c==rev) {
		    	System.out.println("paindrom");
		    }else {
		    	System.out.println("not palindrom");
		    } */
		    
		    
		   
		   
		   
		   
		    
			   
			  
			   
		   
		    
	 }
	}


