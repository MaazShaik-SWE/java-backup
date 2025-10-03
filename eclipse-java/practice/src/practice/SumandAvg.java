package practice;

public class SumandAvg {
	public static void main(String[] args) {
	/*	int n=10;
		int n1=20;
		int avg=n+n1/2;
		System.out.println(avg);m  */
	
		int n=2435;
		int sum=0;
		while(n>0) {
			int d=n%10;
			sum=d+sum;
			n=n/10;
		System.out.println(d);
		}
	//	System.out.println(sum);
	
	
	
	}

}
