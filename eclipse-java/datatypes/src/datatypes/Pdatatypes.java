package datatypes;

public class Pdatatypes {        //1...pdatatypes:::8 types..
	                             
	byte b=10;          //INSTANCE VARIABLES
	short s=20;
	int i=30;
	long l=12344578l;
	float f=45.67f;
	double d=45.677777;
	boolean bool=true;
	char c='A';
	
	byte b1;
	short s1;
	int i1;
	long l1;
	float f1;
	double d1;
	boolean booll;
	char c1;
	
	      
	public static void main(String[] args) {
		Pdatatypes p=new Pdatatypes();        //OBJECT
		System.out.println(p.b);           //REFFERENCE.var
	      System.out.println(p.s);
	      System.out.println(p.i);
	      System.out.println(p.l);
	      System.out.println(p.f);
	      System.out.println(p.d);
		System.out.println(p.bool);
		System.out.println(p.c);
		
		System.out.println(p.b1);    //0         //DEFAULT VALUES of primitive data types...
		System.out.println(p.s1);    //0
		System.out.println(p.i1);    //0
		System.out.println(p.l1);     //0
		System.out.println(p.f1);     //0.0
		System.out.println(p.d1);     //0.0
	    System.out.println(p.booll);   //false
		System.out.println(p.c1);      //space
		
	}
}
	
	
	


