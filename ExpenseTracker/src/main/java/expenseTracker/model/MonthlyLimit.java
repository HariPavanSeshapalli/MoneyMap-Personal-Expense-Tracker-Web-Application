package expenseTracker.model;

public class MonthlyLimit {
	private int limitId;
	private int userId;
	private int month;
	private int year;
	private double limitAmount;

	public int getLimitId() {
		return limitId;
	}

	public void setLimitId(int limitId) {
		this.limitId = limitId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getMonth() {
		return month;
	}

	public void setMonth(int month) {
		this.month = month;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public double getLimitAmount() {
		return limitAmount;
	}

	public void setLimitAmount(double limitAmount) {
		this.limitAmount = limitAmount;
	}

	public MonthlyLimit() {
	}

	public MonthlyLimit(int limitId, int userId, int month, int year, double limitAmount) {
		this.limitId = limitId;
		this.userId = userId;
		this.month = month;
		this.year = year;
		this.limitAmount = limitAmount;
	}
}
