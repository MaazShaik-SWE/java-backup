package features;

public interface Teamlead {
	
	public void teamleadinfo();
	
	default String role() {
		return "teamlead";
}
	
		public static  String project() {
		return "indus project";
	}
}
	
	