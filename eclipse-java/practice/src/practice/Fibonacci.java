package practice;

public class Fibonacci {
	public static void main(String[] args) {
		int iter=7;
		int a=1;
		int b=1;
		int c=2;
		for(int i=0;i<=iter;i++) {
			a=b;
			b=c;
			c=a+b;
		System.out.println(c);
		}
		
	}
	

}
