package Arrays;

public class SumAndAVgOFARR {
	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5,6,7};
		int totalsum=0;
		
		for(int i=0;i<arr.length;i++) {
			totalsum=totalsum+arr[i];
		}System.out.println(totalsum);
		double avg=totalsum/arr.length;
		System.out.println(avg);
	}
	

}
