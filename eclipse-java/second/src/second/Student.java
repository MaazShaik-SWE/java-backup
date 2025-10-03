package second;

public class Student implements Cloneable{ //implements to cloneable is must when using clone()...
	int id;
	String name;
	long mobile;
	public Student(int id, String name, long mobile) {
		super();
		this.id = id;
		this.name = name;
		this.mobile = mobile;
	}
	public static void main(String[] args) throws CloneNotSupportedException {
		Student s1=new Student(25,"abc",1234567888L);
		System.out.println(s1.id+" "+s1.name+" "+s1.mobile);
		
		Student s2=(Student)s1.clone();           //object copy same as shallow copy but here by using  clone()..
		System.out.println(s2.id+" "+s2.name+" "+s2.mobile);
		
	}

}
