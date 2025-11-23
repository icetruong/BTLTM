package Model.BO;

import java.util.List;

import Model.Bean.User;
import Model.DAO.UserDAO;

public class UserBo {
	public void addUser(User u)
	{
		UserDAO uDAO = new UserDAO();
		uDAO.addUser(u);
		uDAO.close();
	}
	
	public User getUser(String userID)
	{
		UserDAO uDAO = new UserDAO();
		User u = uDAO.getUserByUserID(userID);
		uDAO.close();
		return u;
	}
	
	public List<User> getUsers()
	{
		UserDAO uDAO = new UserDAO();
		List<User> lu = uDAO.getUsers();
		uDAO.close();
		return lu;
	}
	
	public List<User> getUsersByDisplayName(String startName)
	{
		UserDAO uDAO = new UserDAO();
		List<User> lu = uDAO.getUsersByDisplayName(startName);
		uDAO.close();
		return lu;
	}
}
