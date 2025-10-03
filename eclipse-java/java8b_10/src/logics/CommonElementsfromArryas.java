package logics;

public class CommonElementsfromArryas {
	public static void main(String[] args) {
		int [] arr1= {10,30,50,70,20};
		int [] arr2= {20,40,50,80,60};
		        //20,50 common elements..
		for(int i=0;i<arr1.length;i++) {
			//0-10,10==20,10==40,10==50,10==80,10==60 (compare with second array)
		
			for(int j=0;j<arr2.length;j++) {
				if(arr1[i]==arr2[j]) {
					
					//
					System.out.println(arr1[i]);
					break;//(if we know already the element exist then we break loop...
				}
			}
		}
		
	}

}
