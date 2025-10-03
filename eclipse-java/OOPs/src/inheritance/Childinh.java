package inheritance;

public class Childinh  extends Partentinh{
	public void car() {
		System.out.println("child car....");
	}public void villa() {
		System.out.println("child villa...");
	
	}public void bike() {
		System.out.println("child bike...");
	}
	
	public void land() {
		   //System.out.println("child land");
		   super.land();
	   }
	  
	public static void main(String[] args) {
		Childinh c=new Childinh();
		c.car();
		c.bike();
		c.villa();
		
		//parentinh...
		c.land();
		c.bike();
		c.house();
	}


}
