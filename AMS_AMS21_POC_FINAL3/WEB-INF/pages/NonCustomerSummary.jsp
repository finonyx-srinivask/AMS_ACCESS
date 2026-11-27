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

		 	var h=$('#auth').val();
		   	 setTimeout(function(){  document.getElementById("AUTH_STAT").value =h; }, 600);
		   	 
		   	 
		   	var s=$('#status').val();
		   	 setTimeout(function(){  document.getElementById("RECORD_STAT").value =s; }, 600);
	 });
 
 
 
 function AvoidSpace(event) {
	    var k = event ? event.which : window.event.keyCode;
	    if (k == 32) return false;
	}
 
 
 $(document).ready(function() {
		
		$('#custno').keypress(function(event) {
			
			var custno=document.getElementById("custno").value;
			var name=document.getElementById("name").value;
			var mobile=document.getElementById("mobile").value;
			var email=document.getElementById("email").value;
			var rm_name=document.getElementById("rm_name").value;
			var AUTH_STAT=document.getElementById("AUTH_STAT").value;
			var RECORD_STAT=document.getElementById("RECORD_STAT").value;
			
			
		    var keycode = (event.keyCode ? event.keyCode : event.which);
		    if (keycode == '13') {
		    	
		    	
		    	
		    	if(custno=='' && name=='' && mobile=='' && email=='' && rm_name=='' && AUTH_STAT=='' && RECORD_STAT=='')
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
		
		
$('#name').keypress(function(event) {
	
	
	var name=document.getElementById("name").value;		
	var custno=document.getElementById("custno").value;
    var mobile=document.getElementById("mobile").value;
	var email=document.getElementById("email").value;
	var rm_name=document.getElementById("rm_name").value;
	
	var AUTH_STAT=document.getElementById("AUTH_STAT").value;
	var RECORD_STAT=document.getElementById("RECORD_STAT").value;
			
			
			
			
		    var keycode = (event.keyCode ? event.keyCode : event.which);
		    if (keycode == '13') {
		    	
		    	
		    	
		    	if(name=='' && custno=='' && mobile=='' && email=='' && rm_name=='' && AUTH_STAT=='' && RECORD_STAT=='')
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
		
		
		
$('#mobile').keypress(function(event) {
	
	
	var name=document.getElementById("name").value;		
	var custno=document.getElementById("custno").value;
    var mobile=document.getElementById("mobile").value;
	var email=document.getElementById("email").value;
	var rm_name=document.getElementById("rm_name").value;
	
	var AUTH_STAT=document.getElementById("AUTH_STAT").value;
	var RECORD_STAT=document.getElementById("RECORD_STAT").value;
			
			
			
			
		    var keycode = (event.keyCode ? event.keyCode : event.which);
		    if (keycode == '13') {
		    	
		    	
		    	
		    	if(name=='' && custno=='' && mobile=='' && email=='' && rm_name=='' && AUTH_STAT=='' && RECORD_STAT=='')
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
		
$('#email').keypress(function(event) {
	
	
	var name=document.getElementById("name").value;		
	var custno=document.getElementById("custno").value;
    var mobile=document.getElementById("mobile").value;
	var email=document.getElementById("email").value;
	var rm_name=document.getElementById("rm_name").value;
	
	var AUTH_STAT=document.getElementById("AUTH_STAT").value;
	var RECORD_STAT=document.getElementById("RECORD_STAT").value;
			
			
			
			
		    var keycode = (event.keyCode ? event.keyCode : event.which);
		    if (keycode == '13') {
		    	
		    	
		    	
		    	if(name=='' && custno=='' && mobile=='' && email=='' && rm_name=='' && AUTH_STAT=='' && RECORD_STAT=='')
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
		
$('#rm_name').keypress(function(event) {
	
	
	var name=document.getElementById("name").value;		
	var custno=document.getElementById("custno").value;
    var mobile=document.getElementById("mobile").value;
	var email=document.getElementById("email").value;
	var rm_name=document.getElementById("rm_name").value;
	
	var AUTH_STAT=document.getElementById("AUTH_STAT").value;
	var RECORD_STAT=document.getElementById("RECORD_STAT").value;
			
			
			
			
		    var keycode = (event.keyCode ? event.keyCode : event.which);
		    if (keycode == '13') {
		    	
		    	
		    	
		    	if(name=='' && custno=='' && mobile=='' && email=='' && rm_name=='' && AUTH_STAT=='' && RECORD_STAT=='')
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
         <div class="row">
             <nav class="navbar-static-top user_login"  >
             <div >
            <p  href="#"> Welcome ${username}<span style="float:right;">Last Login Date Is:${last_logging}</span></p>
            </div>
            </nav>
             <div style="border-bottom:3px solid black;margin:5px;"><p> Welcome ${user_id}<span style="float:right">Last Login Date Is :${last_logging}</span></p></div>
       </div>
       </div> --%>
        <div class="graphs">
   <!--main page code starts here -->
   
  <div class="container-fluid">
<form class="form-horizontal" method="post" action="noncustomerview">
  <nav class="navbar-static-top screenhead"  >
     <br>
      <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Prospects Summary</h3>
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
      <label class="control-label col-sm-2" for="pwd">Prospect ID</label>
      <div class="col-sm-3">          
        <input type="text" class="form-control" id="custno" onkeyup="this.value = this.value.toUpperCase();" name="custno" value="${custno}" onkeypress="return AvoidSpace(event);"  >
      </div>
        <div class="col-sm-1">   
      </div>
       <label class="control-label col-sm-2" for="pwd">Prospect Name</label>
      <div class="col-sm-3">          
        <input type="text" class="form-control" id="name"  name="name" value="${name}" onkeyup="this.value = this.value.toUpperCase();">
      </div>
      
    </div>
    <div class="form-group">
    <label class="control-label col-sm-2">Auth Stat</label>
      <div  class="col-sm-3">
      <select class="form-control" id="AUTH_STAT" name="AUTH_STAT" >
      <option value="" >Select the Auth Stat</option>
        <option value="A">Auth</option>
          <option value="U">UnAuth</option>
      </select>
      </div>
        <div class="col-sm-1">   
      </div>
      <label class="control-label col-sm-2" for="pwd">Mobile NO</label>
      <div class="col-sm-3">          
        <input type="number" class="form-control" id="mobile"  name="mobile" value="${mobile}">
      </div>
    </div>
     
      <div class="form-group">
      <label class="control-label col-sm-2" for="pwd">Email</label>
      <div class="col-sm-3">          
        <input type="email" class="form-control" id="email"  name="email" value="${email}" onkeypress="return AvoidSpace(event);">
      </div>
      <div class="col-sm-1">   
      </div>
      <label class="control-label col-sm-2" for="pwd">Record Status</label>
      <div  class="col-sm-3" >
      <select class="form-control" id=RECORD_STAT name="RECORD_STAT">
      <option value="">Select the Status</option>
        <option value="O">Open</option>
          <option value="C">Close</option>
      </select>
      </div>
      
      </div>
      
       <div class="form-group">
       
        <label class="control-label col-sm-2 col-xs-12" for="maturity_date" >
Relational Manager  <label style="color: red;padding-left:3px;"></label>
</label>

   <div class="col-sm-3 col-xs-10">
     <input type="text" class="form-control"  name="rm_name"  id="rm_name"  value="${rmname}"  onkeyup="this.value = this.value.toUpperCase();"  >
      </div> 
       
       
       </div>
     
    
    <div class="row text-center form-group"> 
    <br>   
    <button id="Clear" type = "Submit"  name="action" value="Clear" class = "btn btn-primary"  style="padding-left:29px;padding-right:29px;">Clear</button>
  <button id="Search" type = "Submit"  name="action" value="Search" class = "btn btn-primary"  style="padding-left:29px;padding-right:29px;">Search</button>
 <!--  <input  class="btn btn-primary" type="submit" name="action" value="Search" style="padding-left:29px;padding-right:29px;" > --> 
      </div>

 
  <input type="hidden" name="auth" id="auth" value="${auth}">
   <input type="hidden" name="status" id="status" value="${record_status}">
 
 
  <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
<jsp:include page="/WEB-INF/views/includes/bodyforNonCustomerSummary.jsp"/> 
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
	    	    	
	    	     	$("a.NonCustomers").addClass('active'); 
	    	    	$("a.NonCustomersSummary").addClass('active'); 
});
	</script>
	
	
</body>
</html>
