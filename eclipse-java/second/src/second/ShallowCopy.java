package second;

public class ShallowCopy {
	
	int id;
	String name;
	public ShallowCopy(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	public static void main(String[] args) {
		ShallowCopy s1=new ShallowCopy (12,"xyz");
		System.out.println(s1.id+" "+s1.name);
		
		ShallowCopy s2=s1;                         //object copy...
		System.out.println(s2.id+" "+s2.name);
	}

}
