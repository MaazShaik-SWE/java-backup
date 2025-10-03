package second;
                                          //to avoid CONCURRENT HANDLE EXCEPTION..in list and set we use"COPYONWRITEarraylist"
import java.util.ArrayList;                         //and "COPYONWRITEarrayset".....but for Maps..we use"CONCURRENTHASHMAP"
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;


public class Concurrenttest {
	public void arraylisttest() {
	List<Integer> list=new CopyOnWriteArrayList<Integer>();
	list.add(12);
	list.add(15);
	list.add(17);
	list.add(19);
	
	for(Integer val:list) {
		System.out.println(val);
		if(val==19) {                      //not able to add number in middle...
			list.add(22);
		}
	}
	System.out.println("=======second iteration======");       //value added in second iteraton....that to multiple times.
	                                                               //so .to avoid tahat we use if()
  for(Integer val:list) {
	System.out.println(val);                               //list allows dupliacte values....
  }
	}public static void main(String[] args) {
		Concurrenttest c=new Concurrenttest();
	c.arraylisttest();
	}
	
}


