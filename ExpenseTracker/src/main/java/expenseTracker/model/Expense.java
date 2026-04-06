package expenseTracker.model;


public class Expense {

		private int expenseId;
	    private int userId;
	    private int categoryId;
	    private double amount;
	    private String expenseDate;
	    
	    
	    public Expense() {
	    }

	    public Expense(int expenseId, int userId, int categoryId, double amount, String expenseDate) {
	        this.expenseId = expenseId;
	        this.userId = userId;
	        this.categoryId = categoryId;
	        this.amount = amount;
	        this.expenseDate = expenseDate;
	    }
	    
	    public int getExpenseId() {
			return expenseId;
		}

		public void setExpenseId(int expenseId) {
			this.expenseId = expenseId;
		}

		public int getUserId() {
			return userId;
		}

		public void setUserId(int userId) {
			this.userId = userId;
		}

		public int getCategoryId() {
			return categoryId;
		}

		public void setCategoryId(int categoryId) {
			this.categoryId = categoryId;
		}

		public double getAmount() {
			return amount;
		}

		public void setAmount(double amount) {
			this.amount = amount;
		}

		public String getExpenseDate() {
			return expenseDate;
		}

		public void setExpenseDate(String expenseDate) {
			this.expenseDate = expenseDate;
		}

		

	   
}
