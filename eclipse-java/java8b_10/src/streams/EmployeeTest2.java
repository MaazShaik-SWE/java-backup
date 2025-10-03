package streams;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class EmployeeTest2 {
	public static void main(String[] args) {
		 List<Employee> list=new ArrayList<>();
         list.add(new Employee(102, "vivek", "male", "java", 22, 120000));
         list.add(new Employee(101, "janyath", "male", "sql", 27, 200000));
         list.add(new Employee(112, "balaji", "male", "angualr", 29, 100000));
         list.add(new Employee(132, "krishna", "male", "java", 32, 320000));
         list.add(new Employee(92, "navaneeth", "male", "sql", 35, 420000));
         list.add(new Employee(113, "vivek", "male", "java", 28, 100000));
         list.add(new Employee(105, "abhinay", "male", "devops", 22, 120000));
         list.add(new Employee(103, "rishi", "male", "java", 21, 220000));
         list.add(new Employee(109, "suchitra", "female", "aws", 32, 420000));
         list.add(new Employee(110, "rajendra", "male", "aws", 19, 520000));
         list.add(new Employee(111, "sreelala", "female", "java", 22, 150000));
         list.add(new Employee(133, "kajol", "female", "sal", 20, 150000));
  list.stream()
    .filter(x -> x.getGender().equals("male")) 
    /**normallly we use just x -> x contains("S")...something condition like this but 
    //where x contains any data type in it,,,but here x referring to OBJECT EMPLOYEE which internally contains many data types
    //so we ...first fetch any column from that employee object( x -> x.getGender().equals("male") here we fetch gender by using
    //getGender().then we apply condition on it....
    .map(x -> x.getName().toUpperCase()) **/
    .sorted()
    
    .limit(5)
    .skip(1)
    .forEach(System.out::println);
  
  // find first,find any,min sal ,max sal,avg,count,sum,allmatch,anymatch,none match,deptlist,
  //->second highest salary
  //-> dept total count
  //java dept employees
  //java dept employees +salary more than 250000
  //dept available
  // java dept avg salary
  // each dept avg salary
  
   Optional<Employee> findFirst=list.stream().findFirst();
   Optional<Employee>  findAny=list.stream().findFirst();
   
   int maxsalary=list.stream().mapToInt(Employee::getSalary).max().getAsInt();
   int minsalary=list.stream().mapToInt(Employee::getSalary).min().getAsInt();
   
  double avg=list.stream().mapToInt(Employee::getSalary).average().getAsDouble();
  long count =list.stream().count();
  int sum=list.stream().mapToInt(Employee::getSalary).sum();
  
  boolean anyMatch=list.stream().map(Employee::getName).anyMatch(x -> x. startsWith("a"));
  boolean allMatch=list.stream().map(Employee::getName).allMatch(x -> x .length()>2);
  boolean noneMatch=list.stream().map(Employee::getName).noneMatch(x -> x .endsWith("k"));
  
  
  
  list.stream().map(Employee::getDept).forEach(System.out::println);
//->second highest salary
  
  Optional<Integer> secondhighestsalary =list.stream()
		                              .map(Employee::getSalary)
		                              .distinct()
		                              .sorted(Comparator.reverseOrder())
		                              .skip(1)
		                              .findFirst();
  
//-> dept total count
  long deptcount=list.stream().map(Employee::getDept).count();
//java dept employees
  
  list.stream().filter(x -> x.getDept().equals("java")).map(Employee::getDept).forEach(System.out::println);
  
  //java dept employees +salary more than 250000
  list.stream().filter(x -> x.getDept().equals("java") && x.getSalary()>250000).forEach(System.out::println);
  
  //dept available
  list.stream().map(Employee::getDept).distinct().forEach(System.out::println);
  
  //java dept  avg salary
   
  double javaAVGsalary=list.stream().filter(x -> x.getDept().equals("java")).mapToInt(Employee::getSalary).average().getAsDouble();
  
  //each dept avg salary
 //double eachdeptavgs =list.stream().map(Employee::getDept).averageSalary().forEach(System.out::println);
  
	}
}
  
  
  
  
  
   
  
	


