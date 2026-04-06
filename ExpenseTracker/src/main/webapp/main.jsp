<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.*,expenseTracker.model.ExpenseHistory,expenseTracker.dao.ExpenseTracker,expenseTracker.dao.*,expenseTracker.model.User" %>
<%
ExpenseTrackerSRS dao=new ExpenseTracker();
// int uId=(int) session.getAttribute("userId");
Integer uId = (Integer) session.getAttribute("userId");

if (uId != null) {
    int userId = uId;
}
List<ExpenseHistory> list= dao.GetHistory(uId);
User u=new User();
%>
<!DOCTYPE html>
<html>

<head>

	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	
	<title>Expense Dashboard</title>
	
	<link rel="stylesheet" href="main.css">
	
	<link
		href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
		rel="stylesheet">
		<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

</head>

<body>

	<nav class="navbar navbar-dark bg-primary">
		<div class="container-fluid">
			<span class="navbar-brand mb-0 h1"> Expense Tracker <img
				src="./img/wallet.png" width="35">
			</span>
			
			 <span class="text-white h4 ">
    	        <%
    				String username = (String) session.getAttribute("name");
				%>
				 <%= username %><span >
				<button class="btn  dropdown-toggle" type="button" data-bs-toggle="dropdown"> <img src="./img/profile.png" width="35"> </button> 
				<ul class="dropdown-menu dropdown-menu-end myoption">
<!-- 				    <li><a class="dropdown-item " href="#"> Profile</a></li> -->
				    <li><a class="dropdown-item " href="LogoutController">Logout</a></li>
				</ul>
				</span> 
    	    </span>
		</div>
	</nav>

	<div class="container mt-4">
		<div class="row">
			<div class="col-lg-4 col-md-5 col-sm-12">
				<div class="card shadow">
					<div class="card-body">
						<h5 class="card-title">Add Expense</h5>
						<form name="" method="post" action="MainController">
							<div class="mb-3">
								<label class="form-label"  >Amount</label> <input type="number"
									name="amount" class="form-control" placeholder="Enter amount">
							</div>
							<div class="mb-3">
 								<label class="form-label" >Transaction</label>
								<br>
								<select name="transactionType">
									<option>Food </option>
									<option>Rent </option>
									<option>Transport </option>
									<option>Shopping</option>
									<option>Bills</option>
									<option>Entertainment</option>
									<option>Health</option>
									<option>Other </option>
								</select>
							</div>
							<div class="mb-3">
								<label class="form-label" >Date</label> <input type="date"
									name="date" class="form-control">
							</div>
							<button class="btn btn-primary w-100">Add Expense</button>
						</form>
					</div>
				</div>
			</div>
			<div class="col-lg-8 col-md-7 col-sm-12 mt-sm-4">
				<div class="card shadow">
					<div class="card-body">
						<h4 class="card-title"><b>Expense History</b></h4>
						<table class="table table-striped">
							<thead>
								<tr>
									<th>Amount</th>
									<th>Transaction</th>
									<th>Date</th>
									<th colspan="2" style="text-align:center;">Action</th>
								</tr>
							</thead>
							<tbody>
							<% double total=0; %>
							<% for(ExpenseHistory e:list){ %>
							<% total+=e.getAmount(); %>
								<tr>

									<td><%= e.getAmount() %></td>
									<td><%= e.getCategoryName() %></td>
									<td><%= e.getExpenseDate() %></td>
									<td>
										<a href="update.jsp?id=<%= e.getExpenseId() %>"><button class="btn btn-success "> Edit</button></a>
									</td>
									<td>
										<a href="DeleteExpenseController?id=<%= e.getExpenseId() %>"><button class="btn btn-danger "> Delete</button></a>
									</td>
								</tr>
							<% } %>
								<tr>
									<td colspan=5>Total: <%= total %> </td>
								</tr>
							</tbody>
						</table>
					</div>
				</div>
			</div>
		</div>
	</div>
</body>
</html>