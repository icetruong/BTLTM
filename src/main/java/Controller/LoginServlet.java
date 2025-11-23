package Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import Model.BO.CheckLoginBO;
import Model.BO.UserBo;
import Model.Bean.Account;
import Model.Bean.User;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.sendRedirect("Login.jsp");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		CheckLoginBO clBO = new CheckLoginBO();
		
		String userID = clBO.handleCheckAccount(username, password);
		
		if(userID != null)
		{
			UserBo uBO = new UserBo();
			User user = uBO.getUser(userID);
			request.getSession().setAttribute("user", user);
			response.sendRedirect("HomeServlet");
		}
		else
		{
			String error = "Tên đăng nhập và mật khẩu không đúng";
			request.setAttribute("error", error);
			getServletContext().getRequestDispatcher("/Login.jsp").forward(request, response);
		}
	}

}
