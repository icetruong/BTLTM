package Model.BO;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;

import Model.Bean.Account;
import Model.DAO.AccountDAO;

public class CheckLoginBO {
	public String handleCheckAccount(String username, String password)
	{
		AccountDAO aDAO = new AccountDAO();
	    Account a = aDAO.getAccountByUsername(username);
	    aDAO.close();
	    
	    if (a == null) 
	    	return null;

	    if (verifyPassword(password, a.getPassword())) 
	        return a.getUserID().toString();
	    System.out.println("hehe");
	    return null;
	}
	
	
	public boolean checkEmail(String email)
	{
		String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@"
				+ "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";

		// Compile the regex
		Pattern p = Pattern.compile(emailRegex);
		
		// Check if email matches the pattern
		return p.matcher(email).matches();
	}
	
	public boolean isExistUsername(String username)
	{
		AccountDAO aDAO = new AccountDAO();
		boolean check = aDAO.isExistUsername(username);
		aDAO.close();
		return check;
	}
	
	public boolean checkPasswordConfirm(String password, String passwordConfirm)
	{
		return password.equals(passwordConfirm);
	}
	
	public boolean checkPassword(String password)
	{
		String passwordRegex =
			    "^(?=.*[a-z])"           
			  + "(?=.*[A-Z])"            
			  + "(?=.*\\d)"               
			  + "(?=.*[@#$%^*&+=()_!\\-])" 
			  + "(?=\\S+$)"               
			  + ".{8,30}$";   
		
		Pattern p = Pattern.compile(passwordRegex);
		
		return p.matcher(password).matches();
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

    private static boolean verifyPassword(String rawPassword, String hashedPassword) {
        String newHash = hashPassword(rawPassword);
        return newHash.equals(hashedPassword);
    }
}
