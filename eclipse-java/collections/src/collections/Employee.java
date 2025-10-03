package collections;

import java.io.Serializable;

public class Employee implements Serializable{
	
	
	int id;
	String name;
	static int cvv;  //static and transient properties cannot be serialized...static var cannot be initialized by constructors..
	transient long salary;
	public Employee(int id, String name, long salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	


	
	

}
