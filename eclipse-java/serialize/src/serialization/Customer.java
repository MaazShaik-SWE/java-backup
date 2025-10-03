package serialization;

import java.io.Serializable;

public class Customer  implements  Serializable{
	/** 
	 * 
	 */
	private static final long serialVersionUID =1L;
	
	
	
	int id;
	String name;                                     //1..class implements to serializable...
	transient int cvv;                                                 //generate serialized id
	                                   //if some properties do not want to serialize make them Transient...
	static int accNo=10000;        //alos not serailiaze and could not initilaize/generate using constructor...
   public Customer(int id, String name, int cvv) {
				super();
			this.id = id;
			this.name = name;
			this.cvv = cvv;
	}    //ACCnO  is a static  so..not initialized 
	
	

}
