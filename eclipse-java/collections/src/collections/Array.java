package collections;

public class Array {
	public static void main(String[] args) {
		
	

	int [] arr=new int[5];
	arr[0]=12;
	arr[1]=22;
	arr[2]=32;
	arr[3]=42;
	arr[4]=52;
	
	System.out.println("using for each....");
	System.out.println("to get length of array"+ arr.length);
	 
	for(int val:arr) {                   //for each loop.....
		System.out.println(val);
	}
	
	}
}
	

