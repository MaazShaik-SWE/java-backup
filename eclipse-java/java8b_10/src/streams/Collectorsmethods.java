package streams;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Collectorsmethods {
	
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
	
	
System.out.println("=======toList();toSet();toMap()");
	
	List<Employee> ageList=list.stream().filter(x -> x.getAge()>22).collect(Collectors.toList()); //convets to list
	
	Set<Employee>  set=list.stream().collect(Collectors.toSet()); //to set
	
	Map<Integer , String > map=list.stream().collect(Collectors.toMap(x -> x.getId(),x -> x.getName())); //to map
	Map<Integer , String > map2=list.stream().collect(Collectors.toMap(Employee::getId, Employee::getName)); //to map using method reff
	
	Map<Integer ,Employee> map3=list.stream().collect(Collectors.toMap(x -> x.getId(),Function.identity()));
	//here we take Employee generic type ..which return employee objects e1,e2,..so here we use function.identity()..
	Map<Integer ,Employee> map4=list.stream().collect(Collectors.toMap(Employee::getId,Function.identity())); // using () reff but
	// we use function.idem()instead method reff bcoz internally it is static class
	
	
	
	
	System.out.println("===========toCollection()======="); //converts already present list to new collections(linked list,arraylist....)
	 LinkedList<Employee>  linkedlist=list.stream().collect(Collectors.toCollection(() -> new LinkedList<Employee>()));
	 LinkedList<Employee>  linkedlist2=list.stream().collect(Collectors.toCollection(LinkedList :: new));
	 
	 Set<Employee> setnew=list.stream().collect(Collectors.toCollection(HashSet::new));
	 
	 
	 System.out.println("====================joining()============");
	 String names=list.stream().map(Employee ::getName).collect(Collectors.joining(","));
	 System.out.println(names);                           // joining expects delimiter(a special symbol or char )which divides the names..sslarysetc...
	 
	 
	 System.out.println("============counting===========");
	 long count=list.stream().collect(Collectors.counting());
	 System.out.println(count);
	  
	 
	 System.out.println("==============collectingAndThen()========="); //first we collect data from list store in map or any collection class then convert 
	 //to other type...
	 
	 LinkedHashMap<Integer ,Employee> linkedHashMap=list.stream()
.collect(Collectors.collectingAndThen(Collectors.toMap(Employee::getId,Function.identity()),LinkedHashMap::new));
	 
	 //Collectors.toMap(Employee::getId,Function.identity()=collectin in map then to ,(LinkedHashMap::new)); linked hashmap
	 
	 System.out.println("==========minby();maxby()==============");
	  
	 Integer minBy=list.stream().map(Employee::getSalary).collect(Collectors.minBy(Comparator.naturalOrder())).get();
	           System.out.println(minBy);                                 //using get bcoz it is written optional<INT>
	 
	Optional <Integer> maxBy=list.stream().map(Employee::getSalary).collect(Collectors.maxBy(Comparator.naturalOrder()));
	  //here we get optional integer to remove that we use get()
	 
	System.out.println("=========SumminInt();SummingLong();SummingDouble();========="); 
 double summingdb=list.stream().collect(Collectors.summingDouble(Employee ::getSalary));// the sum will convert to int ,long ,dpuble
	
 
  System.out.println("=======avgint();avglong();avgdouble();======");
 double avgdb= list.stream().collect(Collectors.averagingDouble(Employee ::getSalary));
 
  System.out.println("============summmerizingInt(); summerizingLong();summerizingDouble()===========");
  //summerizing funs are collections of aggregate opertaions.....
  DoubleSummaryStatistics dss=list.stream().collect(Collectors.summarizingDouble(Employee::getSalary));
  System.out.println("min ===="+dss.getMin());
  System.out.println("max ===="+dss.getMax());
  System.out.println("count ===="+dss.getCount());
  System.out.println("avg ===="+dss.getAverage());
  System.out.println("sum ===="+dss.getSum());
  
  System.out.println("==================groupingBy();=====================");  //to get the streaming data in map..
  Map<String ,List<Employee>> groupingby=list.stream().collect(Collectors.groupingBy(Employee::getDept)); //here only one key
  System.out.println(groupingby);                               //Employee::getDept can be writte as x -> x .getDept()));
  
  
  Map<String, Long> groupby =list.stream().collect(Collectors.groupingBy(Employee::getDept,Collectors.counting()));
     System.out.println(groupby);                                                                      //key ,value
             
     //classifer=function..
 //Map<Integer,Integer>  su=list.stream().collect(Collectors.groupingBy(Employee:: getSalary, Collectors.summingInt(Employee::getSalary)));
  //here the groupingby expects key as classifer(function) and  value as any operation using collectors()s..
// System.out.println(su);
     
   Map <String ,Double > eachdeptavgsal=list.stream().collect(Collectors.groupingBy(Employee::getDept,Collectors.averagingDouble(Employee::getSalary)));
     System.out.println(eachdeptavgsal);
     
     
  Map<String ,DoubleSummaryStatistics>  aggrigateofeachDept=list.stream().collect(Collectors.
		  groupingBy(Employee ::getDept,Collectors.summarizingDouble(Employee::getSalary)));
     System.out.println(aggrigateofeachDept);
     
     
     
     System.out.println("==========partitionBY();======");// partion data based on boolean vale 
    Map<Boolean ,List<Employee>> partition=list.stream().collect(Collectors.partitioningBy(x -> x.getAge()>25));
  System.out.println(partition);
  // it is writtening first false result...then true results.....
 
 
}
}
	
//note==when our reqirement is with each we have to use group by....
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
