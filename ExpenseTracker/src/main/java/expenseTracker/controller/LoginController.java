package expenseTracker.controller;

import java.io.IOException;

import expenseTracker.dao.ExpenseTracker;
import expenseTracker.dao.ExpenseTrackerSRS;
import expenseTracker.model.User;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class LoginController
 */
@WebServlet("/LoginController")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		ExpenseTrackerSRS method = new ExpenseTracker();

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		if (method.FindUser(email)) {
			User u = method.GetUserDetails(email);

			if (u.getEmail().equalsIgnoreCase(email) && u.getPassword().equals(password)) {
				ExpenseTrackerSRS ex = new ExpenseTracker();
				int userId = ex.FindUserId(email);
				String name = u.getFullName();
				HttpSession session = request.getSession();
				session.setAttribute("userId", userId);
				session.setAttribute("name", name);
				RequestDispatcher rd = request.getRequestDispatcher("main.jsp");
				rd.forward(request, response);
			} else {
				RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
				rd.forward(request, response);
			}
		} else {
			System.out.println("Invalid Password");
			RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
			rd.forward(request, response);
		}

	}

}
