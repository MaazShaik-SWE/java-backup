package features;

public interface Manager {
	
	public void mangerinfo();
	
		default String role() {
			return "manager";
		}
	
	//public String data1() ;
			
		default String data() {   //default String data();-abstract method...
			return "manager data";
		
		}
		
		public static String project () {
			return "SBI BANKING";
			
		
}
}
		 

