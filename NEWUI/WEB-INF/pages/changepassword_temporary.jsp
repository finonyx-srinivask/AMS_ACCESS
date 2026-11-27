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

	<script src="../js/settings.js"></script>
	
	

	<!-- END SETTINGS -->
	
	<script type="text/javascript">

$(document).ready(function() {
	  $(window).keydown(function(event){
	    if(event.keyCode == 13) {
	      event.preventDefault();
	      return false;
	    }
	  });
	});
$(document).ready(function(){
	 
	 var p5 = document.getElementById("cr").value;
	/*  if(p5==1){
		 document.getElementById('bth-submit').style.display ="none";
		 
	   } 
	   else{
		   document.getElementById('bth-submit').style.display ="block";
	   }  */
});
function passwordChange(){
	var validationSucceded = true;
	var oldpassword=document.getElementById("old_password").value;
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
    min-width: 200px;
    background-color:white;
    color: #fff;
    text-align: center;
    border-radius: 6px;
    padding: 5px 0;
    position: absolute;
    z-index: 1;
   top:0%;  
left:60%;
     margin-left:65px; 
    opacity: 0;
    transition: opacity 1s;
     font-style: italic;
}

.tooltip1 .tooltiptext1::after {
    content: "";
    position: absolute;
    top:0%;  
left:60%;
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
							 <h1>Welcome To Alert Management System</h1>
							
						</div>

						<div class="card">
							<div class="card-body">
						
								<div class="m-sm-4">
								
								<div class="text-center mt-4">
								
									<h2>Change Password</h2>
									
									<span id="reply_success" style="color:green;display:block;">${success}</span>
            <span id="reply_error" style="color:red;display:block;">${error}</span>
            <span id="errormessage" style="color:red;display:none;">Password not matching</span>
       <input type="hidden" id="cr" name="cr"  value="${CR}">
									 <form action="changepassword_temporary" method="post" onsubmit="return passwordChange();">
										<div class="form-group">
											 <div class="tooltip1">
										<input type="password" class="form-control form-control-lg" placeholder="Old Password" id="old_password" name="old_password" required/>
										</div>
										</div>
										<div class="form-group">
											 <div class="tooltip1">
											<input type="password" class="form-control form-control-lg" placeholder="New Password"  id="new_password" name="new_password" required/>
              <span class="tooltiptext1" style = "color:black;">password should contain atleast ${MIN_NO_OF_CAPS_ALPHA} Upper case , ${MIN_NO_OF_SMALL_ALPHA} Lower case , ${MIN_NO_OF_NUMERIC}  numeric, ${MIN_NO_OF_SPL_CHAR} special character +and minimum length should be ${PASSWORD_LENGTH}</span> 
											</div>
										</div>
										<div class="form-group">
											 <div class="tooltip1">
											 <input type="password" class="form-control form-control-lg" placeholder="Confirm Password" id="confirm_password" name="confirm_password" required/>
               <span class="tooltiptext1" style = "color:black;">password should contain atleast ${MIN_NO_OF_CAPS_ALPHA} Upper case , ${MIN_NO_OF_SMALL_ALPHA} Lower case , ${MIN_NO_OF_NUMERIC}  numeric, ${MIN_NO_OF_SPL_CHAR} special character +and minimum length should be ${PASSWORD_LENGTH}</span>
											</div>
										</div>
										
									
											
											 <input type="submit" id="bth-submit"   class="btn btn-primary btn-lg" value="Save" >
									
										
									</form>
									
									</div>
									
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