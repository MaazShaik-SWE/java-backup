package practice;

import java.util.Arrays;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Dupliactesfromarray {
	public static void main(String[] args) {
		 int[] arr = {1, 2, 3, 4, 2, 3, 5,2};
	        HashSet<Integer> seen = new HashSet<>();
	        HashSet<Integer> duplicates = new HashSet<>();

	        for (int num : arr) {
	            if (!seen.add(num)) { // If adding fails, it's a duplicate
	                duplicates.add(num);
	            }
	        }

	        System.out.println("Duplicate elements: " + duplicates);
	    }
}
	
	
	
	
	
	
	
	
	
	

	
		
		
		

	
		

	
        
		
		
	/*	int [] a = {1,2,2,3,3,4,4,5,5,6,6,6,2};
		
		//int [] temp=new int[a.length];
		
		int j=0;
		for(int i=0;i<a.length-1;i++) {
			
			if(a[i]!=a[i+1]) {
				//temp[j]=a[i];
				a[j]=a[i];
				j++;      
			}
		}
		
			//temp[j]= a[a.length-1];
		a[j]= a[a.length-1];
		
		//for(int i=0;i<temp.length;i++) {
		
		for(int i=0;i<j+1;i++) {
		
			//System.out.println(temp[i]);
			System.out.println(a[i]);
		
			
		}
	}
}
		
		
		
		
		
		
		/* List<String> items = Arrays.asList("apple", "banana", "apple", "orange", "banana", "grape");

	        // Finding duplicates
	        Set<String> seen = new HashSet<>();
	        
	        List<String>  duplicates = items.stream()
	                .filter(item -> !seen.add(item)) // Add to the set; if already present, it's a duplicate
	                .collect(Collectors.toList());

	        // Print the duplicates
	        System.out.println("Duplicate Items: " + duplicates); */
	    
		
		
		
		
		
		
		
	/* List<String>  items =Arrays.asList("apple","apple","banana","cherry","cherry","jackfruit","pineapple");
	 
	 Set<String> s1 = new HashSet<>();
	 Set<String>  s =  s1.stream().collect(Collectors.toSet());
	 
	  System.out.println(s); */
	 
	 
	//List<String>        s2     = items.stream()
			// .filter(i -> .)
			// .collect(Collectors.toList());
	 
	// System.out.println("duplicates:" +s2);
	// System.out.println("Original List: " + s);
	// System.out.println("new List: " + s1); 


