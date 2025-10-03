package inheritance;

public class Credinheritance  extends Billdiskinheritance{
	public void bills() {
		System.out.println("cred bills");
	}public void shooping() {
		System.out.println("cred shooping");
	}public void cibilscore() {
		System.out.println("cred score");
	
	}public void payments() {
		System.out.println("cred payments");
		
	}
	public static void main(String[] args) {
		Credinheritance c=new Credinheritance();
		 c.bills();
		 c.shooping();
		 c.cibilscore();
		 c.payments();
		 
		//billdisk...... is parent of cred .so child can access parent data
		 c.payment();
		 
		//hdfc... is child of cred..so parent cred can not access child 
		 
		// c.loans();  
		 c.shooping();    //same methods in child and parent but ..getting parent data only
		 c.bills();
		
	}

}
