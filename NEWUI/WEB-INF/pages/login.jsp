<%@ page language="java" contentType="text/html; charset=utf-8"
	pageEncoding="utf-8"%>
	 <%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="org.springframework.validation.ObjectError"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="javax.servlet.http.HttpSession"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>

<head>
	<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
	<meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
	<meta name="description" content="Responsive Bootstrap 4 Admin &amp; Dashboard Template">
	<meta name="author" content="Bootlab">

	<title>Alert Management System</title>
	<link rel="icon" href="../images/logo.png" type="image/png" size="16x16">
	 <link rel="shortcut icon" type="image/png" href="../images/Tlogo.png"/> 
	<link href="../css/modern.css" rel="stylesheet">
	<script src="https://ajax.googleapis.com/ajax/libs/jquery/1.6.2/jquery.min.js"></script>

	<!-- PICK ONE OF THE STYLES BELOW -->
	<!-- <link href="css/modern.css" rel="stylesheet"> -->
	<!-- <link href="css/classic.css" rel="stylesheet"> -->
	<!-- <link href="css/dark.css" rel="stylesheet"> -->
	<!-- <link href="css/light.css" rel="stylesheet"> -->

	<!-- BEGIN SETTINGS -->
	<!-- You can remove this after picking a style -->
	<style>
		body {
			opacity: 0;
		}
	</style>
	<script src="../js/settings.js"></script>
	<!-- END SETTINGS -->
	<script type="text/javascript">
	$(document).ready(function(){
		
		 $("#userpassword").keyup(function(){

				var pass = document.getElementById('userpassword').value;
				 $.get('userpasswordED', {
					 pass:pass
			       }, function(response) {
			    	   //alert(response);
			    	   document.getElementById("pass").value =  response;
				       });
			});
		
	});
	
	function MyFunction()
	{
		document.getElementById("er").innerHTML = "";
	 	var pass = document.getElementById("pass").value;
	/* alert(pass); */
		if(pass != "")
			{
			 document.getElementById("userpassword").value = pass;
			 return true;
			}
		else{
			return false;
		}

		}

	
	</script>
	
	
	
</head>
<!-- SET YOUR THEME -->

<body class="theme-blue">
	<div class="splash active">
		<div class="splash-icon"></div>
	</div>

	<main class="main h-100 w-100">
		<div class="container h-100">
			<div class="row h-100">
				<div class="col-sm-10 col-md-8 col-lg-6 mx-auto d-table h-100">
					<div class="d-table-cell align-middle">

						<div class="text-center mt-4">
							<h1 class="h2">Welcome To  Alert Management System</h1>
							<p class="lead">
								Login in to your account to continue
							</p>
						</div>

						<div class="card">
							<div class="card-body">
							<h4 id="er" style="text-align:center">${error}</h4>
								<div class="m-sm-4">
									<div class="text-center">
										<img src="../images/avatar.png" alt="Linda Miller" class="img-fluid rounded-circle" width="132" height="132" />
									</div>
									<form method="post" action="login" >
										<div class="form-group">
											<label>USER ID</label>
										<input class="form-control form-control-lg" type="text" id = "userid" Name="userid" placeholder="Enter your user id" required="true" onkeyup="this.value = this.value.toUpperCase();" />
										</div>
										<div class="form-group">
											<label>Password</label>
											<input  class="form-control form-control-lg"type="password" id  = "userpassword"   Name="userpassword" placeholder="Enter your password"   required="true" />
											
										</div>
										
										<div class="text-center mt-3">
											 <!-- <button type="submit" class="btn btn-lg btn-primary">LOGIN</button> -->
											  <input class="btn btn-lg btn-primary" id="login" type="submit" value="LOGIN" onclick="return MyFunction();">
										</div>
										
										<c:choose>
			<c:when test="${LOGIN != 'SSO'}">
			 <div class="text-center mt-3">
			 <a href="forgotten_password_userid">Forgot Password ?</a>
		       </div> 
			</c:when>
			 </c:choose>
           <input type="hidden" id = "pass"   Name="pass"  required="true" value=""/>
										
									</form>
								</div>
							</div>
							
						</div>
						<div class="text-center mt-3">
		<p> &copy; 2020  All Rights Reserved | Designed by <a href="http://www.finonyx.com" target="http://www.finonyx.com">Finonyx</a> v 2.2.0</p>
	</div>

					</div>
				</div>
			</div>
		</div>
		
	</main>

	
	<script src="../js/app.js"></script>

</body>

</html>