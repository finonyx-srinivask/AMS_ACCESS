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
      
	<script type="text/javascript">
	
	
	$(document).ready(function(){
		$('#Search').click(function(){
			  $("#loaderHidden").fadeTo(200, 1); 
				document.getElementById('loader').style.display = "block";
				  $("html").addClass("htmlcss");
		});
	 
		});
	function make(e) {
		 $("#loaderHidden").fadeTo(200, 1); 
			document.getElementById('loader').style.display = "block";
			  $("html").addClass("htmlcss");
	}
 
 $(function () {

		   	var g=$('#from').val();
		   	 setTimeout(function(){document.getElementById("record_Stat").value =g; }, 600);
		   	 
		 	var h=$('#auth').val();
		   	 setTimeout(function(){document.getElementById("auth_Stat").value =h; }, 600);
	 });
 
 
 
 $(document).ready(function() {
		
		$('#operation').keypress(function(event) {
			
			var evt=document.getElementById("operation").value;
			var des=document.getElementById("description").value;
			
			
			var record_Stat=document.getElementById("record_Stat").value;
	        var auth_Stat=document.getElementById("auth_Stat").value;
			
			
		    var keycode = (event.keyCode ? event.keyCode : event.which);
		    if (keycode == '13') {
		    	
		    	
		    	
		    	if(evt=='' && des=='' && record_Stat=='' && auth_Stat=='')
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
		
		
$('#description').keypress(function(event) {
	
	
			
			var des=document.getElementById("description").value;
			var evt=document.getElementById("operation").value;
			
			var record_Stat=document.getElementById("record_Stat").value;
	        var auth_Stat=document.getElementById("auth_Stat").value;
			
			
		    var keycode = (event.keyCode ? event.keyCode : event.which);
		    if (keycode == '13') {
		    	
		    	
		    	
		    	if(des=='' && evt=='' && record_Stat=='' && auth_Stat=='')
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
</head>
<body>
<div id="wrapper">
     <!-- Navigation -->
           <jsp:include page="/WEB-INF/pages/head.jsp"/>
             <!-- Navigation -->
        <div id="page-wrapper">
      <%--    <div class = "container-fluid">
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
<form class="form-horizontal" method="post" action="messageview">
  <nav class="navbar-static-top screenhead"  >
     <br>
      <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Message Summary</h3>
      </nav>
 <br><br><br><br> 	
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
  <label class="control-label col-sm-2" for="pwd" >Event</label>
       <div class="col-sm-3">          
        <input type="text" class="form-control" id="operation"  name="operation" value="${operation}">
      </div>
       <div class="col-sm-1">   
      </div>
      <label class="control-label col-sm-2" for="pwd" >Description</label>
      <div class="col-sm-3">          
        <input type="text" class="form-control" id="description"  name="description" value="${des}"  >
      </div>
     
    </div>
    <div class="form-group">
      <label class="control-label col-sm-2" for="pwd">Record Status</label>
      <div  class="col-sm-3" >
      <select class="form-control" id=record_Stat name="record_Stat">
      <option value="">Select the Status</option>
        <option value="O">Open</option>
          <option value="C">Close</option>
      </select>
      </div>
       <div class="col-sm-1">   
      </div>
        <label class="control-label col-sm-2" for="pwd" >Auth Status</label>
      <div  class="col-sm-3" >
      <select class="form-control" id="auth_Stat" name="auth_Stat" >
      <option value="">Select the Auth Stat</option>
        <option value="A">Auth</option>
          <option value="U">Unauth</option>
      </select>
      </div>
    </div>
     
    <div class="row text-center form-group"> 
    <br>     
    <button id="Clear" type = "Submit"  name="action" value="Clear" class = "btn btn-primary"  style="padding-left:29px;padding-right:29px;">Clear</button>
  <button  class="btn btn-primary" id="Search" type="submit" name="action" value="Search" style="padding-left:29px;padding-right:29px;"> Search</button>
      </div>
      
 <input type="hidden" name="from" id="from" value="${status}">
 
  <input type="hidden" name="auth" id="auth" value="${auth}">
 
 
  <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
<jsp:include page="/WEB-INF/views/includes/bodyforMessageSummary.jsp"/> 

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
	    			
	    		 	$("a.Message").addClass('active'); 
	    			$("a.MessageSummary").addClass('active'); 
	});
	</script>
	
	
</body>
</html>
