package logics;

public class SwappingNos {
	
	public static void main(String[] args) {
		int i=10;
		int j=20;
		
		System.out.println("i value"+i+" j value "+j);
		
		
		 j=j-i;  //if we gave int it will consider it as new variable...
		 i=i+j;
	
	
		 System.out.println("i value"+i+" j value "+j);
	}
}

