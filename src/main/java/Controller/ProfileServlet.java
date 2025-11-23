package Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

import Model.BO.AccountBO;
import Model.BO.CheckLoginBO;
import Model.BO.UserBo;
import Model.Bean.Account;
import Model.Bean.User;

/**
 * Servlet implementation class ProfileServlet
 */
@WebServlet("/ProfileServlet")
@MultipartConfig(maxFileSize = 10 * 1024 * 1024)
public class ProfileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ProfileServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String userID = request.getParameter("userID");
		AccountBO aBO = new AccountBO();
		Account a = aBO.getAccount(userID);
		UserBo uBO = new UserBo();
		User u = uBO.getUser(userID);
		
		request.setAttribute("account", a);
		request.setAttribute("user", u);
		getServletContext().getRequestDispatcher("/ProfileDetail.jsp").forward(request, response);	
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		Account a =(Account) request.getSession().getAttribute("account");
		if(a != null)
		{
			String displayName = request.getParameter("displayName");
			boolean gender = "1".equals(request.getParameter("gender"));
			String address = request.getParameter("address");

			
			Part avatarPart = request.getPart("avatar");
		
	        byte[] avatarBytes = null;

	        if (avatarPart != null && avatarPart.getSize() > 0) {
	            try (InputStream is = avatarPart.getInputStream()) {
	                avatarBytes = is.readAllBytes();
	            }
	        } else {
	            try (InputStream is = getServletContext()
	                    .getResourceAsStream("/assets/default-avatar.jpg")) {
	                if (is != null) {
	                    avatarBytes = is.readAllBytes();
	                }
	            }
	        }
		        
	        User u = new User();
	        UUID userID = UUID.randomUUID();
	        u.setId(userID);
	        u.setAvatar(avatarBytes);
	        u.setDisplayName(displayName);
	        u.setGender(gender);
	        u.setAddress(address);
	        
	        a.setUserID(userID);
	        
	        UserBo uBO = new UserBo();
	        uBO.addUser(u);
	        
	        AccountBO aBO = new AccountBO();
	        aBO.addAccount(a);
	        
	        request.getSession().removeAttribute("account");
	        request.getSession().setAttribute("user", u);
	        response.sendRedirect("HomeServlet");
		}
		
	}

}
