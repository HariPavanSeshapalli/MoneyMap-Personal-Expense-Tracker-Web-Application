package expenseTracker.controller;

import java.io.IOException;

import expenseTracker.dao.ExpenseTracker;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class LoginController
 */
@WebServlet("/RegisterController")
public class RegisterController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		System.out.println("Welcome");
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String password = request.getParameter("password");

		ExpenseTracker et = new ExpenseTracker();
		
		boolean isSuccess = et.InsertUser(name, email, password);
		System.out.println(isSuccess);
		if(isSuccess) {
			System.out.println("login Success");
			RequestDispatcher rd=request.getRequestDispatcher("login.jsp");
			rd.forward(request,response);
		}
		else
		{
			System.out.println("login failed");
			RequestDispatcher rd=request.getRequestDispatcher("register.jsp");
			rd.forward(request,response);
		}

	}

}
