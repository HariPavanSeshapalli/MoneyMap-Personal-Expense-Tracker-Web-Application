package expenseTracker.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	Connection con=null;
	public Connection GetConnection() {
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con=DriverManager.getConnection("jdbc:mysql://localhost:3306/expensetracker","root","root");
		}
		catch(Exception e) {
			
			System.out.println(e);
		}
		return con;
	}
}
