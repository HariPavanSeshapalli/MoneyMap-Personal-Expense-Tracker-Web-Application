package expenseTracker.controller;

import java.io.IOException;

import expenseTracker.dao.ExpenseTracker;
import expenseTracker.dao.ExpenseTrackerSRS;
import expenseTracker.model.Expense;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class MainController
 */
@WebServlet("/MainController")
public class MainController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String tempAmount = request.getParameter("amount");
		String transactionType = request.getParameter("transactionType");
		String date = request.getParameter("date");

		if (!(tempAmount.isEmpty() && date.isEmpty()) ) {
			Double amount = Double.parseDouble(tempAmount);
			if(amount>0) {
				System.out.println(amount);
				System.out.println(transactionType);
				System.out.println(date);
	
				HttpSession session = request.getSession();
				int id = (int) session.getAttribute("userId");
	
				ExpenseTrackerSRS ex = new ExpenseTracker();
				Expense e = new Expense();
				e.setAmount(amount);
				e.setExpenseDate(date);
				boolean status = ex.AddExpense(id, e, transactionType);
				if (status) {
					System.out.println("Expense Added");
				} else
					System.out.println("Error in Expense add operation");
		
			}
		}

		
		response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1
		response.setHeader("Pragma", "no-cache"); // HTTP 1.0
		response.setDateHeader("Expires", 0); // Proxies
		
		response.sendRedirect("main.jsp");
	}

}
