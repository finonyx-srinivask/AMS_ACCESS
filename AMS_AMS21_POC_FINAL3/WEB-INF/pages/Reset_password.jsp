<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="javax.servlet.http.HttpSession"%>
<%
if(session.getAttribute("user_id")==null)
{
	response.sendRedirect("login.jsp");
}
 %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title>Alert Management System</title>
<link rel="icon" href="images/logo.png" type="image/png" size="16x16">
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<meta name="keywords" content="Finonyx" />
<script type="application/x-javascript">
	 addEventListener("load", function() { setTimeout(hideURLbar, 0); }, false); function hideURLbar(){ window.scrollTo(0,1); } 
</script>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css">
 <!-- Bootstrap Core CSS -->
<link href="css/bootstrap.min.css" rel='stylesheet' type='text/css' />
<!-- Custom CSS -->
<link href="css/style.css" rel='stylesheet' type='text/css' />
<!-- Graph CSS -->
<link href="css/lines.css" rel='stylesheet' type='text/css' />
<!-- jQuery -->
<script src="js/jquery.min.js"></script>
<!----webfonts--->
<link href='http://fonts.googleapis.com/css?family=Roboto:400,100,300,500,700,900' rel='stylesheet' type='text/css'>
<!---//webfonts--->  
<!-- Nav CSS -->
<link href="css/custom.css" rel="stylesheet">
<!-- Metis Menu Plugin JavaScript -->
<script src="js/metisMenu.min.js"></script>
<script src="js/custom.js"></script>
<!-- Graph JavaScript -->
<script src="js/d3.v3.js"></script>
<script src="js/rickshaw.js"></script>
</head>
<script type="text/javascript">

function passwordChange(){
	var validationSucceded = true;
	 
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
<body>
   <h1>Welcome To Alert Management System</h1>

	<div class="w3layoutscontaineragileits">
	<h2>Reset Password</h2>
	<span id="reply_success" style="color:green;display:block;">${success}</span>
            <span id="reply_error" style="color:red;display:block;">${error}</span>
            <span id="errormessage" style="color:red;display:none;">Password not matching</span>
        <form class="form-horizontal"  action="reset_password1" method="get" onsubmit="return passwordChange();">
            
            
            <div class="form-group form-group-lg ">
                
                <div class="col-sm-6">
                    <input type="password" class="form-control" placeholder=" Password"  id="new_password" name="new_password" required/>
                </div>
            </div>
            
            <div class="form-group form-group-lg ">
               
                <div class="col-sm-6">
                    <input type="password" class="form-control" placeholder="Confirm Password" id="confirm_password" name="confirm_password" required/>
                </div>
            </div>
            

            <div class="form-group">
                <div class="col-sm-offset-2 col-sm-10">
                    <input type="submit" id="bth-submit"   class="btn btn-primary btn-lg" value="Save" >
                    
                </div>
            </div>
            
        </form>   
   </div> 
	

	 <div class="w3footeragile">
		<p> &copy; 2018  All Rights Reserved | Designed by <a href="finonyx.com" target="_blank">Finonyx</a></p>
	</div>

	<script type="text/javascript" src="js/jquery-2.1.4.min.js"></script>
</body>
</html>