package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Staticoperations {
	public void saveEmployee() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc10", "root", "root");
			Statement stmt = con.createStatement();
			int result = stmt.executeUpdate("insert into employee(ename,age,salary,dept) values ('abc',22,1000000,'java' )");
			System.out.println("inserted rows" + result);
			con.close();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch (SQLException e) {
			e.printStackTrace();
		}

		
	}
	public void updateEmployee() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc10", "root", "root");
			Statement stmt = con.createStatement();
			int result = stmt.executeUpdate("update employee set dept='.net' where eid =01");
			System.out.println("updated rows" +result);
			con.close();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
	}
	public void deleteEmployee() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc10", "root", "root");
			Statement stmt = con.createStatement();
			int result = stmt.executeUpdate("delete from Jdbc10.employee  where ename='abc' ");
			System.out.println("deleted rows" +result);
			con.close();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void getAllEmps() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc10", "root", "root");
			Statement stmt = con.createStatement();
			         ResultSet  result= stmt.executeQuery("select * from employee");
			         
			         while(result.next()) {
			        	 int id=result.getInt(1);
			        	 String name=result.getString(2);
			        	 int age =result.getInt(3);
			        	 long salary =result.getLong(4);
			        	 String dept=result.getString(5);
			        	 System.out.println(id+" "+name+" "+age+" "+salary+" "+dept);
			        	 
			         }
			       //  stmt.close()	;	         
			         con.close();
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}
		
	}
		public static void main(String args[]) {
		Staticoperations s = new Staticoperations();
       //s.updateEmployee();
		//s.saveEmployee();
		//s.deleteEmployee();
		s.getAllEmps();

	}

}
