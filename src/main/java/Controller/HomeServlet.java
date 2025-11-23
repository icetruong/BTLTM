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
 * Servlet implementation class HomeServlet
 */
@WebServlet("/HomeServlet")
public class HomeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public HomeServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		User u =(User) request.getSession().getAttribute("user");
		FriendshipBO fsBO = new FriendshipBO();
		List<User> lu = fsBO.getFriends(u.getId().toString());
		request.setAttribute("friends", lu);
		getServletContext().getRequestDispatcher("/Welcome.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
		String friendID = request.getParameter("targetId");
		User u =(User)request.getSession().getAttribute("user");
		

		Friendship model = new Friendship();
		model.setUserID(u.getId());
		model.setFriendID(UUID.fromString(friendID));
		model.setRequestBy(u.getId());
		FriendshipBO fsBO = new FriendshipBO();
		
		String delete = request.getParameter("delete");
		if(delete != null)
		{
			fsBO.unfriend(model);
		}
		doGet(request, response);
		doGet(request, response);
	}

}
