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
	
	function passwordChange(){

		
		var newpassword=document.getElementById("new_password").value;
		
		var confirmpassword=document.getElementById("confirm_password").value;
		
		  if (newpassword !=confirmpassword) {
			  document.getElementById("new_password").value="";
			  document.getElementById("confirm_password").value="";
		    	 alert("Password Not Matching");
		    	 document.getElementById("errormessage").style.display = "block";
		    	 document.getElementById("reply_success").style.display = "none";
		    	 document.getElementById("reply_error").style.display = "none";
		    	 
		      //	validationSucceded = false;
		      return false;
		    }
		  else{
			  
			  return true;
			  }
		 
	}

	
	</script>
	<style>
	
	.tooltip1 {
    position: relative;
    display: inline-block;
   
}

.tooltip1 .tooltiptext1 {
    visibility: hidden;
    width: 300px;
    background-color:white;
    color: #fff;
    text-align: center;
    border-radius: 6px;
    padding: 5px 0;
    position: absolute;
    z-index: 1;
    bottom: 125%;
    left: 50%;
    margin-left: -60px;
    opacity: 0;
    transition: opacity 1s;
     font-style: italic;
}

.tooltip1 .tooltiptext1::after {
    content: "";
    position: absolute;
    top: 100%;
    left: 50%;
    margin-left: -5px;
    border-width: 5px;
    border-style: solid;
    border-color: #555 transparent transparent transparent;
}

.tooltip1:hover .tooltiptext1 {
    visibility: visible;
    opacity: 1;
}
	</style>
	
	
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
										<h2>Change Password</h2>
									</div>
									 <form action="forgotten_password_temporary" method="post" onsubmit="return passwordChange();">
									 <input type="hidden" name="userid" value="${userid}"/>
                                    
                                    <div class="text-center mt-3">
										<div class="tooltip1">
										 <input type="password" class="form-control" placeholder="New Password"  id="new_password" name="new_password" required/>
										  <span class="tooltiptext1" style = "color:black;">password should contain atleast ${MIN_NO_OF_CAPS_ALPHA} Upper case , ${MIN_NO_OF_SMALL_ALPHA} Lower case , ${MIN_NO_OF_NUMERIC}  numeric, ${MIN_NO_OF_SPL_CHAR} special character +and minimum length should be ${PASSWORD_LENGTH}</span> 
										</div>
										<br>
										<br>
										<div class="tooltip1">
										  <input type="password" class="form-control" placeholder="Confirm Password" id="confirm_password" name="confirm_password" required/>
										  <span class="tooltiptext1" style = "color:black;">password should contain atleast ${MIN_NO_OF_CAPS_ALPHA} Upper case , ${MIN_NO_OF_SMALL_ALPHA} Lower case , ${MIN_NO_OF_NUMERIC}  numeric, ${MIN_NO_OF_SPL_CHAR} special character +and minimum length should be ${PASSWORD_LENGTH}</span> 
										</div>
										</div>
										
										<div class="text-center mt-3">
											  <input type="submit" id="bth-submit"   class="btn btn-primary btn-lg" value="Save" >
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