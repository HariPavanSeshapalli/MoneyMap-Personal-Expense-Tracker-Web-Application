package expenseTracker.controller;

import java.io.IOException;

import expenseTracker.dao.ExpenseTracker;
import expenseTracker.dao.ExpenseTrackerSRS;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/DeleteExpenseController")
public class DeleteExpenseController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
  
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		String tempId=request.getParameter("id");
		System.out.println(tempId);
		
		int id=Integer.parseInt(tempId);
		
		ExpenseTrackerSRS ex= new ExpenseTracker();
		boolean isSuccess=ex.DeleteExpense(id);
		if(isSuccess) {
			response.sendRedirect("main.jsp");
		}
			
	}

}
