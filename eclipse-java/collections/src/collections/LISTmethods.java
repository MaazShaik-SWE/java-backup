package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class LISTmethods {
	
public static void main(String[] args) {
    List<Integer> list=Arrays.asList(12,13,14,15,16);
    
   Object[] arr=list.toArray(); 
   
   List<Object> list2=Arrays.asList(arr);
   
   Integer min=Collections.min(list);
   Integer max=Collections.max(list);
   
   
    Collections.sort(list);
    
    ArrayList<Integer> arraylist= new ArrayList<>(); //array list is asynchronus
        List<Integer>  synclist =  Collections.synchronizedList(arraylist);   //converting it to synchronized..
        
     HashSet<Integer> hashset=new HashSet<Integer>();
       Set<Integer>  syncset=Collections.synchronizedSet(hashset);
       
     HashMap<Integer,Integer> hashmap=new HashMap<Integer,Integer>();
      Map<Integer,Integer>  syncmap=Collections.synchronizedMap(hashmap);
      
    // Map<Integer,Integer> map=new Map<>();     -getting cannot instantitate type error...
  //   Map<Integer,Integer>  syncmap1=Collections.synchronizedMap(syncmap1);  //map and list are super calssess..
       
   // List<Integer> list1=new List<>();
   //  List<Integer> synclist2=Collections.synchronizedList(synclist2);
     
     
    
    
    
   
   
   
   
   
   
   
    
    
    
   
}

}
