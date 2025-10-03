package second;

import java.util.HashSet;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;



public class Concurrenttest2 {
	public void arraysettest() {
		Set<Integer> list=new CopyOnWriteArraySet<Integer>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(50);
		
		for(Integer val:list) {
			System.out.println(val);
			if(val==30);                      //not able to add number in middle...
			list.add(40);                             
			
		}
	
		System.out.println("second iteration..............");
		for(Integer val:list) {
			System.out.println(val);            //here in sets it doesnt allow duplicate values so...no repitation of number
		}                                        //40 print only one time....
		
	}
	
	public static void main(String[] args) {
		Concurrenttest2  c=new Concurrenttest2();
		c.arraysettest();
	}

}
