package collections;

public class TypeCasting {
	public static void main(String[] args) {
		
	
	//implicit
	int i=10;
	int j=20;
	double k=i+j;
	System.out.println(k);
	
	long l=i+j;
	System.out.println(l);
	//String s=i+j;
	
	
	
	//expicit 
	double a=20;
	double b=20;
	int c=(int)(a+b);
	System.out.println(c);
	
	Object o="java";
	String s=(String) o;
	System.out.println(s);
	}
	
}
