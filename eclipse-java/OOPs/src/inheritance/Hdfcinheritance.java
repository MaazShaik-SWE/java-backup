package inheritance;

public class Hdfcinheritance  extends Credinheritance{
	public void loans() {
		System.out.println("hdfc loans");
	} public void shooping() {
		System.out.println("hdfc shopping");
		super.shooping();
		
	}public void bills() {
		System.out.println("hdfc bills");
	}public static void main(String[] args) {
		Hdfcinheritance h=new Hdfcinheritance();
		h.loans();
		h.shooping();
		h.bills();
		
	//cred..parent 
		h.loans();            //is same methods in  both child and parent..we get  child data only...
		h.cibilscore();
		h.shooping();
		h.payments();
		
		
   //billdisk...
		h.payment(); //doudt 1...
		
	}

}
