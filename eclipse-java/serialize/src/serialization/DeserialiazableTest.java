package serialization;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeserialiazableTest {
	
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		FileInputStream fis=new FileInputStream("C:\\Users\\rakesh\\Documents\\filesdata\\customer.txt"); //input stream to convert byte to object 
		ObjectInputStream ois=new ObjectInputStream(fis);  
		Customer c1=(Customer)ois.readObject(); //to read data..it expects type comversion..
		if(c1!=null) {
			System.err.println(c1.id+" "+c1.name+" "+c1.cvv);  //in output cvv=0 coz it is a transient data type
		}
		fis.close();
		ois.close();
		
		}
	}
	
	


