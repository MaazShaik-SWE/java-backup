package Arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class OddandEvenArray {
	public static void main(String[] args) {
		
		
		
		
		
		        int[] arr = {1, 2, 3, 4, 5, 6};
		        ArrayList<Integer> odd = new ArrayList<>();
		        ArrayList<Integer> even = new ArrayList<>();

		        for (int num : arr) {
		            if (num % 2 == 0) {
		                even.add(num);
		            } else {
		                odd.add(num);
		            }
		        }

		        System.out.println("Even numbers: " + even);
		        System.out.println("Odd numbers: " + odd);
		    }
		}

	
	/*	int[] a= {1,2,3,4,5,6,7,8,9,10};
		//int evencount=0;
		//int oddcount=0;
		
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==0) {
				//evencount++;
				//System.out.println("even numbers are" +a[i]);
				
			}
			else{
				//oddcount++;
				//System.out.println("odd numbers are"+a[i]);
				
			}System.out.println("odd numbers are"+a[i]);
			}
		
		
       
       
        
		}
	}





/*import java.util.Scanner;

public class OddEvenArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Input array size
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();
        
        int[] numbers = new int[size];
        
        // Input array elements
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }
        
        // Count even and odd numbers
        int evenCount = 0, oddCount = 0;
        for (int number : numbers) {
            if (number % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        
        // Create arrays for even and odd numbers
        int[] evenNumbers = new int[evenCount];
        int[] oddNumbers = new int[oddCount];
        
        // Populate even and odd arrays
        int evenIndex = 0, oddIndex = 0;
        for (int number : numbers) {
            if (number % 2 == 0) {
                evenNumbers[evenIndex++] = number;
            } else {
                oddNumbers[oddIndex++] = number;
            }
        }
        
        // Print results
        System.out.println("Even Numbers:");
        for (int even : evenNumbers) {
            System.out.print(even + " ");
        }
        
        System.out.println("\nOdd Numbers:");
        for (int odd : oddNumbers) {
            System.out.print(odd + " ");
        }
        
        scanner.close();
    }
} */

