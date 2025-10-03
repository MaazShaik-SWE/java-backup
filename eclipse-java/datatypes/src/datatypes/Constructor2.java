package datatypes;

public class Constructor2 {          
	public  Constructor2() {
		System.out.println("ZERO ARGUMENTAL constructor...");
	}
	public  Constructor2(int id ) {
		System.out.println("single ARGUMENTAL constructor..."+ id);
	}
	public  Constructor2(int id ,String name) {
		System.out.println("double ARGUMENTAL constructor..."+id+" "+name);
		
	}
	public static void main(String[] args) {
		Constructor2 c=new Constructor2();      //it will take zero argumental const...without calling bcoz java provide zero arg const
		                                                                                       //const by default
		Constructor2 c1=new Constructor2(10);
		Constructor2 c2=new Constructor2(10,"abc");        //but when we provide argumental const and call then default const will
	                                                                      //***override  if we want default const also to print
	}                                                               //then we have to provide it manually....

}
