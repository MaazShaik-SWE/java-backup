package strings;

public final class Strings3 {     //custom immutable class
	private final int id;
	private final String name;
	public Strings3(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	
	public static void main(String[] args) {
		Strings3 s=new Strings3(12, "sumi");
		//if var or not final and we use setters then immutability can't achieve...
		//s.setId(10);
		 System.out.println(s.getId()+"  "+s.getName());
		
	}
	
	
	
	
	

}
