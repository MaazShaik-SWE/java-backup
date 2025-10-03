package practice;

public class swapping {
	public static void main(String[] args) {
		int i=10;
		int j=20;
		System.out.println("before swapping "   +"i=" +i +"  "+"j=" +j);
		
		i=i+j; //30
		j=i-j;// 10
		i=i-j; //20
		System.out.println("after swapping "  +"i=" +i +"  "+"j=" +j);
		
	}

}
