package datatypes;

public class Test {
	public void sendNotifictaion(String type) {
		FactoryDesign fd=new FactoryDesign (type);  //method..
		fd.send();
	}
	
	
	public static void main(String[] args) { 
		Test t=new Test();
		t.sendNotifictaion("Sms");
		
	}
	

}
