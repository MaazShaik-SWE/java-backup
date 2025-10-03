package second;

public class DeepCopy {
	int id;
	String name;
	
	
	
	public DeepCopy(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	
	
	public DeepCopy() {    //zero argumental constructor..
		
	}

	public static void main(String[] args) {
		DeepCopy d1=new DeepCopy (10,"abc");
		System.out.println(d1.id+ "  "+d1.name);
		
		DeepCopy d2=new  DeepCopy();
		d2.id=d1.id; //0=10
		d2.name=d1.name;//null=abc
		System.out.println(d2.id+ "  "+d2.name);
		
		
		
	}

}
