package second;

import java.io.Serializable;

public class SerializableTest implements Serializable { //when class implements to seria..jvm will understand that it wil
	                                  //perform seria...function.
	/**
	 * 
	 */       
	private static final long serialVersionUID=112222345667888L;  // uid can be changable..
	
	String pan="JA123GHDY";
	String holdername="abc";
	long cardnum=12345677L;
	
	transient int cvv=123;         //this data did not seria....
	static int pin=12345;

}
