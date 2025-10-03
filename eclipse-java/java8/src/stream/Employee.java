package stream;

public class Employee {
	
	public int eid;
	public String ename;
	public String gender;
	public String dept;
	public int age;
	public int salary;
	public Employee(int eid, String ename, String gender, String dept, int age, int salary) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.gender = gender;
		this.dept = dept;
		this.age = age;
		this.salary = salary;
	}
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	
	public String toString() {
		return "Employee [id=" + eid + ", name=" + ename + ", gender=" + gender + ", dept=" + dept + ", age=" + age
                + ", salary=" + salary + "]";
		
		
		
	}
	
	

}
