package practice;

public class PrintPrimes1to100 {
	
	public static void main(String[] args) {
		//int count=0;
		//int primeCount=0;
		for(int no=2;no<=100;no++) {
			                            // boolean isPrime = true;
			int count=0;
			for(int i =2;i<=no-1;i++) {
				if(no%i==0) {
					                // isPrime = false;
					               //  break;
					count++;
				}
			}
			
			
		if(count==0) {
			System.out.println(no);
		} else {
            System.out.println(no + " is a Non-Prime number");	
		/*if (isPrime==true) {
           System.out.println(no + " is a prime number.");
            primeCount++; // Increment the prime count
        } */
	

		}
	//	System.out.println( "total count "+primeCount);
		
		
		
		}
}

}		
		
		
	
		
		


