package expenseTracker.dao;

import java.util.List;

import expenseTracker.model.Expense;
import expenseTracker.model.ExpenseHistory;
import expenseTracker.model.User;

public interface ExpenseTrackerSRS {
	public boolean InsertUser(String fullName,String email,String password);
	public User GetUserDetails(String email);
	public boolean FindUser(String email);
	public int FindUserId(String email);
	public boolean AddExpense(int userId,Expense e,String categoryName);
	public List<ExpenseHistory> GetHistory(int uId);
	public boolean DeleteExpense(int exId);
	public boolean UpdateExpense(ExpenseHistory e);
	public ExpenseHistory GetUserDetailsById(int id);
}
