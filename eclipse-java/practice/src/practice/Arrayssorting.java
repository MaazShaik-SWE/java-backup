package practice;

public class Arrayssorting {
 public static void main(String[] args) {
	
	 int arr[]= {34,4,23,2,31};
	 
	 int temp=0;
	 
	 for(int i=0;i<arr.length;i++) {
		 
		 for(int j=i+1;j<arr.length;j++) {
			 
			 if(arr[j]>arr[i]) {
				 temp=arr[i];
				 arr[i]=arr[j];
				 arr[j]=temp;
				 
				 
			 }
			 
			 
			 
			 
		 } System.out.println(arr[i]);
		 
	 }
	
	// System.out.println(arr[0]);
	 // System.out.println(arr[arr.length-1]);
	 
}
}
