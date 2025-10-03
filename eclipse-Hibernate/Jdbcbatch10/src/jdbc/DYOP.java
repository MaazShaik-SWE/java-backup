package jdbc;

import java.sql.*;
public class DYOP {
	public  void saveemployee(String name,int age,long salary,String dept) throws ClassNotFoundException, SQLException {
		final String driver=("com.mysql.cj.jdbc.Driver");
		Class.forName(driver);
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc10","root" ,"root" );
		PreparedStatement ptst= con.prepareStatement("insert into employee(ename,age,salary,dept) values(?,?,?,?) ");
        ptst.setString(1, name);
        ptst.setInt(2, age);
        ptst.setLong(3, salary);
        ptst.setString(4, dept);
        int rows=ptst.executeUpdate();
        System.out.println("inserted rows..." +rows);
        con.close();
	
		
		
		
		
	}
	public static void main(String args[]) throws ClassNotFoundException, SQLException {
		DYOP  d= new DYOP();
		d.saveemployee("sumiya",  25, 600000L, "java");
	}

}
