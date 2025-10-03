package Arrays;

import java.util.Scanner;

public class SearchForNUMBERinArr {
	
	
	public static void main(String[] args) {
		
	
	System.out.println("plz enter array size and array elements");
	Scanner sc=new Scanner(System.in);
	
       int size = sc.nextInt();
       int arr[]=new int[size];
       
       for(int i=0;i<size;i++) {
    	    arr[i]=sc.nextInt();
       }
       
       System.out.println("enter x to search");
       int x=sc.nextInt();
       
       for(int i=0;i<size;i++) {
    	   
    
        if(arr[i]==x) {
        	System.out.println("index of x"+i);
        }
    	   
    	   
       }
       }
	
	}

