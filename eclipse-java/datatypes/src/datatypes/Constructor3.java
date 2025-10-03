package datatypes;

public class Constructor3 {
	int id;
	String name="teja it";
	
	public Constructor3() {
		System.out.println("default constructor...");
	}
	
	
	
	public Constructor3(int id) {
		super();
		this.id = id;
		System.out.println("single argumental const....");
	}



	public Constructor3(int id, String name) {
		super();
		this.id = id;
		this.name = name;
		System.out.println("double argumental const....");
	}
	public static void main(String[] args) {
		Constructor3 c=new Constructor3();
		System.out.println(c.id+" "+c.name);
		
		Constructor3 c1=new Constructor3(12);
		System.out.println(c1.id+" "+c1.name);
		
		Constructor3 c2=new Constructor3(12,"abc");
		System.out.println(c2.id+" "+c2.name);
	}
}
		
	
	
	
	
	


