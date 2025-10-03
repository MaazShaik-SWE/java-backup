package strings;

import java.util.concurrent.ConcurrentHashMap;    //20/01/23
import java.util.HashMap;
import java.util.Map;                                  //no thanks-continue=download
                                             //
import java.util.Map.Entry;


public class ConcurrentHashMapTest {
	//concurrent modification exception-to avoid -concurrent hash map
	public static void main(String[] args) {
		ConcurrentHashMap<Integer,String> con=new ConcurrentHashMap<Integer,String>();
		con.put(1, "one");
		con.put(2, "two");
		con.put(3, "three");
		con.put(4, "four");
		// con.put(null, "abcd");     //not allowing null value and null key....
		// con.put(5,null);
		for(Entry<Integer,String>entry:con.entrySet()) {
			System.out.println(entry.getKey()+"   "+entry.getValue());
		}
	}

} 

//write threds=hashmap (16 hashbuckets)
//read threads=hashmap
        //so..no safety..and no data consistency -to make it synchronized hash map(16hashbuckets)..which allows only one read and write thread..
//Concurrent hash map=(16 segments same as buckets)=this segments prepared to allow multiple threads...
//but here it has lock for each segment...so..as it allows multiple threads...in case of read threads but only single threads in write threads..