package Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import Model.BO.FriendshipBO;
import Model.BO.UserBo;
import Model.Bean.Friendship;
import Model.Bean.User;
import Model.DAO.UserDAO;

/**
 * Servlet implementation class FriendSearchServlet
 */
@WebServlet("/FriendSearchServlet")
public class FriendSearchServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FriendSearchServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		User u =(User)request.getSession().getAttribute("user");
		if(u == null)
		{
			response.sendRedirect("Login.jsp");
			return;
		}
		String q = request.getParameter("q");
		List<User> result;
		FriendshipBO fsBO = new FriendshipBO();
		Map<String, String> map = fsBO.BuildRelationship(u.getId().toString()); 
		UserBo uBO = new UserBo();
		if(q != null && !q.trim().isEmpty())
		{
			result = uBO.getUsersByDisplayName(q.trim());
		}
		else
		{
			result = uBO.getUsers();
		}
		
		
		request.setAttribute("users", result);
		request.setAttribute("relations", map);
		request.getRequestDispatcher("/ListUser.jsp").forward(request, response);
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
		
		
		String accept = request.getParameter("accept");
		String reject = request.getParameter("reject");
		String add = request.getParameter("add");
		String delete = request.getParameter("delete");
		if(accept != null)
		{
			fsBO.accept(model);
		}
		else if(reject != null)
		{
			fsBO.reject(model);
		}
		else if(add != null)
		{
			fsBO.addFriendship(model);
		}
		else if(delete != null)
		{
			fsBO.unfriend(model);
		}
		doGet(request, response);
	}

}
