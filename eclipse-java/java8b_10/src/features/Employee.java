package features;

public class Employee  implements Manager ,Teamlead{

	@Override
	public void mangerinfo() {
		System.out.println("mangerinfo");
		
	}
	
	@Override
	public void teamleadinfo() {
		System.out.println("team lead info");
		
	}
	
@Override
	public String role() {
		
		return Manager.super.role(); //ambiguity...=backward compatibilty...
	}
@Override
public String data() {
	
	return Manager.super.data();
}


public static void main(String[] args) {
	 Employee e=new Employee();
	// e.mangerinfo();
	// e.teamleadinfo();
	System.out.println(e.role());
	System.out.println(e.data());
	System.out.println(Manager.project());
	
}


}


	
//diamond problem::in the interface when we add any new methods we have change in every parentclass will disturb ..called as diamond prblm
//backward compatibilty...
//enum
