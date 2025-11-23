package Model.BO;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import Model.Bean.Friendship;
import Model.Bean.User;
import Model.DAO.FriendshipDAO;
import Model.DAO.UserDAO;

public class FriendshipBO {
	public void addFriendship(Friendship model)
	{
		if(model.getUserID().equals(model.getFriendID()))
			return;
		model.setStatus("PENDING");
		FriendshipDAO fsDAO = new FriendshipDAO();
		fsDAO.addFriendship(model);
		fsDAO.close();
	}
	
	public void accept(Friendship model)
	{
		FriendshipDAO fsDAO = new FriendshipDAO();
		model.setStatus("ACCEPTED");
		model.setResponseAt(new Timestamp(System.currentTimeMillis()));
		fsDAO.updateFriendship(model);
		fsDAO.close();
	}
	
	public void reject(Friendship model)
	{
		FriendshipDAO fsDAO = new FriendshipDAO();
		fsDAO.deleteFriendship(model);
		fsDAO.close();
	}
	
	public void unfriend(Friendship model)
	{
		FriendshipDAO fsDAO = new FriendshipDAO();
		fsDAO.deleteFriendship(model);
		fsDAO.close();
	}
	
	public List<User> getFriends(String userID)
	{
		FriendshipDAO fsDAO = new FriendshipDAO();
		List<Friendship> lf = fsDAO.getFriends(userID);
		fsDAO.close();
		List<User> userFriends = new ArrayList<User>();
		UserDAO uDAO = new UserDAO();
		for(Friendship l : lf)
		{
			String otherID = l.getUserID().toString().equals(userID) ? l.getFriendID().toString() : l.getUserID().toString();
			User friend = uDAO.getUserByUserID(otherID);
			userFriends.add(friend);
		}
		uDAO.close();
		return userFriends;
	}
	
	public List<User> getPendingMeInvite(String userID)
	{
		FriendshipDAO fsDAO = new FriendshipDAO();
		List<Friendship> lf = fsDAO.getPendindMeInvite(userID);
		fsDAO.close();
		List<User> userFriends = new ArrayList<User>();
		UserDAO uDAO = new UserDAO();
		for(Friendship l : lf)
		{
			String otherID = l.getUserID().toString().equals(userID) ? l.getFriendID().toString() : l.getUserID().toString();
			User friend = uDAO.getUserByUserID(otherID);
			userFriends.add(friend);
		}
		uDAO.close();
		return userFriends;
	}
	
	public List<User> getPendingInviteMe(String userID)
	{
		FriendshipDAO fsDAO = new FriendshipDAO();
		List<Friendship> lf = fsDAO.getPendingInviteMe(userID);
		fsDAO.close();
		List<User> userFriends = new ArrayList<User>();
		UserDAO uDAO = new UserDAO();
		for(Friendship l : lf)
		{
			String otherID = l.getUserID().toString().equals(userID) ? l.getFriendID().toString() : l.getUserID().toString();
			User friend = uDAO.getUserByUserID(otherID);
			userFriends.add(friend);
		}
		uDAO.close();
		return userFriends;
	}
	
	public Map<String, String> BuildRelationship(String userID)
	{
		FriendshipDAO fsDAO = new FriendshipDAO();
		List<Friendship> lf = fsDAO.getAllFriendship(userID);
		fsDAO.close();
		
		Map<String, String> map = new HashMap<String, String>();
		for(Friendship l : lf)
		{
			String otherID = l.getUserID().toString().equals(userID) ? l.getFriendID().toString() : l.getUserID().toString();
			if("ACCEPTED".equals(l.getStatus()))
			{
				map.put(otherID, "FRIEND");
			}
			else if("PENDING".equals(l.getStatus()))
			{
				if(userID.equals(l.getRequestBy().toString()))
				{
					map.put(otherID, "MEINVITE");
				}
				else
				{
					map.put(otherID, "INVITEME");
				}
			}
		}
		return map;
	}
}
