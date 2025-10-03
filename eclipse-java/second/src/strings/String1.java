package strings;

public class String1 {                              //String is a objective data type..
	                                 //collections of characters....
	                                 //String is a class
	                                 //String is a immutable class...=we cannot modify
	public static void main(String[] args) {
		char c[]= {'k','r','i','s','h','n','a'};
		String s1=new String(c);        //OBJECT stores in heap//refferences will stores in stack and it points to heap memory...
		System.out.println(s1);
		
		String name="xyz";   //LITERAL-stores in scp
	
	
		
	} 

}
/**
  under heap we have scp memory present..
heap memory allows =duplicate;  scp doesnt allow duplicate...
1....String s1=new String(c); =object will store in heap memory but s1 will stores literal"teja" so it will stores also in
scp...
2...literal will stores in scp..when ever the literals comes to store here it will compare (by using.equals) already presnt 
data with coming data...if same data comes it will not store
3...**/