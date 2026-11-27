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
		  
	    	// alert("password not matching");
	    	 document.getElementById("errormessage").style.display = "block";
	    	 document.getElementById("reply_success").style.display = "none";
	    	 document.getElementById("reply_error").style.display = "none";
	    	 
	      	validationSucceded = false;
	      return false;
	    }
	  if(validationSucceded)
		  
		  {
		 // alert("password is matching");
		  
		  return true;
		  }
}




</script>
</head>
<body>
<div id="wrapper">
     <!-- Navigation -->
           <jsp:include page="/WEB-INF/pages/head.jsp"/>
             <!-- Navigation -->
        <div id="page-wrapper">
        <%--  <div class = "container-fluid">
         <div class="row" >
             <nav class="navbar-static-top user_login"  style="margin-left:0px;margin-right:0px;">
             <div style="padding-left:3px;padding-right:3px;">
            <p  href="#"> Welcome ${username}<span style="float:right;">Last Login:${last_logging}</span></p>
            </div>
            </nav>
       </div>
       </div> --%>
        <div class="graphs">
   <!--main page code starts here -->
    

<div class="container-fluid">
<input type="hidden" id="cr" name="cr"  value="${CR}">
    <form class="form-horizontal" id="changepassword-form" action="change_password" method="post" onsubmit="return passwordChange();">
      <nav class="navbar-static-top screenhead"  >
     <br>
       <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Change Password</h3>
            <div class="row ">
  <div class="btn-group col-sm-12">
                  <button type="submit" id="bth-submit" class="btn btn-primary" value="Save" name="action" style="margin-left:5px;">Save</button>
                 </div>
            </div>
       </nav>

       
<br><br>
<br><br><br><br><br>
<div class="TopSpacechangepwd">
   
 <div id="feedback">
         <span id="reply_success" style="color:green;display:block;">${success}</span>
            <span id="reply_error" style="color:red;display:block;">${error}</span></div>
            
           <div class="row form-group " >
                <label class="control-label col-sm-2 ">Old Password</label>
                <div class="col-sm-2"><div class="tooltip1">
                    <input type="password" class="form-control" id="old_password" name="old_password" required/>
               <%--  <span class="tooltiptext1" style = "color:black;">password should contain atleast ${MIN_NO_OF_CAPS_ALPHA} Upper case , ${MIN_NO_OF_SMALL_ALPHA} Lower case , ${MIN_NO_OF_NUMERIC}  numeric, ${MIN_NO_OF_SPL_CHAR} special character +and minimum length should be ${PASSWORD_LENGTH}</span> --%>
                 </div>
                </div>
            </div>
            
            <div class="form-group ">
                <label class="control-label col-sm-2 ">New Password</label>
                <div class="col-sm-2"><div class="tooltip1">
                    <input type="password" class="form-control" id="new_password" name="new_password" required/>
        <span class="tooltiptext1" style = "color:black;">password should contain atleast ${MIN_NO_OF_CAPS_ALPHA} Upper case , ${MIN_NO_OF_SMALL_ALPHA} Lower case , ${MIN_NO_OF_NUMERIC}  numeric, ${MIN_NO_OF_SPL_CHAR} special character +and minimum length should be ${PASSWORD_LENGTH}</span></div>
                </div>
            </div>
            
            <div class="form-group ">
                <label class="control-label col-sm-2 ">Confirm Password</label>
                <div class="col-sm-2">
                <div class="tooltip1">
                    <input type="password" class="form-control" id="confirm_password" name="confirm_password" required/>
               <span class="tooltiptext1" style = "color:black;">password should contain atleast ${MIN_NO_OF_CAPS_ALPHA} Upper case , ${MIN_NO_OF_SMALL_ALPHA} Lower case , ${MIN_NO_OF_NUMERIC}  numeric, ${MIN_NO_OF_SPL_CHAR} special character +and minimum length should be ${PASSWORD_LENGTH}</span> </div>
                </div><br><br><span id="errormessage" style="color:red;display:none;">Passwords not matching</span> 
            </div>
            

         
           </div>
        </form>

   

</div>
   
      <!--main page code ends here -->
		</div>
       </div>
      <!-- /#page-wrapper -->
   </div> 
    <!-- /#wrapper -->
    <!-- Bootstrap Core JavaScript -->
    <script src="js/bootstrap.min.js"></script>
	    	    <script type="text/javascript">
$(document).ready(function(){
	$("#side-menu").metisMenu({
	    	    		   activeClass: 'active'
		 });
	    	    	
	    	     	$("a.Others").addClass('active'); 
	    	     	$("a.OthersChangePassword").addClass('active'); 
	    	    		
	});

	</script>
	
	
</body>
</html>
