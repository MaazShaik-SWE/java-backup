package practice;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
public class Stream1 {
	public static void main(String[] args) {
		
	
    List<Integer> list =Arrays.asList(10,21,54,89,68,41,45);
         List<Integer> filterddata = list.stream().filter(i -> i%2==0).collect(Collectors.toList());
                      System.out.println(filterddata);
                      
        List<Integer>   mapdata = list.stream().map(i-> i*2).collect(Collectors.toList());
                  System.out.println(mapdata);
                  
                  
                  
     Long  number = list.stream().count();
     System.out.println(number);
     
     
  List< Integer > sortlist=list.stream().sorted().collect(Collectors.toList());
                  System.out.println(sortlist);
                  
        
                  
	

}
}
