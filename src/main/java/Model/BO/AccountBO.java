package Model.BO;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import Model.Bean.Account;
import Model.DAO.AccountDAO;

public class AccountBO {

	public void addAccount(Account a)
	{
		AccountDAO aDAO = new AccountDAO();
		a.setPassword(hashPassword(a.getPassword()));
		aDAO.addAccount(a);
		aDAO.close();
	}
	
	public Account getAccount(String id)
	{
		AccountDAO aDAO = new AccountDAO();
		Account a = aDAO.getAccountByUserID(id);
		aDAO.close();
		return a;
	}
	
	 private static String hashPassword(String password) {
	        try {
	            MessageDigest md = MessageDigest.getInstance("SHA-256");

	            byte[] hashed = md.digest(password.getBytes());

	            // Convert bytes → hex string
	            StringBuilder sb = new StringBuilder();
	            for (byte b : hashed) {
	                sb.append(String.format("%02x", b)); 
	            }
	            return sb.toString();

	        } catch (NoSuchAlgorithmException e) {
	            throw new RuntimeException("Lỗi hash password", e);
	        }
	    }
}
