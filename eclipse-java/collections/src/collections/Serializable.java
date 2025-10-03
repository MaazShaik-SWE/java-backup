package collections;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Serializable {
	
	public static void main(String args[]) throws IOException  {
		Employee e =new Employee(1,"sumiya",8L);
		FileOutputStream fos=new FileOutputStream("C:\\Users\\rakesh\\Documents\\filesdata\\emp.txt");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		oos.writeObject(e);
		oos.close();
	    fos.close();
	    System.out.println("serialization completed successfully");
		
	}
	
	
}
