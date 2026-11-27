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
function make(e) {
	 $("#loaderHidden").fadeTo(200, 1); 
		document.getElementById('loader').style.display = "block";
		  $("html").addClass("htmlcss");
}



$( function() {

    $( "#Date" ).datepicker({
    numberOfMonths: 2,dateFormat:'dd/mm/yy',
    autoclose: true
  } );

} ); 
$(function () {
	  

   	var g=$('#auth_stat1').val();
   	if(g != "" && g != null)
   		{
   	 setTimeout(function(){  document.getElementById("bno").value =g; }, 600);
   		}
   	
});
$(function () {

	var l=$('#custno').val();
	if(l != "" && l != null)
{
	 setTimeout(function(){  document.getElementById("Date").value =l; }, 600);
}
});

$(function () {

	var k=$('#record').val();
	if(k != "" && k != null)
	{
	 setTimeout(function(){  document.getElementById("bdesc").value =k; }, 600);
	}
});
function AvoidSpace(event) {
    var k = event ? event.which : window.event.keyCode;
    if (k == 32) return false;
}


$(document).ready(function() {
	
	$('#bno').keypress(function(event) {
		
	
		
		var bno=document.getElementById("bno").value;
		var bdesc=document.getElementById("bdesc").value;
		
		var date=document.getElementById("Date").value;
		
		
	    var keycode = (event.keyCode ? event.keyCode : event.which);
	    if (keycode == '13') {
	    	
	    	
	    	
	    	if(bno=='' && bdesc=='' && date=='')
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
	
	$('#bdesc').keypress(function(event) {
		
		
		
		var bdesc=document.getElementById("bdesc").value;
		var bno=document.getElementById("bno").value;
		
		
		var date=document.getElementById("Date").value;
		
	    var keycode = (event.keyCode ? event.keyCode : event.which);
	    if (keycode == '13') {
	    	
	    	
	    	
	    	if(bdesc=='' && bno=='' && date=='')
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
<script type="text/javascript">
 function checkNumberFieldLength(elem){
	 if(elem.value.length>4){
		 elem.value=elem.value.slice(0,4);
	 }
 }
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
    <%--   <div class = "container-fluid">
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
<form class="form-horizontal" method="post" action="Payment_summary">
  <nav class="navbar-static-top screenhead"  >
     <br>
<h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Payment Uploads Summary</h3>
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
 <div class="row form-group">
						
                      <label class="control-label col-sm-2 col-xs-12" >Batch NO<label style="color: red;padding-left:10px;">*</label></label>
                        <div class="col-sm-3 col-xs-10 " >  
                         	 
		                 <input type="number" class="form-control" oninput="checkNumberFieldLength(this);" onkeypress="return event.charCode >= 48 && event.charCode <= 57" id="bno" name="bno"  >
		                 
		                 
	              
	               </div>
	                <label class="control-label col-sm-2 col-xs-12" >Batch Desc</label>
                        <div class="col-sm-3 col-xs-10 " >  
                         	 
		                 <input type="text" class="form-control" id="bdesc" name="bdesc" >
	              
	               </div>
	</div>
    <div class="row form-group">
						
                      
	                <label class="control-label col-sm-2 col-xs-12" >Date</label>
                        <div class="col-sm-3 col-xs-10 " >  
                         	 
		                 <input type="text" class="form-control" id="Date" name="Date" readonly>
	              
	               </div>
	</div>
    
     <div class=" text-center form-group"> 
    <br> 
 <button id="Clear" type = "Submit"  name="action" value="Clear" class = "btn btn-primary"  style="padding-left:29px;padding-right:29px;">Clear</button>
 
  <button  class="btn btn-primary" id="Search" type="submit" name="action" value="Search" style="padding-left:29px;padding-right:29px;" > Search</button>
      </div>
   <input type="hidden" name="auth_stat1" id="auth_stat1" value="${bno}">
    <input type="hidden" name="record" id="record" value="${bdesc}">
      <input type="hidden" name="custno" id="custno" value="${Date}">
 
  <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
 <jsp:include page="/WEB-INF/views/includes/bodyforPaymentSummary.jsp"/> 

</div>
</form>
 </div>
 
   
      <!--main page code ends here -->
		</div>
       </div>
      <!-- /#page-wrapper -->
 
    <!-- /#wrapper -->
    <!-- Bootstrap Core JavaScript -->
    <script src="js/bootstrap.min.js"></script>
	    	    <script type="text/javascript">
	    	    $(document).ready(function(){
	    	    	$("#side-menu").metisMenu({
	    	    		    				   activeClass: 'active'
	    	    		 });
	    	    		    			
	    	    		    		 	$("a.paym").addClass('active'); 
	    	    		    		 	$("a.Payment_Details").removeClass('active'); 
	    	    		    			$("a.PaymentSummary").addClass('active'); 
	    	    	});
	</script>
	
	
</body>
</html>
