package datatypes;

public class Constructor1 {
	int sid;
	String sname;
	boolean sresult;
	char sgrade;
	//generate constructor by right click-source -generate const using fields....
	public Constructor1(int sid, String sname, boolean sresult, char sgrade) {   
		super();
		this.sid = sid;               //this keyword is used when local var and instance var are same 
		this.sname = sname;
		this.sresult = sresult;
		this.sgrade = sgrade;
	}
	public static void main(String[] args) {
		Constructor1 c=new Constructor1(100,"abc",true,'A');
		System.out.println(c.sid);
		System.out.println(c.sname);
		System.out.println(c.sresult);
		System.out.println(c.sgrade);
		
	}
	

}
