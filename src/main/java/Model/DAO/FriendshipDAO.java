package Model.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import Model.Bean.Friendship;

public class FriendshipDAO {
	Connection con;

    public FriendshipDAO() {
        this.con = JDBC.getConnection();
    }
    
    
    public void addFriendship(Friendship model)
    {
    	String sql = "Insert into friendships(userID, friendID, status, requestedBy) "
    			+ "Values(?,?,?,?)";
    	try
		{
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, model.getUserID().toString());
			ps.setString(2, model.getFriendID().toString());
			ps.setString(3, model.getStatus());
			ps.setString(4, model.getRequestBy().toString());
				
			ps.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
    }
    
    public void updateFriendship(Friendship model)
    {
    	String sql = """
    	        UPDATE friendships
    	           SET status = ?, respondedAt = ?
    	         WHERE userLo = (CASE WHEN ? < ? THEN ? ELSE ? END)
    	           AND userHi = (CASE WHEN ? < ? THEN ? ELSE ? END)
    	           AND status = 'PENDING'
    	    """;
    	try
		{
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, model.getStatus());
			ps.setTimestamp(2, model.getResponseAt());
	        ps.setString(3, model.getUserID().toString()); ps.setString(4, model.getFriendID().toString()); 
	        ps.setString(5, model.getUserID().toString()); ps.setString(6, model.getFriendID().toString());
	        ps.setString(7, model.getUserID().toString()); ps.setString(8, model.getFriendID().toString()); 
	        ps.setString(9, model.getFriendID().toString()); ps.setString(10, model.getUserID().toString());
				
			ps.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}   	
    }
    
    public void deleteFriendship(Friendship model)
    {
    	String sql = """
                DELETE FROM friendships
                 WHERE userLo = (CASE WHEN ? < ? THEN ? ELSE ? END)
                   AND userHi = (CASE WHEN ? < ? THEN ? ELSE ? END)
            """;
    	try
		{
			PreparedStatement ps = con.prepareStatement(sql);
			 ps.setString(1, model.getUserID().toString()); ps.setString(2, model.getFriendID().toString()); 
			 ps.setString(3, model.getUserID().toString()); ps.setString(4, model.getFriendID().toString());
	         ps.setString(5, model.getUserID().toString()); ps.setString(6, model.getFriendID().toString()); 
	         ps.setString(7, model.getFriendID().toString()); ps.setString(8, model.getUserID().toString());
				
			ps.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}  	
    }
    
    public List<Friendship> getFriends(String userID)
    {
    	List<Friendship> li = new ArrayList<Friendship>();
    	String sql = """
    	            SELECT * FROM friendships
    	            WHERE status = 'ACCEPTED' AND (userID = ? OR friendID = ?)
    	            ORDER BY id DESC
    	        """;
    	try
 		{
 			PreparedStatement ps = con.prepareStatement(sql);
 			ps.setString(1, userID);
            ps.setString(2, userID);
            ResultSet rs = ps.executeQuery();
            while(rs.next())
            {
            	Friendship model = new Friendship();
            	model.setId(rs.getLong("id"));
            	model.setUserID(UUID.fromString(rs.getString("userID")));
            	model.setFriendID(UUID.fromString(rs.getString("friendID")));
            	model.setStatus(rs.getString("status"));
            	model.setRequestBy(UUID.fromString(rs.getString("requestedBy")));
            	model.setResponseAt(rs.getTimestamp("respondedAt"));
            	
            	li.add(model);
            }
 				
 		}
 		catch(Exception e)
 		{
 			e.printStackTrace();
 		}  
    	 
    	 return li;
    }
    
    public List<Friendship> getAllFriendship(String userID)
    {
    	List<Friendship> li = new ArrayList<Friendship>();
    	String sql = """
    	            SELECT * FROM friendships
    	            WHERE userID = ? OR friendID = ?
    	        """;
    	try
 		{
 			PreparedStatement ps = con.prepareStatement(sql);
 			ps.setString(1, userID);
            ps.setString(2, userID);
            ResultSet rs = ps.executeQuery();
            while(rs.next())
            {
            	Friendship model = new Friendship();
            	model.setId(rs.getLong("id"));
            	model.setUserID(UUID.fromString(rs.getString("userID")));
            	model.setFriendID(UUID.fromString(rs.getString("friendID")));
            	model.setStatus(rs.getString("status"));
            	model.setRequestBy(UUID.fromString(rs.getString("requestedBy")));
            	model.setResponseAt(rs.getTimestamp("respondedAt"));
            	
            	li.add(model);
            }
 				
 		}
 		catch(Exception e)
 		{
 			e.printStackTrace();
 		}  
    	 
    	 return li;
    }
    
    public List<Friendship> getPendingInviteMe(String userID)
    {
    	List<Friendship> li = new ArrayList<Friendship>();
    	String sql = """
    	            SELECT * FROM friendships
    	            WHERE status = 'PENDING' AND requestedBy <> ? AND (userID = ? OR friendID = ?)
    	            ORDER BY id DESC
    	        """;
    	try
 		{
 			PreparedStatement ps = con.prepareStatement(sql);
 			ps.setString(1, userID);
 			ps.setString(2, userID);
            ps.setString(3, userID);
            ResultSet rs = ps.executeQuery();
            while(rs.next())
            {
            	Friendship model = new Friendship();
            	model.setId(rs.getLong("id"));
            	model.setUserID(UUID.fromString(rs.getString("userID")));
            	model.setFriendID(UUID.fromString(rs.getString("friendID")));
            	model.setStatus(rs.getString("status"));
            	model.setRequestBy(UUID.fromString(rs.getString("requestedBy")));
            	model.setResponseAt(rs.getTimestamp("respondedAt"));
            	
            	li.add(model);
            }
 				
 		}
 		catch(Exception e)
 		{
 			e.printStackTrace();
 		}  
    	 
    	return li;
    	
    }
    
    public List<Friendship> getPendindMeInvite(String userID)
    {
    	List<Friendship> li = new ArrayList<Friendship>();
    	String sql = """
    	            SELECT * FROM friendships
    	            WHERE status = 'PENDING' AND requestedBy = ? 
    	            ORDER BY id DESC
    	        """;
    	try
 		{
 			PreparedStatement ps = con.prepareStatement(sql);
 			ps.setString(1, userID);
            ResultSet rs = ps.executeQuery();
            while(rs.next())
            {
            	Friendship model = new Friendship();
            	model.setId(rs.getLong("id"));
            	model.setUserID(UUID.fromString(rs.getString("userID")));
            	model.setFriendID(UUID.fromString(rs.getString("friendID")));
            	model.setStatus(rs.getString("status"));
            	model.setRequestBy(UUID.fromString(rs.getString("requestedBy")));
            	model.setResponseAt(rs.getTimestamp("respondedAt"));
            	
            	li.add(model);
            }
 				
 		}
 		catch(Exception e)
 		{
 			e.printStackTrace();
 		}  
    	 
    	return li;
    	
    }

    public void close() {
        JDBC.closeConnection(con);
    }
}
