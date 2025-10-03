package practice;

public class SumofCubesInRange {
public static int SumofCUbes(int n ,int m) {
	  int totalsum=0;
	  for(int i=n;i<=m;i++) {
		  totalsum += i*i*i;
		  
	  }return totalsum;
	
		
	}
		
public static void main(String[] args) {
	int n=2,m=4;
	System.out.println(SumofCubesInRange.SumofCUbes(n,m));
	
	
	
	
	
	
 /*	int n=2;
	int m=4;
	int count=0;
	for(int i=2;i<=m;i++) {
		count=count+i*i*i;
	}
	System.out.println(count);  */
	
	
	
	}
}

