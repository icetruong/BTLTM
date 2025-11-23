package Model.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.UUID;

import Model.Bean.Account;

public class AccountDAO {
	Connection con;
	public AccountDAO()
	{
		this.con = JDBC.getConnection();
	}
	
	public void addAccount(Account model)
	{
		String sql = "Insert into accounts(id, username, password, LastLoginAt, userID) "
				+ "Values(?,?,?,?,?)";
		try
		{
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1,model.getId().toString());
			ps.setString(2, model.getUsername());
			ps.setString(3, model.getPassword());
			ps.setTimestamp(4, model.getLastLoginAt());
			ps.setString(5, model.getUserID().toString());
			
			ps.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public Account getAccountByUsername(String username)
	{
		String sql = "Select * from accounts where username = ?";
	    try {
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, username);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            Account a = new Account();
	            a.setId(UUID.fromString(rs.getString("id")));
	            a.setUsername(rs.getString("username"));
	            a.setPassword(rs.getString("password")); 
	            a.setLastLoginAt(rs.getTimestamp("lastLoginAt"));
	            a.setUserID(UUID.fromString(rs.getString("userID")));
	            return a;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}
	
	public Account getAccountByUserID(String userID)
	{
		String sql = "Select * from accounts where userID = ?";
	    try {
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, userID);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            Account a = new Account();
	            a.setId(UUID.fromString(rs.getString("id")));
	            a.setUsername(rs.getString("username"));
	            a.setPassword(rs.getString("password")); 
	            a.setLastLoginAt(rs.getTimestamp("lastLoginAt"));
	            a.setUserID(UUID.fromString(rs.getString("userID")));
	            return a;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}
	
	public boolean isExistUsername(String username)
	{
		String sql = "Select * from accounts where username = ?";
	    try {
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, username);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) 
	        {           
	            return false;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
		return true;
	}
	
	public void close()
	{
		JDBC.closeConnection(con);
	}
}
