<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
 <%@ page import="expenseTracker.model.ExpenseHistory,expenseTracker.dao.*" %>
 <% int id;
 	String s= request.getParameter("id");
 %>
 <%
 id=Integer.parseInt(s);
 ExpenseTrackerSRS ex=new ExpenseTracker();
 ExpenseHistory exh=ex.GetUserDetailsById(id);
 %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Expense</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
     <div class="row">
   		<div class="col-md-3"></div>
   		<div class="col-md-6">
   			<div class="card shadow">
        <div class="card-header bg-primary text-white">
            <h4>Edit Expense</h4>
        </div>

        <div class="card-body">
            <form action="EditExpenseController" method="post">

                <!-- Hidden ID -->
                <input type="hidden" name="id" value="<%= exh.getExpenseId()%>">
				
                <!-- Amount -->
                <div class="mb-3">
                    <label class="form-label">Amount</label>
                    <input type="number" name="amount" class="form-control"
                           value="<%= exh.getAmount()%>" required>
                </div>

                <!-- Date -->
                <div class="mb-3">
                    <label class="form-label">Date</label>
                    <input type="date" name="date" class="form-control"
                           value="<%= exh.getExpenseDate()%>" required>
                </div>

                <!-- Category -->
                <div class="mb-3">
                    <label class="form-label">Category</label>
                	  <select name="transactionType" class="form-control">
					    <option <%= "Food".equals(exh.getCategoryName()) ? "selected" : "" %>>Food</option>
					    <option <%= "Rent".equals(exh.getCategoryName()) ? "selected" : "" %>>Rent</option>
					    <option <%= "Transport".equals(exh.getCategoryName()) ? "selected" : "" %>>Transport</option>
					    <option <%= "Shopping".equals(exh.getCategoryName()) ? "selected" : "" %>>Shopping</option>
					    <option <%= "Bills".equals(exh.getCategoryName()) ? "selected" : "" %>>Bills</option>
				    	<option <%= "Entertainment".equals(exh.getCategoryName()) ? "selected" : "" %>>Entertainment</option>
					    <option <%= "Health".equals(exh.getCategoryName()) ? "selected" : "" %>>Health</option>
					    <option <%= "Other".equals(exh.getCategoryName()) ? "selected" : "" %>>Other</option>
					</select>
                </div>

                <!-- Submit -->
                <button type="submit" class="btn btn-primary w-100">
                    Update Expense
                </button>

            </form>
        </div>
    </div>
   		</div>
   		<div class="col-md-3"></div>
   </div>
</div>

</body>
</html>

