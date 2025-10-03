package practice;

import java.util.Arrays;
import java.util.OptionalInt;

public class SecondSmallestElmArray {
	public static void main(String[] args) {
	
		
	 int[] arr= {1,1,2,3,3,4,4,5};
	 
	/*int	r=Arrays.stream(arr).distinct().sorted().skip(1).findFirst().orElseThrow(() -> new IllegalArgumentException("no such element found.."));
		                              //1 2 3 4 5
		
	System.out.println(r); */
	 
	 int temp=0;
	 int len =arr.length;
	 for(int i=0; i<arr.length; i++) { 
		 
		 for(int j=i+1;j<len;j++) {
			 
			 if(arr[i]>arr[j]) {
				 temp=arr[j];
				 arr[i]=arr[j];
				 arr[j]=temp;
			 }
		 }}System.out.println(arr[2]);
		 
		}

	}

		 
		 
		 
		 
		             
		                 
		  
		           //System.out.println(i);  //0,1,2,3,4,5,6,7,8.
		          //System.out.println(arr[i]); // 
		           
		           
		 
	 
