package logics;

public class Fibonacciseries {
	public static void main(String[] args) {
		 int num=7;
	
		int a=0;
		int b=1;
		int c=1;
		
		for(int i=0;i<=num;i++) {
			System.out.println(a);
			a=b;
			b=c;
			c=a+b;
			//System.out.println(a);
		}
	}

}
