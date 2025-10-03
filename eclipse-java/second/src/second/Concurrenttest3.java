package second;

import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;


public class Concurrenttest3 {
	public void maptest() {
		Map<Integer,String> list=new ConcurrentHashMap<Integer,String>();
		list.put(10,"ten");
		list.put(20,"twenty");             //not following insertion order...+value added in first iteration itself..+number is
		list.put(30, "thirty");
		list.put(50,"fifty");         //adding in middle...
		
		for(Entry<Integer, String> entry:list.entrySet()) {
			System.out.println(entry.getKey()+"  "+entry.getValue());
			list.put(40,"fourty");
		}
			
		}
			
		public static void main(String[] args) {
		Concurrenttest3 c=new Concurrenttest3();
		c.maptest();

}
}
