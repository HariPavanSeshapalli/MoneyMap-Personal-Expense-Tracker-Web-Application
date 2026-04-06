<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
		<head>
		
			<meta charset="UTF-8">
			<meta name="viewport" content="width=device-width, initial-scale=1">
			
			<title>Expense Tracker</title>
			
			<link rel="stylesheet" href="login.css">
			
			<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
		
		</head>
		
		<body>
		
			<div class="container-fluid parent">
				<div class="circle"></div>
				<div class="row w-100 align-items-center">
					<div class="col-lg-6 col-md-6 col-sm-12 p-5">
						<h2 class="mb-4">
						Expense Tracker
						<img src="./img/wallet.png" width="40">
						</h2>
						<h4>Hello <img alt="" src="./img/hello.png"  width="40"></h4>
							<form  name="" action="LoginController" method="post">
								<div class="mb-3">
									<label class="form-label">Email</label>
									<input type="email" id="email" name="email" class="form-control shadow-sm" placeholder="Enter Email" required>
								</div>
								<div class="mb-3">
									<label class="form-label">Password</label>
									<input type="password" id="password" name="password" class="form-control shadow-sm" placeholder="Enter Password" required>
								</div>
								<button type="submit"  class="btn btn-primary w-100">Login</button>
								<p>You don't have Account Click <a href="register.jsp" class="link">here</a></p>
							</form>
			    	</div>
				</div>
			</div>
		</body>
</html>