package Model.DAO;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBC {
	public static Connection getConnection()
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");	
			return DriverManager.getConnection("jdbc:mysql://localhost:3306/btltm","root","");
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}
	
	public static void closeConnection(Connection con)
	{
		if(con!=null)
			try
			{
				con.close();
			}
			catch(Exception e)
			{
				
			}
	}
}
