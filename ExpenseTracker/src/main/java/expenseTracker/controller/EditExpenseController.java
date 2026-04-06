package expenseTracker.controller;

import java.io.IOException;

import expenseTracker.dao.ExpenseTracker;
import expenseTracker.dao.ExpenseTrackerSRS;
import expenseTracker.model.ExpenseHistory;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class EditExpenseController
 */
@WebServlet("/EditExpenseController")
public class EditExpenseController extends HttpServlet {
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 
		String tempId=request.getParameter("id");
		String tempAmount=request.getParameter("amount");
		String date=request.getParameter("date");
		String category=request.getParameter("transactionType");
	
		int id=Integer.parseInt(tempId);
		double amount=Double.parseDouble(tempAmount);
		System.out.println(id);
		System.out.println(amount);
		System.out.println(date);
		System.out.println(category);

		
		ExpenseHistory exh=new ExpenseHistory();
		exh.setExpenseId(id);
		exh.setAmount(amount);
		exh.setExpenseDate(date);
		exh.setCategoryName(category);
		
		ExpenseTrackerSRS ex=new ExpenseTracker();
		boolean isSuccess=ex.UpdateExpense(exh);
		System.out.println("");
		if(isSuccess) {
		response.sendRedirect("main.jsp");
		}
		else {
			System.out.println("Expense not Updated");
		}
	}

}
