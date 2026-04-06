package expenseTracker.model;

public class ExpenseHistory {
	private int expenseId;
	private double amount;
	private String categoryName;
	private String expenseDate;

	public ExpenseHistory() {}
	public ExpenseHistory(double amount, String categoryName, String expenseDate) {
		this.amount = amount;
		this.categoryName = categoryName;
		this.expenseDate = expenseDate;
	}

	public int getExpenseId() {
		return expenseId;
	}
	public void setExpenseId(int expenseId) {
		this.expenseId=expenseId;
	}
	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public String getExpenseDate() {
		return expenseDate;
	}

	public void setExpenseDate(String expenseDate) {
		this.expenseDate = expenseDate;
	}

}
