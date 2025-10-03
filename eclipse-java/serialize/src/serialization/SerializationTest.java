package serialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializationTest {
	public static void main(String [] args) throws IOException {
		Customer c=new Customer(101,"sumiya",20);
		
		FileOutputStream fos=new FileOutputStream
				("C:\\Users\\rakesh\\Documents\\filesdata\\customer.txt"); //to read file using file output stream..
	    ObjectOutputStream oos=new ObjectOutputStream(fos);
	                       oos.writeObject(c);    //to write object code in to byte code
	                       oos.close();
	                       fos.close();
	                       System.out.println("customer data serialiazed successfully");
		 
	}

}
