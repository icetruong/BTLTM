package Model.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import Model.Bean.User;

public class UserDAO {
	Connection con;
	public UserDAO()
	{
		this.con = JDBC.getConnection();
	}
	
	public void addUser(User model)
	{
		String sql = "Insert into users(id, displayName, avatar, gender, address) "
				+ "Values(?,?,?,?,?)";
		try
		{
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1,model.getId().toString());
			ps.setString(2, model.getDisplayName());
			ps.setBytes(3, model.getAvatar());
			ps.setBoolean(4, model.getGender());
			ps.setString(5, model.getAddress());
			
			ps.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void UpdateUser(User model)
	{
		String sql = "Update users set displayName = ?, avatar = ?, gender = ?, address = ? where id = ?";
		try
		{
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, model.getDisplayName());
			ps.setBytes(2, model.getAvatar());
			ps.setBoolean(3, model.getGender());
			ps.setString(4, model.getAddress());
			ps.setString(5,model.getId().toString());
			
			ps.executeUpdate();
		}
		catch(Exception e)
		{
			
		}
	}
	
	public User getUserByUserID(String userID)
	{
		String sql = "Select * from Users where id = ?";
		try
		{
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, userID);
			
			ResultSet rs = ps.executeQuery();
			if(rs.next())
			{
				User model = new User();
				model.setId(UUID.fromString(rs.getString("id")));
				model.setDisplayName(rs.getString("displayName"));
				model.setAvatar(rs.getBytes("avatar"));
				model.setGender(rs.getBoolean("gender"));
				model.setAddress(rs.getString("address"));
				
				return model;
			}
		}
		catch(Exception e)
		{
		}

		return null;
	}
	
	public List<User> getUsersByDisplayName(String nameStart)
	{
	    List<User> lu = new ArrayList<>();
	    String sql = "Select * from Users where displayName LIKE ?";
	    try
	    {
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, nameStart + "%");  

	        ResultSet rs = ps.executeQuery();
	        while(rs.next())
	        {
	            User model = new User();
	            model.setId(UUID.fromString(rs.getString("id")));
	            model.setDisplayName(rs.getString("displayName"));
	            model.setAvatar(rs.getBytes("avatar"));
	            model.setGender(rs.getBoolean("gender"));
	            model.setAddress(rs.getString("address"));
	            
	            lu.add(model);
	        }
	    }
	    catch(Exception e)
	    {
	    	
	    }
	    return lu;
	}
	
	public List<User> getUsers()
	{
	    List<User> lu = new ArrayList<>();
	    String sql = "Select * from Users";
	    try
	    {
	        PreparedStatement ps = con.prepareStatement(sql);

	        ResultSet rs = ps.executeQuery();
	        while(rs.next())
	        {
	            User model = new User();
	            model.setId(UUID.fromString(rs.getString("id")));
	            model.setDisplayName(rs.getString("displayName"));
	            model.setAvatar(rs.getBytes("avatar"));
	            model.setGender(rs.getBoolean("gender"));
	            model.setAddress(rs.getString("address"));
	            
	            lu.add(model);
	        }
	    }
	    catch(Exception e)
	    {
	    	
	    }
	    return lu;
	}
	
	public void close()
	{
		JDBC.closeConnection(con);
	}
	
	
}
