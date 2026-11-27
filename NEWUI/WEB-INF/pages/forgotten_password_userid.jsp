<%@ page language="java" contentType="text/html; charset=utf-8"
	pageEncoding="utf-8"%>
	<%
if(session.getAttribute("user_id")==null)
{
	response.sendRedirect("login.jsp");
}
 %> 
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>

<head>
	<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
	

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
	  function  myFunction1()
	  {
		  document.getElementById("reply_success").innerHTML = "";
		  document.getElementById("reply_error").innerHTML = "";
		  document.getElementById("errormessage").innerHTML = "";
	     	 document.getElementById("Email").required = true;
	     	 return true;
	  } 
	  function  myFunction()
	  {
	     	// $("#Email").attr("required", false); 
	     	 document.getElementById("Email").required = false;
	     	 return true;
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
							
						</div>

						<div class="card">
							<div class="card-body">
							<span id="reply_success" style="text-align:center;color:green;display:block;">${success}</span>
                            <span id="reply_error" style="text-align:center;color:red;display:block;">${error}</span>
                             <span id="errormessage" style="text-align:center;color:red;display:none;">Password not matching</span>
								<div class="m-sm-4">
									<div class="text-center">
										<h2>Reset Password</h2>
									</div>
									 <form action="forgotten_password" method="post" >
										<div class="form-group">
										 <input type="text" class="form-control" placeholder="USER ID" onkeyup="this.value = this.value.toUpperCase();" id="Email" name="userid" />
										</div>
										
										
										<div class="text-center mt-3">
											  <input type="submit" id="bth-submit" name="submit"  class="btn btn-primary btn-lg" value="Back"  onclick="return myFunction();" >
           
                                              <input type="submit" id="bth-submit" name="submit"  class="btn btn-primary btn-lg" value="Submit" onclick="return myFunction1();" >
										</div>
										
										
										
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