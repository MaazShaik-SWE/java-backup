package strings;

public class String5 {
	public void m1(String s) {
		System.out.println("String method");
	
	}
	public void m1(StringBuffer sb) {
		System.out.println("StringBuffer method");
	
	}
	public void m1(StringBuilder s) {
		System.out.println("StringBuilder method");
	}
 public static void main(String[] args) {
	 String5 s1=new String5();
	                     //s1.m1(null);  //here we get ambiguity issue...confusion arises to call which method...s
	//s1.m1("java");
	 
	//StringBuffer sb=new StringBuffer("java");
	//s1.m1(sb);
	
	//StringBuilder sbu=new StringBuilder("java ");
	//s1.m1(sbu);
	
	
	 
	
}
	

}
