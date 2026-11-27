<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
 <%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="javax.servlet.http.HttpSession"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta http-equiv="Content-Type" content="text/html;">
<title>Alert Management System</title>
<link rel="icon" href="../images/logo.png" type="image/png" sizes="16x16">
<!--  <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">  -->
  <link rel="stylesheet" href="../css/login.css" type="text/css"> 
  <link rel="shortcut icon" type="image/png" href="../images/Tlogo.png"/>
<!-- jQuery -->
<script src="https://ajax.googleapis.com/ajax/libs/jquery/1.6.2/jquery.min.js"></script>
 <script type="text/javascript">
$(document).ready(function(){
	
	$('#login').click(function(){
		var user = document.getElementById('userid').value;
		var pass = document.getElementById('userpassword').value;
		/* alert("user"+user);
		alert("pass"+pass); */
		if(user !='' && pass != '')
			{
			/* alert("hello"); */
		$("#loaderHidden").fadeTo(200, 1); 
		document.getElementById('loader').style.display = "block";
		  $("html").addClass("htmlcss");
			}
		
	});
});
</script>
<style>

</style>
</head>
<body>
<!-- <br><br> -->
   <h1>Welcome To  Alert Management System</h1>

	<div class="w3layoutscontaineragileits">
	<h2>Login here</h2>
	<h4 >${error}</h4>
        <form method="post"   action="login" class="form-horizontal"> 
        <div id ="loaderHidden">
<div id ="loader" class="spinner">
  <div class="bounce1"></div>
  <div class="bounce2"></div>
  <div class="bounce3"></div>
</div>
</div>
			<input type="text" id = "userid" Name="userid" placeholder="USER ID" required="true" onkeyup="this.value = this.value.toUpperCase();" />
			<input type="password" id  = "userpassword"  Name="userpassword" placeholder="Password" required="true"/>
			<div class="aitssendbuttonw3ls">
				<input id="login" type="submit" value="LOGIN">
				 
          </div>
          
			</br>	 	</br>
			 <a style="color:white" href="forgotten_password_userid"  >Forgot Password ?</a> 
           
       </form>   
   </div> 
	

	 <div class="w3footeragile">
		<p> &copy; 2019  All Rights Reserved | Designed by <a href="http://www.finonyx.com" target="http://www.finonyx.com">Finonyx</a> v 2.1.0</p>
	</div>
<br><br><br><br><br>
<script src="js/bootstrap.min.js"></script>   
</body>
</html>