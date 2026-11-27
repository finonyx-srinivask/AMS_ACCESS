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
 
$(document).ready(function() {
	
	
 
$('.language').click(function(e){
	
	var val = $(this).closest('tr').find('.language').val();

	
	 document.getElementById("property_name").value=val;
	

	$("#backhidden2").fadeOut(200);
	document.getElementById('abcde').style.display = "none";
	
	});
});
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
//alert("hai");
  	var f4=$('#RECORD_STAT1').val();//RECORD_STAT
  //	alert(f4);
  	if(f4!=""){
   	 setTimeout(function(){  document.getElementById("record_Stat").value =f4; }, 600);
  	}
});
 
	
$(function () {
	//alert("hai");
	  	var f6=$('#property_name1').val();//property_name
	  //	alert(f6);
	  	if(f6!=""){
	   	 setTimeout(function(){  document.getElementById("property_name").value =f6; }, 600);
	  	}
	}); 
$(function () {

  	var f5=$('#AUTH_STAT1').val();//AUTH_STAT 
  //	alert(f5);
   	 setTimeout(function(){  document.getElementById("auth_stat").value =f5; }, 600);
}); 


$(function () {

    $.post('property.web', {
    	
    }, function(response) {
    	
    var select = $('#property_name');
    
    select.find('option').remove();
      $('<option>').val("").text("Select the Poperty Name").appendTo(select);
      
	 
   $.each(response, function(index, value) {
	  
    	  $('<option>').val(value).text(value).appendTo(select);
    	  
  });
    });
	    
	   
 });
 
function div_close2()
{
	$("#backhidden2").fadeOut(200);
	document.getElementById('abcde').style.display = "none";
	return true;
}

function div_show1()
{
	
	$("#backhidden2").fadeTo(200, 1);
	document.getElementById('abcde').style.display = "block";
	
	return true;
}

function myFunction2() {
    var x = document.getElementById("property_name");
    x.value ="";
}

$(document).ready(function() {
$('#Search_button').click(function(){
	
		var num1=document.getElementById('Src_Cust_Name').value;	
		
		   $.post('SearchLang.web', {      
			 search_lang:num1 
	       }, function(response) {
	        	 var select = $('#lang_table');
	    	   select.find('td').remove();
	    	   if(response=="")
	    		   {
	    		   
	    		   document.getElementById('load_table').style.display = "none";
	    		   document.getElementById('lang_table').style.display = "none";
	    		   document.getElementById('error').style.display = "block";
	               document.getElementById('mapped9').value ="No Data Available";
	    		  
	    		   }
	    	  
		       response.forEach(function(data) {
		    	  
		    	   document.getElementById('load_table').style.display = "none";
		    	   document.getElementById('lang_table').style.display = "block";
		    	   document.getElementById('error').style.display = "none";
		    	   
				   var new_row=
					
				  
					"<table><tr><td><input class='language' name='' type='text'  value='"+data+"' style='padding-left:5px;width:100%' readonly></td></tr></table>";
					
					$("#lang_table").append(new_row);
				    
					
		    	   });
	    		  
		       });
		
	 }); 
	 
	 
$('#lang_table').on( 'click', '.language', function ( user ) {
		 
	var val = $(this).closest('tr').find('.language').val();

	
	 document.getElementById("property_name").value=val;
	

	$("#backhidden2").fadeOut(200);
	document.getElementById('abcde').style.display = "none";
	});
	 
	 
	 
});


 $(document).ready(function() {
	
	
	
	$('#property_name').keypress(function(event) {
		
		var p_name=document.getElementById("property_name").value;
		
		var auth_stat=document.getElementById("auth_stat").value;
		var record_Stat=document.getElementById("record_Stat").value;
		
	
	    var keycode = (event.keyCode ? event.keyCode : event.which);
	    if (keycode == '13') {
	    	
	    	
	    	if(p_name=='' && auth_stat=='' && record_Stat=='')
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
 
  
<style type="text/css">
table tr th {
padding: 15px;
font-size: 0.85em;
    color: #ffffff;
    text-align:center;
    line-height: 1.42857143;
}
		


.wrap {
	width: 100%;
}

.wrap table {
	width: 100%;
	table-layout: fixed;
}
/*  table tr td {
	padding: 1px;
	border: 1px solid #eee; */
/* 	width: 100px; */
	/* word-wrap: break-word;
	align : left;
}  */
.inner_table {
	min-width:100%;
	height: 205px;
	 overflow-y: auto; 
	 overflow-x:scroll;
}
 .inner_table table tr td {
    padding-left: 2px;
	/* border: 1px solid black; */
	word-wrap: break-word;
	text-align : left;
} 
</style>
</head>
<body>
<div id="wrapper">
     <!-- Navigation -->
           <jsp:include page="/WEB-INF/pages/head.jsp"/>
             <!-- Navigation -->
        <div id="page-wrapper">
     <%--     <div class = "container-fluid">
   <div class="row" >
             <nav class="navbar-static-top user_login"  style="margin-left:0px;margin-right:0px;">
             <div style="padding-left:3px;padding-right:3px;">
            <p  href="#"> Welcome ${username}<span style="float:right;">Last Login:${last_logging}</span></p>
            </div>
            </nav>
       </div>
       </div> --%>
        <div class="graphs">
   <!--main page code starts here  TRANSACTION_DATE-->
 <input type="hidden" id="date" name="from" value="${date}">
     <input type="hidden" id="AUTH_STAT1" name="AUTH_STAT1" value="${AUTH_STAT}">
      <input type="hidden" id="RECORD_STAT1" name="RECORD_STAT1" value="${RECORD_STAT}">
   <input type="hidden" id="property_name1" name="property_name1" value="${property}">
   
  

<div class="container-fluid">
<form  action="propert_list_search_as" method="post" class="form-horizontal">
	  <nav class="navbar-static-top screenhead"  >
     <br>
<h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff;">&nbsp;Parameter Summary</h3> 
</nav>
<br><br><br><br>
 <div class="TopSpacechangepwd">
 <div id ="loaderHidden">
<div id ="loader" class="spinner">
  <div class="bounce1"></div>
  <div class="bounce2"></div>
  <div class="bounce3"></div>
</div>
</div>
      <div class=" form-group ">
         <label class=" control-label col-sm-2 col-xs-12 ">Parameter Name<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-3" >
<input type="text" class="form-control"  name="property_name"  id="property_name" value="${property_name}" onkeyup="this.value = this.value.toUpperCase();"  onkeypress="return AvoidSpace(event)" > 
  </div>
        
        <div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;">
<img onclick="div_show1()" src="images/Lov.gif" class="img-rounded" width="22px" alt="Cinque Terre" id="lan" style="padding-top:5px;">
 
    </div> 
        
        
        
 <label class="control-label col-sm-2" for="pwd"  >Auth Status</label>
      <div class="col-sm-3">          
          <select class="form-control" id="auth_stat" name="auth_stat" >
          <option value="">Select the Auth status</option>
       <option value="A">Auth</option>
       <option value="U">UnAuth</option>
      </select>
      </div> 
      </div>
      
<div class="row form-group">
     <label class="control-label col-sm-2" for="pwd">Record Status</label>
    <div  class="col-sm-3" >
      <select class="form-control" id="record_Stat"  name="record_Stat" value=" ${RECORD_STAT}">
        <option value="">Select the Record status</option>
       <option value="O">Open</option>
       <option value="C">Close</option>
      </select>
      </div> 
      
   
      
      
       
      
    </div>
<br/> 

  <div class="row text-center form-group"> 
    <br>   <br>
    <input class="btn btn-primary" type="submit" name="action" value="Clear" id="Clear" style="padding-left:18px;padding-right:18px;"> 
   <input class="btn btn-primary" id="Search" type="submit" name="action" value="Search" style="padding-left:18px;padding-right:18px;">
      </div>


         <div id = "backhidden2">
  <div id="abcde">
 
 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close2()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button> </div>
 <div style="background-color:white;">
 <div class="col-xs-12">
 <div class="col-xs-6">
<div class="form-group" style="text-align:left;margin-bottom: 2px;">
<label class="col-xs-12">Lang Code</label>
</div>
<div class="form-group" style="margin-bottom: 2px;" >
<div class="col-xs-12">
<input type="text" id="Src_Cust_Name" name="Src_Cust_Name"  class="form-control"  onkeyup="this.value = this.value.toUpperCase();"  onkeypress="return AvoidSpace(event)" />
	</div>
	</div>
	</div>
	<div class="col-xs-6">
   <div class="form-group"  style="margin-bottom: -12px;">
     <div class="col-xs-12" style="padding-top:25px;text-align:center;">
	<input type="button" value="Search" id="Search_button"  name="Search_button" class="btn btn-primary" class="form-control"> 
	 </div>
	</div> 
	</div>
	</div>
 
 
<div class="wrap" id="load_table">
    <table class="head"  id="guage" class=" table table-bordered table-responsive" cellspacing="0" border=2>
						
						
					  <tr style="background-color: #2B5979; color: #ffffff;font-size: 12px;text-align: center;">
						  <th style="padding:5px;"><font color='white'>Lang Code</font></th>
						    </tr>
	</table>
	<div class="inner_table" style="background-color:white;" >
	<table>
					<c:forEach var="screen" items="${list3}">
       
						    <tr>
						   <td>
        <input type='text' class='language' value="${screen}" id="code"  style="padding-left:5px;width:100%" readonly/>   
          
          </td>
				</tr>
					
					</c:forEach> 
			</table>
    </div>
    
    </div>
    
    <div class="wrap" id="ajax_table">
    <table class="head"  id="guage" class=" table table-bordered table-responsive" cellspacing="0" border=2>
						
						
					  <tr style="background-color: #2B5979; color: #ffffff;font-size: 12px;text-align: center;">
						  <th style="padding:5px;"><font color='white'>Lang Code</font></th>
						    </tr>
	</table>
	<div class="inner_table" style="background-color:white;" id="lang_table" >
	<table>
					
			</table>
    </div>
    
    <div class="inner_table" style="background-color:white;" id="error"  >
				 <table>
				 <input type="text"  id="mapped9" name="mapped9" style="text-align:center;width:100%;color:red;" readonly />
				 </table>
				 </div>
    
    
    </div>
    
    
    
    
    
    
    </div>
  </div>
  </div>

<br/>
  
 <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
<jsp:include page="/WEB-INF/views/includes/bodyforpropertylist.jsp"/>
   
   	<input type="hidden" class="" id="idAll" name="idAll" >
   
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
      	<!-- <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.2.1/jquery.min.js"></script> -->
    	    <script type="text/javascript">
$(document).ready(function(){
	$("#side-menu").metisMenu({
    				   activeClass: 'active'
		 });
    		 	$("a.Parameters").addClass('active'); 
    			$("a.ParametersSummary").addClass('active'); 
	});
	</script>
</body>
</html>
