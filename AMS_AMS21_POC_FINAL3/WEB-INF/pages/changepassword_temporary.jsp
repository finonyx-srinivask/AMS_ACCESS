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
<!--  <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">  -->
  <link rel="stylesheet" href="../css/login.css" type="text/css"> 
  <link rel="shortcut icon" type="image/png" href="../images/Tlogo.png"/>
</head>
 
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
	 if(p5==1){
		   $("#bth-submit").show();
	   } 
	   else{
		   $("#bth-submit").hide();
	   } 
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
<body>
   <h1>Welcome To Alert Management System</h1>

	<div class="w3layoutscontaineragileits">
	<h2>Change Password</h2>
	<span id="reply_success" style="color:green;display:block;">${success}</span>
            <span id="reply_error" style="color:red;display:block;">${error}</span>
            <span id="errormessage" style="color:red;display:none;">Password not matching</span>
       <input type="hidden" id="cr" name="cr"  value="${CR}">
        <form class="form-horizontal"  action="changepassword_temporary" method="post" onsubmit="return passwordChange();">
          <div class="tooltip1">
                    <input type="password" class="form-control" placeholder="Old Password" id="old_password" name="old_password" required/>
             <%--  <span class="tooltiptext1" style = "color:black;">password should contain atleast ${MIN_NO_OF_CAPS_ALPHA} Upper case , ${MIN_NO_OF_SMALL_ALPHA} Lower case , ${MIN_NO_OF_NUMERIC}  numeric, ${MIN_NO_OF_SPL_CHAR} special character +and minimum length should be ${PASSWORD_LENGTH}</span> --%>
               </div>  
            <br>
           <div class="tooltip1">
                    <input type="password" class="form-control" placeholder="New Password"  id="new_password" name="new_password" required/>
              <span class="tooltiptext1" style = "color:black;">password should contain atleast ${MIN_NO_OF_CAPS_ALPHA} Upper case , ${MIN_NO_OF_SMALL_ALPHA} Lower case , ${MIN_NO_OF_NUMERIC}  numeric, ${MIN_NO_OF_SPL_CHAR} special character +and minimum length should be ${PASSWORD_LENGTH}</span> 
              </div>  
              <br>
            <div class="tooltip1">
                    <input type="password" class="form-control" placeholder="Confirm Password" id="confirm_password" name="confirm_password" required/>
               <span class="tooltiptext1" style = "color:black;">password should contain atleast ${MIN_NO_OF_CAPS_ALPHA} Upper case , ${MIN_NO_OF_SMALL_ALPHA} Lower case , ${MIN_NO_OF_NUMERIC}  numeric, ${MIN_NO_OF_SPL_CHAR} special character +and minimum length should be ${PASSWORD_LENGTH}</span>
                </div> 
<br>
            <div class="aitssendbuttonw3ls">
                    <input type="submit" id="bth-submit"   class="btn btn-primary btn-lg" value="Save" >
                    
                </div>
           
            
        </form>   
   </div> 
	

	 <div class="w3footeragile">
		<p> &copy; 2018  All Rights Reserved | Designed by <a href="finonyx.com" target="_blank">Finonyx</a></p>
	</div>

	<script type="text/javascript" src="js/jquery-2.1.4.min.js"></script>
</body>
</html>