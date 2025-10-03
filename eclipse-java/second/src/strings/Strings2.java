package strings;

public class Strings2 {
	public static void main(String[] args) {
		String s1=new String("teja"); //heap+scp
		String s2="java"; //scp
		
		String s3="teja"; //scp
		
		String s4=new String("teja"); //heap+no scp bcoz teja already presents..
		String s5="java"; //no heap+no scp bcoz already presents..
		String s6=new String("java"); //heap+no scp
		String s7="balaji"; //scp
		String s8=new String("java");//heap+no scp
		
		System.out.println("using == operator"); //==used to compare objcets not content present in it...
		System.out.println(s1==s2); //false      //s1 points to heap ;s2 to scp
		System.out.println(s1==s3); //false       //s1 -heap; s3-scp
		System.out.println(s2==s3); //false       //s2-scp; s3-scp but literals or objects diff
		System.out.println(s1==s4); //true              //s1-heap;s4-heap
		System.out.println(s2==s5);  //false            //s2-scp; s5-scp =same objects
		
		
		System.out.println(s5==s6);  //false                  //s5-scp; s6-heap
		System.out.println(s5==s7); //false..
		
		System.out.println(s4==s6);  //false
		
		System.out.println(s6==s8); //false  //bcoz ih heap duplicate objects or literals will create so even though content
		                               //and objects will reffers to diff locations...
	
	System.out.println("using .equals() method....."); //it only compares content nothing about address or refference..
	System.out.println(s1.equals(s2));
	System.out.println(s1.equals(s3));
	System.out.println(s2.equals(s3));
	System.out.println(s1.equals(s4));
	System.out.println(s2.equals(s5));
	
	
	
	}

}
