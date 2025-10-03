package logics;

public class FindMaxandMINno {
	public static void main(String[] args) {
		int inputArr[]= {12,33,45,66,77,3,4,10};
		int max=inputArr[0]; //0th index ele=12
		int min=inputArr[0]; //0th index ele=12
		
		for(int i=1;i<inputArr.length;i++) {
			
			if(max<inputArr[i]) {
				max=inputArr[i];
			}else if (min>inputArr[i])
			
			{
				min=inputArr[i];
			}
			
			
		}
		System.out.println("max  " + max );
		System.out.println("min  " + min );
		
		
	}

}
