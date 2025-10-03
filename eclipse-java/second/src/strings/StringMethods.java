package strings;

public class StringMethods {
	public static void main(String[] args) {
		
	                               
	String s="java";  
	System.out.println(s.charAt(2));     //string is a char []array.
	System.out.println(s.concat(" by Oracle"));
	System.out.println(s.contains("ka"));
	System.out.println(s.endsWith("va"));
	System.out.println(s.equals("Java"));
	System.out.println(s.equalsIgnoreCase("JAVA"));
	System.out.println(s.hashCode());
	System.out.println(s.isEmpty());
	System.out.println(s.length());
	System.out.println(s.replace("a","b"));
	System.out.println(s.startsWith("j"));
	char[] carr=s.toCharArray();  //converting string to char array...
	System.out.println(s.toLowerCase());
	System.out.println(s.toUpperCase());
	
	String s2="rishi  santosh  jayanth  balaji  krishna";
	  //System.out.println(s2);
	String[] strArr=s2.split("  , ");
	for(String val:strArr) {
		System.out.println(val);
	}
	
	String s1="pathan :: ";
	//s1.concat("sumiya khanam");  //we cant concat it directly ..for concat we have to store it in another var
	String s11="sumiya khanam";
	String s22=s1.concat(s11);
	System.out.println(s22);
	//System.out.println(s1+s11);

	}
	
	
	
	
	}
