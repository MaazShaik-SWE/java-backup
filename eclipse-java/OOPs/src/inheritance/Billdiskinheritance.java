package inheritance;

public class Billdiskinheritance {
	public void payment() {
		System.out.println("billdisk payment..");
	}
	public static void main(String[] args) {
		
	
	Billdiskinheritance bill=new Billdiskinheritance();
	bill.payment();
	
	//getting eror coz parent can not access child data 
	
	/*bill.bills();
	bill.cibilscore();
	bill.shooping(); */
}
}
