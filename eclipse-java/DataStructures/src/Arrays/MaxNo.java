package Arrays;

public class MaxNo {
	public static void main(String[] args) {
		int[] a= {1,2,3,4,5,8};
		/*int max=0;
		for(int i=0;i<a.length;i++) {
			if(max<a[i]) {
				max=a[i];
			}
		}System.out.println(max);

	} */
		int min=0;
		for(int i=0;i<a.length;i++) {
			for(int j=1;j<a.length;j++) {
				if(a[i]<a[j]) {
					min=a[i];
				}
			}
		}System.out.println(min);
			
		}

}
