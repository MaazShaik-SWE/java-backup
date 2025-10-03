package logics;

public class Singelton {
	 // creates single object for multiple requests..
	 //spring bean scope have two types ..1...singelton .2..prototype..
	//by default bean has singelton scope..
	private static Singelton singelton;
		private Singelton() { //constructor
		}
		
		public static Singelton getInstance() {
			if (singelton==null) {
				singelton =new Singelton(); //object
			}
			
			return singelton;
		}
		
		 public static void main(String[] args) {
			Singelton s1= Singelton.getInstance();
			Singelton s2= Singelton.getInstance();
			Singelton s3= Singelton.getInstance();
			Singelton s4= Singelton.getInstance();
			System.out.println(s1);
			System.out.println(s2);
			System.out.println(s3);
			System.out.println(s4);
		 }
			
}		
		
			
			
	
		
	


