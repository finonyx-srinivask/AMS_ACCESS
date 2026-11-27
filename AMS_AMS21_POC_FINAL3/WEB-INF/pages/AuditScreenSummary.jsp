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
<!-- <script type="text/javascript" src="//code.jquery.com/ui/1.10.4/jquery-ui.js"></script>
 <link rel="stylesheet" href="//code.jquery.com/ui/1.10.4/themes/smoothness/jquery-ui.css"> -->
 <link rel="stylesheet" href="//code.jquery.com/ui/1.12.1/themes/base/jquery-ui.css"> 
  <script src="https://code.jquery.com/ui/1.12.1/jquery-ui.js"></script>  
 	  	<script type="text/javascript">
 	  	
 	  	 $(document).ready(function(){
 			$('#Search').click(function(){
 				  $("#loaderHidden").fadeTo(200, 1); 
 					document.getElementById('loader').style.display = "block";
 					  $("html").addClass("htmlcss");
 			});
 		 
 			}); 
 	  	
 
 $(function () {

		   	var g=$('#screen_id1').val();
		   	 setTimeout(function(){  document.getElementById("screen_id").value =g; }, 300);
		  
	 });
 
 
 
 
 $(document).ready(function() {
		
		$('#user_id').keypress(function(event) {
			
			var user_id=document.getElementById("user_id").value;
			var screen_id=document.getElementById("screen_id").value;
			
			var txtFrom=document.getElementById("txtFrom").value;
			var txtTo=document.getElementById("txtTo").value;
			
			
			
		    var keycode = (event.keyCode ? event.keyCode : event.which);
		    if (keycode == '13') {
		    	
		    	
		    	
		    	if(user_id=='' && screen_id=='' && txtFrom=='' && txtTo=='')
		    		{
		    
		              $('#Clear').click();
		    		}
		    	else
		    		{
		    		
		    		
		    		document.getElementById("Clear").value="";
		    		
		    		 $('#Search').click();
		    		    return false; //acts as e.preventDefault ie prevent default browser event
		    		
		    	
		    	  
		    		}
		    }
		});
		
	
		
	});  
 
 
 
    </script> 
<style>
table tr th {
padding: 15px;
font-size: 0.85em;
    color: #ffffff;
    text-align:center;
    line-height: 1.42857143;
}
</style>
 <script type="text/javascript">
 $(function () {
	
	 
	  $("#txtFrom").datepicker({
	         numberOfMonths: 2,
	      
	         maxDate: 0,
	         onSelect: function (selected) { 
	             var dt = new Date(selected);
	             dt.setDate(dt.getDate());
	             $("#txtTo").datepicker("option", "minDate", dt);
	         }
	     
	     });
	     $("#txtTo").datepicker({
	         numberOfMonths: 2,
	        
	         maxDate: 0,
	         onSelect: function (selected) {
	             var dt = new Date(selected);
	             dt.setDate(dt.getDate() );
	             $("#txtFrom").datepicker("option", "maxDate", dt);
	         }
	     });
	   
 });
 
    </script>
</head>
<body>
<div id="wrapper">
     <!-- Navigation -->
      
      
      <jsp:include page="/WEB-INF/pages/head.jsp"/>
      
      
      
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
<form class="form-horizontal" method="post" action="AuditScreen_search">
<nav class="navbar-static-top screenhead"  >
     <br>
<h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff" >&nbsp;Audit Summary</h3>
</nav>
 <br>
<input type="hidden" class="form-control" id="screen_id1"  name="screen_id1" value="${screen_id}">
<br>
<br>
<br>
 <!-- text fields div starts here -->
 <div class="TopSpacechangepwd">
 <div id ="loaderHidden">
<div id ="loader" class="spinner">
  <div class="bounce1"></div>
  <div class="bounce2"></div>
  <div class="bounce3"></div>
</div>
</div> 
 
 <div class="form-group ">

      <label class="control-label col-sm-2" for="pwd">User ID</label>
      <div class="col-sm-3">          
        <input type="text" class="form-control" id="user_id" onkeyup="this.value = this.value.toUpperCase();" name="user_id" value="${usersid}">
      </div>
          <div class="col-sm-1">   
      </div>
      <label class="control-label col-sm-2" for="pwd" >Screen Name</label>
      <div  class="col-sm-3" >
       <select class="form-control" id="screen_id" name="screen_id" >
          <option value="">Select the Screen Name</option>
          <c:forEach items="${lists}" var="screen">
           <option value="${screen.screen_Id}">${screen.screen_name}</option>
      </c:forEach>
      </select>
      </div>
      
       </div>
   <div class="form-group ">
      <label class="control-label col-sm-2" for="pwd">Start Date</label>
      <div class="col-sm-3">          
    <input  class="form-control" type="text"   id="txtFrom"  readonly name="start_date" value="${start_date}" >
      </div>
          <div class="col-sm-1">   
      </div>
      <label class="control-label col-sm-2" for="pwd" >End Date</label>
      <div  class="col-sm-3" >
            <input  class="form-control" type="text"   id="txtTo"  readonly name="end_Date" value="${end_date}" >

      </div>
     
       </div>
    <div class="row text-center form-group"> 
    <br>   <br>
    <button id="Clear" type = "Submit"  name="action" value="Clear" class = "btn btn-primary"  style="padding-left:29px;padding-right:29px;">Clear</button>
  <button  class="btn btn-primary" id="Search" type="submit" name="action" value="Search" style="padding-left:29px;padding-right:29px;"> Search</button>
      </div>
 <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
<jsp:include page="/WEB-INF/views/includes/bodyforAuditScreenSummary.jsp"/>
<div class="row text-center form-group"> 
<button class="btn btn-primary"  type="submit" name="action" value="Download" style="width:13%;">Download</button>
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
	    	     	$("a.OthersApplicationAudit").addClass('active'); 
	    	    		
	});

	</script>
	
	
</body>
</html>
