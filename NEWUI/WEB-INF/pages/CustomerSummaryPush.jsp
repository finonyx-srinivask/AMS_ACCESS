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
	
		
		$(function() {		
			
			 $('form').submit(function(e) {
				 
				 $("#loaderHidden").fadeTo(200, 1); 
		    		document.getElementById('loader').style.display = "block";
				 
				 
			 }); 
			 
		 }); 
	
	function make(e) {
		 $("#loaderHidden").fadeTo(200, 1);
			document.getElementById('loader').style.display = "block";
			  $("html").addClass("htmlcss");
	}

 $(function () {

		   	var g=$('#from').val();
		   	 setTimeout(function(){  document.getElementById("RECORD_STAT").value =g; }, 600);

		 	var h=$('#auth').val();
		   	 setTimeout(function(){  document.getElementById("AUTH_STAT").value =h; }, 600);
		  /*  	var k=$('#cust').val();
		   	 setTimeout(function(){  document.getElementById("Customer_Number").value =k; }, 600); */
		   	var l=$('#acc').val();
		   	 setTimeout(function(){  document.getElementById("Account_Number").value =l; }, 600);
	 });



 $(document).ready(function() {

 var g=$('#maker_id').val();
	 
	 $.post('Makerids', {

		}, function(response) {

		var select = $('#Maker');

		select.find('option').remove();

		$('<option>').val("").text("Select").appendTo(select);
		$.each(response, function(index, value) {

		 $('<option>').val(value).text(value).appendTo(select);
		 

		});
	   	 setTimeout(function(){  document.getElementById("Maker").value =g; }, 600);
		});
$('#Account_Number').keypress(function(event) {



			var accno=document.getElementById("Account_Number").value;
			/* var custno=document.getElementById("Customer_Number").value; */

			var RECORD_STAT=document.getElementById("RECORD_STAT").value;
			var AUTH_STAT=document.getElementById("AUTH_STAT").value;


		    var keycode = (event.keyCode ? event.keyCode : event.which);
		    if (keycode == '13') {



		    	if(accno=='' &&  RECORD_STAT=='' && AUTH_STAT=='')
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


 function Mysearch(){
	    var accno = document.getElementById("Account_Number").value;
	    var AUTH_STAT = document.getElementById("AUTH_STAT").value;  
	    var Maker = document.getElementById("Maker").value; 
	    if(AUTH_STAT == 'U')
		{
		 if(Maker == '')
			 {
				alert("Field Created By is mandatory");
		    	return false;
			 }
		return true;
		} 
	 if(accno == '')
		{
		alert("Field Account number is mandatory");
		return false;
		}
	else{
		return true;
	} 
		
	}

    </script>
<style>
.active {
  background-color: black;
  color:white;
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
<form class="form-horizontal" method="post" action="custviewPush">
  <nav class="navbar-static-top screenhead"  >
     <br>
     <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Push Profile Summary</h3>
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
     <%--  <label class="control-label col-sm-2" for="pwd">Customer NO</label>
      <div class="col-sm-3">
        <input type="number" class="form-control" id="Customer_Number"  name="customer_number" value="" onkeypress="return event.charCode >= 48 && event.charCode <= 57" >
      </div> --%>
       
      <label class="control-label col-sm-2" for="pwd" >Account NO</label>
       <div class="col-sm-3">
        <input type="number" class="form-control" id="Account_Number"  name="account_number" value="" onkeypress="return event.charCode >= 48 && event.charCode <= 57">
      </div>
      <div class="col-sm-2">
      </div>
       <label class="control-label col-sm-2" for="pwd" >Auth Status</label>
      <div  class="col-sm-3" >
      <select class="form-control" id="AUTH_STAT" name="auth_stat" >
      <option value="">Select</option>
        <option value="A">Auth</option>
          <option value="U">UnAuth</option>
      </select>
      </div>
    </div>
    <div class="form-group">
      <label class="control-label col-sm-2" for="pwd">Record Status</label>
      <div  class="col-sm-3" >
      <select class="form-control" id=RECORD_STAT name="record_stat">
      <option value="">Select</option>
        <option value="O">Open</option>
          <option value="C">Close</option>
      </select>
      </div>
       <div class="col-sm-2">
      </div>
        <label class="control-label col-sm-2" for="pwd" >Created By</label>
      <div  class="col-sm-3" >
      <select class="form-control" id="Maker" name="Maker" >
     
      </select>
      </div>
    </div>


    <div class="row text-center form-group">
    <br>
    <button type = "Submit"  name="action" value="Clear" id="Clear" class = "btn btn-primary"  style="padding-left:15px;padding-right:15px;">Clear</button>
  <button  class="btn btn-primary" id="Search" type="submit" name="action" value="Search"  style="padding-left:15px;padding-right:15px;" onclick="return Mysearch();"> Search</button>
      </div>
 <input type="hidden" name="from" id="from" value="${status}">

  <input type="hidden" name="auth" id="auth" value="${auth}">
<%--  <input type="hidden" name="cust" id="cust" value="${cust}"> --%>
    <input type="hidden" name="acc" id="acc" value="${acc}">
<input type="hidden" name="maker_id" id="maker_id" value="${maker_id}">
    <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
<jsp:include page="/WEB-INF/views/includes/bodyforCustomerSummaryPush.jsp"/>
  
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
	 	$("a.CustomerPush").addClass('active');
		$("a.CustomerSummaryPush").addClass('active');
		$("a.CustomerSummary").removeClass('active');
		$("#link2").removeClass('in');
		$("#Customer").removeClass('active');
		
	});
	</script>


</body>
</html>
