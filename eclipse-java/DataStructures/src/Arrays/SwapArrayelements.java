package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class SwapArrayelements {
   public static void main(String[] args) {
	   
		     int[] arr = {1, 2, 3, 4};
		        int i = 0, j = 2; // Indices to swap
		        
		        // Swap elements
		        int temp = arr[i];
		        arr[i] = arr[j];
		        arr[j] = temp;

		        // Print the array
		        for (int num : arr) {
		            System.out.print(num + " ");
		        } 
		     
		        
     /*   int[] arr = {1, 2, 3, 4, 5,6};
        int n = arr.length;

        // Swap elements
        for (int i = 0; i < n / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[n - i - 1];
            arr[n - i - 1] = temp;
                }

        // Print the array
       for (int num : arr) {
            System.out.print(num + " ");
        
   } */
        
    }
}

		        
		        
		        
		    
		

	   
	   
	   
	   
	   
	   
	   
	   
	   
	 /*  int[] a=new int[5]; //if size not mentioned array will not created..for arrays size is mandatory while creating itslef
	   System.out.println("please enter array elements");
	   //input using for loops
	   for(int i=0;i <a.length;i++) {
		  a[i] =sc.nextInt();
	   }
	   System.out.println(Arrays.toString(a)); 
	   
	   
	   
	   /*String[] a=new String[2];
	   System.out.println("plz enter names");
	   
	   for(int i=0;i<a.length;i++) {
		    a[i] = sc.next();
	   }
	   System.out.println(Arrays.toString(a)); */
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	 /*    int[] arr= {1,2,3,4,5};
	    int index1=1;
	    int index2=4;
	    System.out.println("before swap"+Arrays.toString(arr));
	    
	 
	    int temp=arr[index1]; //temp=2
	    arr[index1]=arr[index2];// 2=4
	    arr[index2]= temp;
	    
	    System.out.println("after swap"+Arrays.toString(arr)); 
	    
	    
	   
	   
	/*int[] arr={1,2,3,4};  //add //update //read or get or print every element // insert /delete
	System.out.println("original array" +Arrays.toString(arr));
	arr[1]=3;
	arr[2]=4;
	System.out.println("swapped array" +Arrays.toString(arr)); */
	   
	   
	
	
	
	
	
	


