package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DynamicOperations {
	
	public void saveEmployee(String name,int age,long salary,String dept) throws SQLException {
		Connection con=Jdbcutill.getconnection();
	PreparedStatement ptst= con.prepareStatement("insert into employee(ename,age,salary,dept) values(?,?,?,?) ");
		          ptst.setString(1, name);           //prepared stmt -create stmt
		          ptst.setInt(2, age);                    //.setInt...setLong..setString()...
		          ptst.setLong(3, salary);               //
		          ptst.setString(4, dept);
		          
		        int rows=ptst.executeUpdate();
		        System.out.println("inserted rows..." +rows);
		        con.close();
		
			
		}
public void deleteEmployee() throws SQLException {
		Connection con=Jdbcutill.getconnection();
		PreparedStatement ptst= con.prepareStatement("delete from jdbc10.employee where eid=3 ");
		 int rows=ptst.executeUpdate();
		System.out.println("deleted rows..."+rows);
	}
public void updateEmployee(String dept, int eid) throws SQLException {
			Connection con=Jdbcutill.getconnection();
			PreparedStatement ptst= con.prepareStatement("update jdbc10.employee set dept=? where eid=?");
			                  ptst.setString(1, dept);
			                  ptst.setInt(2, eid);
			 int rows=ptst.executeUpdate();
			System.out.println("updated rows..."+rows);
		}
public void readEmployee() throws SQLException {
	Connection con=Jdbcutill.getconnection();
	Statement stmt = con.createStatement();
    ResultSet  result= stmt.executeQuery("select * from employee ");
   // System.out.println("alldata "+result);

    while(result.next()) {
   	 int id=result.getInt(1);
   	 String name=result.getString(2);
   	 int age =result.getInt(3);
   	 long salary =result.getLong(4);
   	 String dept=result.getString(5);
   	 System.out.println(id+" "+name+" "+age+" "+salary+" "+dept);
    }
}
    public void Order() throws SQLException {
		Connection con=Jdbcutill.getconnection();
		//PreparedStatement ptst= con.prepareStatement("select * from employee order by age asc ");
		Statement stmt = con.createStatement();
        ResultSet  result= stmt.executeQuery("select * from employee order by age asc ");
        while(result.next()) {
          	 int id=result.getInt(1);
          	 String name=result.getString(2);
          	 int age =result.getInt(3);
          	 long salary =result.getLong(4);
          	 String dept=result.getString(5);
          	 System.out.println(id+" "+name+" "+age+" "+salary+" "+dept);
           }
         
          
        
		 //int rows=ptst.executeUpdate();
		 //System.out.println("Order rows.."+result);
		 
		 con.close();
		
	}
	
	public void Groupby() throws SQLException {
		Connection con=Jdbcutill.getconnection();
		//PreparedStatement ptst= con.prepareStatement("select sum(salary) from employee ");
		Statement stmt = con.createStatement();
        ResultSet  result= stmt.executeQuery("select dept,sum(salary) from employee group by dept");
        while(result.next()) {
         	 //int id=result.getInt(1);
         	// String name=result.getString(2);
         	// int age =result.getInt(3);
         	 long salary =result.getLong(2);
         	 String dept=result.getString(1);
         	 System.out.println(" "+dept+"sum salary"+salary);
          }
        
		// ResultSet rows=ptst.executeQuery();
		 
		con.close();
	}
	
	public void Salaries() throws SQLException {
		Connection con=Jdbcutill.getconnection();
		Statement stmt = con.createStatement();

		ResultSet  result= stmt.executeQuery("select max(salary) from employee");
        while(result.next()) {
         	 int id=result.getInt(1);
         	// String name=result.getString(2);
         	// int age =result.getInt(3);
         	 long salary =result.getLong(1);
         	 //String dept=result.getString(5);
         	 System.out.println("highest salary"   +salary);
          } 
       
        //System.out.println("highest salary...."+result);
	}
	public void like() throws SQLException {
		Connection con=Jdbcutill.getconnection();
		Statement stmt = con.createStatement();

		ResultSet  result= stmt.executeQuery("select * from jdbc10.employee where ename like '%c%'");
		while(result.next()) {
        	 int id=result.getInt(1);
        	 String name=result.getString(2);
        	 int age =result.getInt(3);
        	 long salary =result.getLong(4);
        	 String dept=result.getString(5);
        	 System.out.println(id+" "+name+" "+age+" "+salary+" "+dept);
         }
	}
	public void operations(String d,int a) throws SQLException {
		Connection con=Jdbcutill.getconnection();
		PreparedStatement ptst= con.prepareStatement("select ename,dept,age from employee where dept=? and age>? ");
			     ptst.setString(1, d);
			     ptst.setInt(2, a);
			     ResultSet result=ptst.executeQuery();
			     while(result.next()) {
			    	 String ename=result.getString(1);
			    	 String dept=result.getString(2);
			    	 int age= result.getInt(3);
			    	 System.out.println(ename+" "+dept+" "+age);
			     }
			     con.close();
	}
  
		
		
	
		
	
        public static void main(String args[]) throws SQLException {
		 DynamicOperations dop=new DynamicOperations();
		 //dop.saveEmployee("raju", 25, 2500000L, "sql");
		// dop.saveEmployee("rani", 23, 200000L, ".net");
		// dop.saveEmployee("ravi", 24, 3000000L ,"python");
		 //dop.deleteEmployee();
		// dop.updateEmployee("sql",4);
		//dop.Order();
			//dop.Groupby();
		//dop.Salaries();
		// dop.readEmployee();
		 //dop.like();
		 dop.operations("sql", 22);
		 }
		
	 }
		
	


