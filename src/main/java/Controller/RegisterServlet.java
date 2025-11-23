package Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.UUID;

import Model.BO.CheckLoginBO;
import Model.Bean.Account;

/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.sendRedirect("Register.jsp");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		String confirmPassword = request.getParameter("confirmPassword");
		
		CheckLoginBO clBO = new CheckLoginBO();
		if(!clBO.checkPasswordConfirm(confirmPassword, password))
		{
			String error = "Nhập lại mật khẩu không khớp";
			request.setAttribute("error", error);
			getServletContext().getRequestDispatcher("/Register.jsp").forward(request, response);
			return;
		}
		if(!clBO.checkEmail(username))
		{
			String error = "Email không hợp lệ";
			request.setAttribute("error", error);
			getServletContext().getRequestDispatcher("/Register.jsp").forward(request, response);
			return;
		}
		if(!clBO.isExistUsername(username))
		{
			String error = "Email đã tồn tại";
			request.setAttribute("error", error);
			getServletContext().getRequestDispatcher("/Register.jsp").forward(request, response);
			return;
		}
		if(!clBO.checkPassword(password))
		{
			String error = "Password phải có ít nhất 1 ký tự hoa, thường, đặc biệt, số, lớn hơn 8 ký tự";
			request.setAttribute("error", error);
			getServletContext().getRequestDispatcher("/Register.jsp").forward(request, response);
			return;
		}
		
		Account a = new Account();
		a.setId(UUID.randomUUID());
		a.setLastLoginAt(new Timestamp(System.currentTimeMillis()));
		a.setPassword(password);
		a.setUsername(username);
		
		
		request.getSession().setAttribute("account", a);
		getServletContext().getRequestDispatcher("/ProfileSetup.jsp").forward(request, response);		
	}

}
