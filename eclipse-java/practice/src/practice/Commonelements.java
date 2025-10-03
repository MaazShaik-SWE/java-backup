package practice;

public class Commonelements {
	public static void main(String[] args) {
		int[] a= {50,40,10,30,20};
		int [] b= {10,20,80,90,30};
		int c=0;
		for(int i=0;i<a.length;i++) {
			
			for(int j=0;j<b.length;j++) {
				
				if(a[i]==b[j]) {
					c++;
					System.out.println(a[i]);
					
				}
				
				
				
			}
		}
		System.out.println("total num of common "+c);
	}

}
