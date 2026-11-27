<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
<%
if(session.getAttribute("user_id")==null)
{
	response.sendRedirect("login.jsp");
}
 %>    
 
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta http-equiv="Content-Type" content="text/html;">
<title>Alert Management System</title>
<link rel="icon" href="images/logo.png" type="image/png" sizes="16x16">
 <!-- <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css"> -->
  <link rel="stylesheet" href="../css/login.css" type="text/css"> 
  <link rel="shortcut icon" type="image/png" href="../images/Tlogo.png"/>
<script src="js/jquery.min.js"></script>
</head>
 <script language="JavaScript" type="text/javascript">
  function  myFunction1()
 {
    	 ///$("#Email").attr("required", true); 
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
 
<body>

<br><br><br><br>
   <h1>Welcome To Alert Management System</h1>

	<div class="w3layoutscontaineragileits">
	<h2>Reset Password</h2>
	<span id="reply_success" style="color:green;display:block;">${success}</span>
            <span id="reply_error" style="color:red;display:block;">${error}</span>
            <span id="errormessage" style="color:red;display:none;">Password not matching</span>
        <form class="form-horizontal"  action="forgotten_password" method="post" >
            
            
            <div class="form-group form-group-lg ">
                
                <div class="col-sm-6">
                    <input type="text" class="form-control" placeholder="USER ID" onkeyup="this.value = this.value.toUpperCase();" id="Email" name="userid" />
                </div>
            </div>
            
            

            <div class="form-group">
                <div class="col-sm-offset-2 col-sm-10">
                    <input type="submit" id="bth-submit" name="submit"  class="btn btn-primary btn-lg" value="Back"  onclick="return myFunction();" >
           
                    <input type="submit" id="bth-submit" name="submit"  class="btn btn-primary btn-lg" value="Submit" onclick="return myFunction1();" >
                    
                </div>
            </div>
            
        </form>   
   </div> 
	

	 <div class="w3footeragile">
		<p> &copy; 2018  All Rights Reserved | Designed by <a href="finonyx.com" target="_blank">Finonyx</a></p>
	</div>
<br><br><br><br><br><br><br><br><br><br><br>


<script src="js/bootstrap.min.js"></script>

<!-- 	<script type="text/javascript" src="js/jquery-2.1.4.min.js"></script> -->
</body>
</html>