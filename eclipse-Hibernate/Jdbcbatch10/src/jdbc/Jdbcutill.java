package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Jdbcutill {
	
	public final static String driver=("com.mysql.cj.jdbc.Driver");
	public final static String url=("jdbc:mysql://localhost:3306/jdbc10");
	
	public final static String user="root";
    public final static String password="root";

   public static Connection getconnection() {
	/** Connection con=null;
	 try {
		Class.forName(driver);
		con =DriverManager.getConnection(url, user, password);
		
	} catch (ClassNotFoundException | SQLException e) {
		
		e.printStackTrace();
	}
	 return con;  **/
	 
	   try {
		Class.forName(driver);
		Connection con=DriverManager.getConnection(url, user, password);
		
		return con;
	} catch (ClassNotFoundException | SQLException e) {
		
		
		e.printStackTrace();
	}
	   return null;
	   
 }
}
	 
 


