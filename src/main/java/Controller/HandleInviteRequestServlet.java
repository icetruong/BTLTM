package Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

import Model.BO.FriendshipBO;
import Model.Bean.Friendship;
import Model.Bean.User;

/**
 * Servlet implementation class HandleInviteRequestServlet
 */
@WebServlet("/HandleInviteRequestServlet")
public class HandleInviteRequestServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public HandleInviteRequestServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		User u =(User) request.getSession().getAttribute("user");
		if(u == null)
		{
			response.sendRedirect("Login.jsp");
			return;
		}
		FriendshipBO fsBO = new FriendshipBO();
		List<User> lu = fsBO.getPendingInviteMe(u.getId().toString());
		
		request.setAttribute("requests", lu);
		getServletContext().getRequestDispatcher("/InviteMe.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String friendID = request.getParameter("fromUser");
		User u =(User)request.getSession().getAttribute("user");
		
		String accept = request.getParameter("accept");
		String reject = request.getParameter("reject");
		if(accept != null)
		{
			Friendship model = new Friendship();
			model.setUserID(u.getId());
			model.setFriendID(UUID.fromString(friendID));
			model.setRequestBy(u.getId());
			FriendshipBO fsBO = new FriendshipBO();
			fsBO.accept(model);
		}
		else if(reject != null)
		{
			Friendship model = new Friendship();
			model.setUserID(u.getId());
			model.setFriendID(UUID.fromString(friendID));
			model.setRequestBy(u.getId());
			FriendshipBO fsBO = new FriendshipBO();
			fsBO.reject(model);
		}
		doGet(request, response);
			
		
	}

}
