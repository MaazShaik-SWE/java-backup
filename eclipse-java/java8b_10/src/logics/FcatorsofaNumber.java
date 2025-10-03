package logics;

public class FcatorsofaNumber {
	public static void main(String[] args) {
		
		int n=10;
		int fact=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				fact=i;
				System.out.println(fact);
			}
		}
	}

}
