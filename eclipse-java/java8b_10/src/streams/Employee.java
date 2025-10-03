package streams;

public class Employee {

	public int id;
    public String name;
    public String gender;
    public String dept;
    public int age;
    public int salary;



   public Employee(int id, String name, String gender, String dept, int age, int salary) {
        super();
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.dept = dept;
        this.age = age;
        this.salary = salary;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getGender() {
        return gender;
    }
    public String getDept() {
        return dept;
    }
    public int getAge() {
        return age;
    }
    public int getSalary() {
        return salary;
    }
    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", gender=" + gender + ", dept=" + dept + ", age=" + age
                + ", salary=" + salary + "]";
    }

}


		
		
		
		
	
		
	

