package expenseTracker.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import expenseTracker.model.Expense;
import expenseTracker.model.ExpenseHistory;
import expenseTracker.model.User;
import expenseTracker.utility.DBConnection;

public class ExpenseTracker implements ExpenseTrackerSRS {

	int FindCategoryId(String category) {
		int id = 0;
		switch (category) {
		case "Food" -> id = 1;
		case "Rent" -> id = 2;
		case "Transport" -> id = 3;
		case "Shopping" -> id = 4;
		case "Bills" -> id = 5;
		case "Entertainment" -> id = 6;
		case "Health" -> id = 7;
		case "Other" -> id = 8;

		}
		return id;
	}

	@Override
	public boolean InsertUser(String fullName, String email, String password) {

		boolean isSuccess = false;
		DBConnection cn = new DBConnection();
		Connection con = cn.GetConnection();
		try {
			PreparedStatement ps = con.prepareStatement("insert into users(full_name,email,password) values(?,?,?); ");
			ps.setString(1, fullName);
			ps.setString(2, email);
			ps.setString(3, password);

			int n = ps.executeUpdate();
			if (n > 0)
				isSuccess = true;
		} catch (Exception e) {
			System.out.println(e);
		}
		return isSuccess;
	}

	@Override
	public User GetUserDetails(String email) {

		DBConnection cn = new DBConnection();
		Connection con = cn.GetConnection();

		User u = new User();
		try {
			PreparedStatement ps = con.prepareStatement("select * from users where email=?");
			ps.setString(1, email);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				u.setUserId(rs.getInt(1));
				u.setFullName(rs.getString(2));
				u.setEmail(rs.getString(3));
				u.setPassword(rs.getString(4));
			}

		} catch (Exception e) {
			System.out.println(e);
		}

		return u;
	}

	@Override
	public boolean FindUser(String email) {
		boolean isPresent = false;
		DBConnection cn = new DBConnection();
		Connection con = cn.GetConnection();
		try {
			PreparedStatement ps = con.prepareStatement("select count(email) from users where email=?");
			ps.setString(1, email);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				int count = rs.getInt(1);
				if (count > 0) {
					isPresent = true;
				}
			}
		} catch (Exception e) {
			System.out.println(e);
		}

		return isPresent;
	}

	@Override
	public boolean AddExpense(int userId, Expense e, String categoryName) {
		boolean isSuccess = false;
		DBConnection db = new DBConnection();
		Connection con = db.GetConnection();
		try {

			PreparedStatement ps = con
					.prepareStatement("insert into expenses(user_id,category_id,amount,expense_date) values(?,?,?,?);");
			ps.setInt(1, userId);
			ps.setInt(2, FindCategoryId(categoryName));
			ps.setDouble(3, e.getAmount());
			ps.setString(4, e.getExpenseDate());

			int n = ps.executeUpdate();
			if (n > 0) {
				isSuccess = true;
			}
		} catch (Exception ex) {
			System.out.println(ex);
		}
		return isSuccess;
	}

	@Override
	public int FindUserId(String email) {
		int id = 0;

		DBConnection cn = new DBConnection();
		Connection con = cn.GetConnection();
		try {
			PreparedStatement ps = con.prepareStatement("select user_id from users where email=?");
			ps.setString(1, email);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				id = rs.getInt(1);

			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return id;
	}

	@Override
	public List<ExpenseHistory> GetHistory(int u) {
		List<ExpenseHistory> list = new ArrayList<>();
		DBConnection db = new DBConnection();
		Connection con = db.GetConnection();
		try {
			PreparedStatement ps = con.prepareStatement(
					"select e.expense_id,e.amount,c.category_name,e.expense_date from expenses e join categories c on e.category_id=c.category_id where user_id=?  order  by e.expense_date desc;");
			
			ps.setInt(1, u);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				ExpenseHistory exh = new ExpenseHistory();
				exh.setExpenseId(rs.getInt(1));
				exh.setAmount(rs.getDouble(2));
				exh.setCategoryName(rs.getString(3));
				exh.setExpenseDate(rs.getString(4));
				list.add(exh);
			}

		} catch (Exception e) {
			System.out.println(e);
		}
		return list;
	}

	@Override
	public boolean DeleteExpense(int exId) {
		boolean isSuccess = false;
		DBConnection db=new DBConnection();
		Connection con =db.GetConnection();
		try {
			PreparedStatement ps=con.prepareStatement("delete from expenses where expense_id=?");
			ps.setInt(1, exId);
			int n=ps.executeUpdate();
			if(n>0)
				isSuccess=true;
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return isSuccess;
	}

	@Override
	public boolean UpdateExpense(ExpenseHistory e) {
		boolean isSuccess = false;
		DBConnection db=new DBConnection();
		Connection con=db.GetConnection();
		try {
			int id=FindCategoryId(e.getCategoryName());
			PreparedStatement ps=con.prepareStatement("update expenses set category_id=? ,amount=? ,expense_date=? where expense_id=?;");
			ps.setInt(1, id);
			ps.setDouble(2, e.getAmount());
			ps.setString(3, e.getExpenseDate());
			ps.setInt(4, e.getExpenseId());	
			int n=ps.executeUpdate();
			if(n>0)
				isSuccess=true;
		}
		catch(Exception e1) {
			
		}
		return isSuccess;
	}

	@Override
	public ExpenseHistory GetUserDetailsById(int id) {
		boolean isSuccess=false;
		DBConnection db=new DBConnection();
		Connection con=db.GetConnection();
		ExpenseHistory exh = new ExpenseHistory();
		try {
			PreparedStatement ps=con.prepareStatement("select e.expense_id,e.amount,c.category_name,e.expense_date from expenses e join categories c on e.category_id=c.category_id where expense_id=?  ;");
			ps.setInt(1, id);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				exh.setExpenseId(rs.getInt(1));
				exh.setAmount(rs.getDouble(2));
				exh.setCategoryName(rs.getString(3));
				exh.setExpenseDate(rs.getString(4));
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return exh;
	}

}
