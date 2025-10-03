package collections;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;


public class Deserialization {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		FileInputStream fis=new FileInputStream("C:\\Users\\rakesh\\Documents\\filesdata\\e.txt");
		ObjectInputStream ois=new ObjectInputStream(fis);
		Object obj=ois.readObject();
		Employee e=(Employee) obj;
		System.out.println(e.id+" "+e.name+" "+e.salary);
		System.out.println("deserialized successfully");
	
	}

}
