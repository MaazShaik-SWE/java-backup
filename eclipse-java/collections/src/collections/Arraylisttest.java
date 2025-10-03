package collections;


import java.util.ArrayList;

public class Arraylisttest {
	public void array() {
		  ArrayList<Integer>  list=new ArrayList<Integer>();            // ArrayList<E> expects <E> elements type 
	    list.add(2);
	    list.add(3);
	    list.add(4);
	    list.add(5);
	    
	    
	  //  list.remove(0); //remove()expects index value of above given list
	 //   list.add(1, 6);  //expects index value with integer value...
	    
	  //  System.out.println(list.get(0)); //get ()expects index value of what we want to read
	 //   System.out.println(list.get(1));
	    
	    System.out.println(list.size()); //gives size of arraylist
	    
	    for(Integer i:list) {           //iterator....
	    	System.out.println(i);
	    }
	}
	    
	   public static void main(String args[]) {
		   Arraylisttest  l=new Arraylisttest ();
		   l.array();
		   
	   }
} 
	    
	    
	    
	    
	
	
	
	 
	


