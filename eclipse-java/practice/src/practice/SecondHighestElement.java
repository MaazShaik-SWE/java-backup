package practice;

import java.util.Arrays;
import java.util.stream.IntStream;




	public class SecondHighestElement {
	    public static void main(String[] args) {
	        int[] array = {3, 9, 2, 4, 7,6, 5, 8,10};

	  /*      // Using streams to find the second highest element
	        int secondHighest = Arrays.stream(array)
	        
	                                  .distinct()            // Remove duplicates
	                                  .sorted()              // Sort in ascending order
	                                  //2 3 4 5 7 8 9
	                                  // 
	                                  .skip(array.length - 2) // Skip to the second last element
	                                  .findFirst()           // Get the element
	                                  .orElseThrow(() -> new IllegalArgumentException("Array must contain at least two distinct elements"));

	        System.out.println("The second highest element is: " + secondHighest);  */
	        
	        
	        int length=array.length;
	        int temp=0;
	       for(int i=0; i<array.length;i++) {      //3 ,9,2,4,7,5,8,10
	    	   for(int j = i+1;j<length;j++) {      //9,......   
	    		   if(array[i]>array[j]) {      //3>9
	    			   temp=array[i];
	    			   array[i]=array[j];
	    			   array[j]=temp;
	    			   
	    		   }
	    	   }
	    	   
	    	   
	       }
	       //for(int i=0;i<array.length;i++) {
	    	 //  System.out.println(array[i]);
	      // }
	       
	       
	       System.out.println(array[1]);
	       System.out.println(array[array.length-2]);
	       
	}
	}
	


