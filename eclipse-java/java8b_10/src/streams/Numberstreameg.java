package streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Numberstreameg {
	//Streams ;;used to process the collection of object(list of objects)
	//stream process the sequence of objects and it can be pipelined to get the required result...\
	//stream does not change original data(ie in collections  list we can modify data by using add and remove methods..)..
	//stream doesnt store any data(where as in arraylist the data will store in index..and in linkedlist data stored in nodes)
	//all java stream api interfaces and classes are in java.util.stream package..
	//it will useful  to do functional programming using lamda expression...
	 
	
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(2,3,5,6,2,2,7,9,7,9,5,4,12,14,17,19,24,23);
		  list.stream() //1..for stream ..first we use stream ()-it will return stream so that next we can perform next operations..
		   
		  //intermediate methods of streams::
		       // (var lamda ex method body)
		  .filter(x -> x%2==0)   //to apply some condition..(x is var ;;x%2==0 method body containing even no condition
		  .map(x -> x*5)        //to apply logic
		  .distinct()              // to avoid dupliacte objects...
		  .sorted()                    //to sort in asc order
		  .sorted(Comparator.reverseOrder())  //sorting in reverse order
		  .skip(1)                //skip no of elements..
		  .limit(3)                //will provide n no of objects..
		  
		
		  
		  
		  //.forEach(t -> System.out.println(t)); //for each  to iterate data which is expecting consumer lamda expression..
		  //another way is by using ***method refference =classname ::methodname*** ..i
		  //METHOD REFFRENCE =iS APPLICABLE FOR functional interface...
		  .forEach(System.out::println);
		  
		//terminal opearations or methods of streams...  
		  //streams doesnt store data +doesnt change original data..but by using collect method we collect some list of objects..
	                                                                       //1..collect()
		  List<Integer> oddlist=list.stream().distinct().filter(x -> x%2!=0).collect(Collectors.toList());
	 System.out.println(oddlist);
	 
	 System.out.println("..........AGGREGATE oPERTAIONS............");
	 //MIN MAX COUNT ARE TERMINAL OPERATIONS
	 
	 Optional<Integer> min=list.stream().min(Integer::compare);	 //min ()expects comparator which is functional interface...so instead we can write method reff
	     System.out.println("min value...."+min.get());                                 //bcoz //METHOD REFFRENCE =iS APPLICABLE FOR functional interface...
	 //without get ()we get output as optional(min value)..so get() for just value..
	     
	     Optional<Integer> max=list.stream().max(Integer::compare);	 
	     System.out.println("maxm value...."+max.get());   
	     
	  Long count  = list.stream().count();
		  System.out.println("count value======"+count);
		  
	
		  //avg ,sum not terminal operations.. but part of aggregate opertaions..
		  
		int sum = list.stream().mapToInt(x -> x).sum();
		                           //(x -> x) here we just stream the data to int..(.mapToInt)..its also some logic..
		  
		  System.out.println("sum value  "+sum);
		  
		  
		  double avg=list.stream().mapToDouble(x -> x).average().getAsDouble();
		  System.out.println("avg val==========="+avg);
	
	/**	OptionalDouble  avg1= list.stream().mapToDouble(x -> x).average();
		System.out.println("avg val1=========="+avg1.getAsDouble());  **/
		  
		  
		//find operations....
		  System.out.println("...........find operations.....................");
	Optional<Integer>	findfirst =list.stream().findFirst(); //finds first value of list..
	System.out.println(findfirst.get());
	
	
	 int  findany=list.stream().findAny().get();   //finding any value of list....
	System.out.println(findany);
	
	
	  System.out.println("...........match opertaions...............");
	  
Boolean	allmatch  =list.stream().allMatch(x -> x<50);
	  //all match expetcs predicate so condition required...
System.out.println(allmatch);

      Boolean   anymatch  =list.stream().anyMatch(x ->x==23);  //matches particular value
      System.out.println(anymatch);
      
      
   Boolean  nonmatch =list.stream().noneMatch(x -> x!=23);    //npt matching to anything..
   System.out.println(nonmatch); 
	
	System.out.println("==========================================");
	
	list.stream().forEach(System.out::println);  //iterating or printing the data....(follows insertion order)
	
	System.out.println("========parallel stream======");
	
	//list.parallelStream().forEach(System.out::println); //act as asynchronus ...(values not printing in insertion order)
	 //so by using foreachorder...we get in insertion order....
	list.parallelStream().forEachOrdered(System.out::println);
	
	//when we use terminal operations....data stream will stop and we cannot perform any opertraions after that..
	
	}
	
	

}
