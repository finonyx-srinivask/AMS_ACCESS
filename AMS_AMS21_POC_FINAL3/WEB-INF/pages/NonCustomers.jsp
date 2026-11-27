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
<!-- Graph JavaScript -->
<script src="js/d3.v3.js"></script>
<script src="js/rickshaw.js"></script>
 <style>	
 
table tr th {
padding: 15px;
font-size: 0.85em;
    color: #ffffff;
    text-align:center;
    line-height: 1.42857143;
}


table{
    width:100%;
    border-collapse: collapse;
}
 
  .wrap {
	min-width: 100%;
/* 	padding-bottom:50px; */
}

.wrap table {
		min-width: 100%;
	table-layout: fixed;
}

 table tr td {
	padding: 1px;
	border: 1px solid #eee;
/* 	width: 100px; */
	word-wrap: break-word;
	align : left;
} 

 .inner_table table tr td {
    padding-left: 2px;
	border: 1px solid black;
	word-wrap: break-word;
	text-align : left;
}  


.inner_table1 table tr td {
    padding-left: 2px;
	border: 1px solid black;
	word-wrap: break-word;
	text-align : center;
} 	
	
.wrap1 table {
	min-width:100% ;
	table-layout: fixed;
}

.inner_table1 {
	min-width:100% ;
	height: 205px;
	overflow-x: scroll;
	overflow-y:auto;
}

 .ui-datepicker{
        margin-top: 265px;
    } 
	
</style>
	<script type="text/javascript">
	
	$(document).ready(function(){
		
		 $(window).keydown(function(event){
			    if(event.keyCode == 13) {	
			      event.preventDefault();
			      return false;
			    }
			  });
		
		 document.getElementById('n').style.display ="none";
		 document.getElementById('q').style.display ="none";
		 document.getElementById('back').style.display ="none";
		 document.getElementById('qy').style.display ="none";
		 document.getElementById('S').style.display ="none";
		 document.getElementById('lov').style.display ="none";
		 document.getElementById('lov1').style.display ="none";
		 document.getElementById('lov2').style.display ="none";
		 
		 
		 document.getElementById("name").value ="";
		 document.getElementById("email").value ="";
		 document.getElementById("mobile").value ="";
		 document.getElementById("remarks").value ="";
		 document.getElementById("address").value ="";
		 //SHREENIDHI 4-10-2019
		 document.getElementById("rm_name").value ="";
		 document.getElementById("rm_mobile").value ="";
		 document.getElementById("next_date").value ="";
		 document.getElementById("rm_email").value ="";
		//SHREENIDHI 4-10-2019
		 
		 $('#RECORD_STAT').attr('disabled',true);
		 
		 
		 $('#allTextBox').find('input, text').attr('disabled',true);
		
		 document.getElementById("address").disabled =true;
	
		 var a1 = document.getElementById("cr").value;
		 var a2= document.getElementById("vi").value;
			 if(a1=="CR")
			 {
	    		 document.getElementById('n').style.display ="block";
			 }
			 else
    		 {
    		 document.getElementById('n').style.display ="none";
    		 }
			 if(a2=="VI")
				 {
				 document.getElementById('q').style.display ="block";

				 }
			 else
    		 {
				 document.getElementById('q').style.display ="none";
    		 }
			 
				 
			 $("#n").click(function(){
					
			 //to clear label values
			  document.getElementById("sl").innerHTML = "";
			  document.getElementById("el").innerHTML = "";
					
					$('#allTextBox').find('input, textarea').attr('disabled',false);
				  document.getElementById('qy').style.display ="none";
				   document.getElementById('back').style.display ="block";
		
				   
				   document.getElementById('q').style.display ="none";
					document.getElementById('n').style.display ="none";
					
					   document.getElementById('S').style.display ="block";
				
					 	
					
			  });	 
							    	      
			 $("#q").click(function(){
				 
			  //to clear label values
			   document.getElementById("sl").innerHTML = "";
			   document.getElementById("el").innerHTML = "";
				 $('#allTextBox').find('input, text').attr('disabled',false);
				 
				 document.getElementById("name").readOnly = true;
				 document.getElementById("email").readOnly = true;
				 document.getElementById("mobile").readOnly = true;
				 document.getElementById("remarks").readOnly = true;
				 document.getElementById('lov').style.display ="block";
				 document.getElementById('lov1').style.display ="block";
				 document.getElementById('lov2').style.display ="block";
				 
				 document.getElementById('qy').style.display ="block";
				   document.getElementById('back').style.display ="block";
			
				   document.getElementById('q').style.display ="none";
					document.getElementById('n').style.display ="none";
			
	
					   document.getElementById('S').style.display ="none";
					   
					   document.getElementById("rm_name").disabled =true;
						 document.getElementById("rm_mobile").disabled =true;
						 document.getElementById("next_date").disabled =true;
						 document.getElementById("rm_email").disabled =true;
				 
				 
			 });
								  		
								  		
							
						  		
				    
				    
				   
			   
    });    
	
	 $(function() {		
		
		 $('form').submit(function(e) {
			 
			 $("#loaderHidden").fadeTo(200, 1); 
	    		document.getElementById('loader').style.display = "block";
			 
			 
		 });
		 
		 
		 
		 
	 });
	 
	 
	

	
function div_show() {
	
	$("#backhidden1").fadeTo(200, 1);
	document.getElementById('abcdefghij').style.display = "block";
	$("html").addClass("htmlcss");
	return true;

	}
	
function div_close1()
{
	$("#backhidden1").fadeOut(200);
	document.getElementById('abcdefghij').style.display = "none";
	 $("html").removeClass("htmlcss");
	return true;
}
function div_show2() {
	
	$("#backhidden2").fadeTo(200, 1);
	document.getElementById('abcdefghij2').style.display = "block";
	$("html").addClass("htmlcss");
	return true;

	}
	
function div_close2()
{
	$("#backhidden2").fadeOut(200);
	document.getElementById('abcdefghij2').style.display = "none";
	 $("html").removeClass("htmlcss");
	return true;
}
function div_show3() {
	
	$("#backhidden3").fadeTo(200, 1);
	document.getElementById('abcdefghij3').style.display = "block";
	$("html").addClass("htmlcss");
	return true;

	}
	
function div_close3()
{
	$("#backhidden3").fadeOut(200);
	document.getElementById('abcdefghij3').style.display = "none";
	 $("html").removeClass("htmlcss");
	return true;
}

$( function() {

    $( "#next_date" ).datepicker({
    numberOfMonths: 2,dateFormat:'dd/mm/yy',
    autoclose: true
  } );
    
    

} ); 


function MakerEither()
{
	
 
 var custname=document.getElementById("name").value ;
 var custemail=document.getElementById("email").value ;
 var custmobile=document.getElementById("mobile").value ;

 

 
 if (custname!='' && custemail!='' && custmobile!='') {
	
	 $.post('custnoid.web', {
		 custname:custname,
		 custemail:custemail,
		 custmobile:custmobile
		 
	 },function(response) {
		
	    	if(response!=0){
	    		
		    		
		    		window.location="noncustomerfetch?id="+response;
		    		$("#loaderHidden").fadeTo(200, 1); 
		    		document.getElementById('loader').style.display = "block";
		    	}
		    	
	    	
	    		
	   	
				});
	
 }
 
 else{
		
		alert("Please pick any of the Customer Name,Email,Mobile No");
	}
}


$(function() {
	$('.CustNo1').click(function(e){
		
		var val = $(this).closest('tr').find('.CustNo1').val();
		 document.getElementById("name").value=val;
		
		 var val1 = $(this).closest('tr').find('.CustNo2').val();
		 document.getElementById("mobile2").value=val1;
		 
		 document.getElementById('lov2').style.display = "none";
		 document.getElementById("mobile").value=val1;
		
		 document.getElementById('lov1').style.display = "none";
		
		$("#backhidden1").fadeOut(200);
		document.getElementById('abcdefghij').style.display = "none";
		 $("html").removeClass("htmlcss");
		$.post('custemail.web', {
			val:val,
			val1:val1
			 
		 },function(response) {
			 
			 
			 document.getElementById("email").value=response;
		});
});
	
	 
	
});
 $(function() {
	$('.CustNo2').click(function(e){
		
		var val = $(this).closest('tr').find('.CustNo1').val();
		 document.getElementById("name").value=val;
		 
		 var val1 = $(this).closest('tr').find('.CustNo2').val();
		 document.getElementById("mobile2").value=val1;
		 
		 document.getElementById('lov2').style.display = "none";
		 document.getElementById("mobile").value=val1;
		 
		 document.getElementById('lov1').style.display = "none";
		 
		$("#backhidden1").fadeOut(200);
		document.getElementById('abcdefghij').style.display = "none";
		
		$.post('custemail.web', {
			val:val,
			val1:val1
			 
		 },function(response) {
			 
			 alert("email"+response)
			 document.getElementById("email").value=response;
			    });
		
		
		
		});
}); 

$(function() {
	$('.custemail').click(function(e){
	
		
		var val = $(this).closest('tr').find('.custemail').val();
		 document.getElementById("email").value=val;
		
		 document.getElementById('lov').style.display = "none";
		document.getElementById('lov2').style.display = "none";
		$("#backhidden2").fadeOut(200);
		document.getElementById('abcdefghij2').style.display = "none";
		$("html").removeClass("htmlcss");
		
		$.post('custmobile.web', {
			val:val
			
			 
		 },function(response) {
			 
			 
			 
			  document.getElementById("mobile").value=Number(response);
		});
		
		
		$.post('custname.web', {
			val:val
			
			 
		 },function(response) {
			 
			 
			 document.getElementById("name").value=response;
});
		
		
		
		});
});


$(function() {
	$('.custmobile').click(function(e){
		
		var val3 = $(this).closest('tr').find('.custmobile').val();
		 document.getElementById("mobile").value=val3;
		
		 document.getElementById('lov').style.display = "none";
		 document.getElementById('lov1').style.display = "none";
		
		$("#backhidden3").fadeOut(200);
		document.getElementById('abcdefghij3').style.display = "none";
		  $("html").removeClass("htmlcss");
		$.post('custname.web', {
			val3:val3
			
			 
		 },function(response) {
			 
			 
			 document.getElementById("name").value=response;
		});
		
		
		$.post('custemail.web', {
			val3:val3
			
			 
		 },function(response) {
			 
			 
			 document.getElementById("email").value=response;
});
		
		
		});
});




function AvoidSpace(event) {
    var k = event ? event.which : window.event.keyCode;
    if (k == 32) return false;
}


</script>
</head>
<body>
<div id="wrapper">
     <!-- Navigation -->
           <jsp:include page="/WEB-INF/pages/head.jsp"/>
             <!-- Navigation -->
        <div id="page-wrapper">
       <%--   <div class = "container-fluid">
         <div class="row">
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
		<form  method="POST" action="noncustomerSave" class="form-horizontal" >
		
		
		
   <nav class="navbar-static-top screenhead"  >
     <br>
 <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Prospects Details</h3>

  <div class="row">
  <div class="btn-group col-xs-12">
  
  <button type="button"  id="back"   name="back"   onclick="location.href='noncustomers'"  class="btn btn-primary" >Cancel</button>
  
 <button type="button"  id="n"  name="action"  class="btn btn-primary" style="border-radius:5px;">New</button>


 <button type="button"  id="q"  name="action" class="btn btn-primary"  style="margin-left:5px;border-radius:5px;">Enter Query</button>
 
 <input type="submit"  id="S"  onsubmit="greeter()"  name="action" class="btn btn-primary" value="Save" style="margin-left:5px;border-radius:5px;"/> 

  
   <input type="button"  id="qy"    name="action" class="btn btn-primary" value="Execute Query" onclick="return MakerEither();" style="margin-left:5px;border-radius:5px;" />
 <label style="color:green;padding-top:7px;font-size:16px;" class="control-label" id="sl">&nbsp;${save}</label>
 <label style="color:red;padding-top:7px;font-size:16px;" class="control-label" id="el">&nbsp;${error}</label>
   
    </div>

    
    
    </div>         
</nav> 
 <br><br><br>
<br><br><br>
<div class="TopSpace">
<div id ="loaderHidden">
<div id ="loader" class="spinner">
  <div class="bounce1"></div>
  <div class="bounce2"></div>
  <div class="bounce3"></div>
</div>
</div>





  <div id="allTextBox" >
 
 <div class="form-group">
  <label class="control-label col-sm-2 col-xs-12" >Prospect ID<label style="color: red;padding-left:3px;"></label></label>
<div class="col-sm-3 col-xs-10">
<input type="text" class="form-control"  name="custno"  id="custno" readonly  />
</div>
 <div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;"> 
    </div>  

   <label class="control-label  col-sm-2 col-xs-12" >Prospect Name<label style="color: red;padding-left:3px;">*</label></label>
       <div class="col-sm-3 col-xs-10" >
     <input type="text" class="form-control"  name="name"  id="name"  value="${name}" required onkeyup="this.value = this.value.toUpperCase();">
</div>
<div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;">
<img onclick="div_show()" src="images/LOV.png" class="img-rounded" width="22px" alt="Cinque Terre"  id="lov" style="padding-top:5px;"> 
    </div> 
</div>
<div class="form-group">
 
 
 <label class="control-label col-sm-2 col-xs-12" for="maturity_date" >
 Email<label style="color: red;padding-left:3px;">*</label>
</label>

   <div class="col-sm-3 col-xs-10">
     <input type="email" class="form-control"  name="email"  id="email"  value="${email}" required onkeypress="return AvoidSpace(event);"  >
      </div>
      <div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;">
<img onclick="div_show2()" src="images/LOV.png" class="img-rounded" width="22px" alt="Cinque Terre"  id="lov1" style="padding-top:5px;"> 
    </div> 
       
    
 
      <label class="control-label  col-sm-2 col-xs-12 " for="maturity_date"  >
 Mobile NO<label style="color: red;padding-left:3px;">*</label>
 </label>
 
       <div class="col-sm-3 col-xs-10" >
     <input type="number" class="form-control" onkeypress="return event.charCode >= 48 && event.charCode <= 57"  name="mobile"  id="mobile"  value="${mobile}" required   >
     </div>
     <div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;">
<img onclick="div_show3()" src="images/LOV.png" class="img-rounded" width="22px" alt="Cinque Terre"  id="lov2" style="padding-top:5px;"> 
    </div> 
     
     </div>
    
     
     
   <div class="form-group">
 
 <label class=" control-label col-sm-2 col-xs-12" for="maturity_date"   >
Remarks</label>

    <div class="col-sm-3 col-xs-10">
     <input type="text" class="form-control"  name="remarks"  id="remarks"  value="${remark}">
      </div>
      
   
    <div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;"> 
    </div>
    
    
    <c:choose>
    <c:when test="${status=='C'}">
      <!-- <div class="form-group"> -->
  <label class="control-label col-sm-2 col-xs-12" >Record Status </label>

    <div class="col-sm-3 col-xs-10" >
  <select class="form-control" name="RECORD_STAT" id="RECORD_STAT">
  <option value="O" >Open</option>
<option value="C" selected>Close</option>

</select>
  </div>
    
 <!-- </div> -->
 
        <br />
    </c:when>
      <c:when test="${status=='O'}">
      <!-- <div class="form-group"> -->
  <label class=" control-label col-sm-2 col-xs-12"  >Record Status </label>

    <div class="col-sm-3 col-xs-10" >
  <select class="form-control" name="RECORD_STAT" id="RECORD_STAT">
  <option value="O" selected >Open</option>
<option value="C" >Close</option>

</select>
  </div>
    
 <!-- </div> -->
 
        <br />
    </c:when>    
    <c:otherwise>
       <!-- <div class="form-group"> -->
  <label class=" control-label  col-sm-2 col-xs-12">Record Status </label>

    <div class="col-sm-3 col-xs-10" >
  <select class="form-control" name="RECORD_STAT" id="RECORD_STAT">
  <option value="O" selected >Open</option>
<option value="C" >Close</option>

</select>
  </div>
    
 <!-- </div> -->
        <br />
    </c:otherwise>
</c:choose> 
   
 </div>   
 
 <div class="form-group">
  <label class=" control-label col-sm-2 col-xs-12" for="maturity_date"   >
Address<label style="color: red;padding-left:3px;">*</label></label>

    <div class="col-sm-3 col-xs-10">
     <textarea   type="text"  class="form-control"  id="address" name="address" value="${address}" required></textarea>
      </div>
 </div>
    
    
<br><br>


  <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Relationship Manager Details</h3>
  
  <div class="form-group">
 <label class="control-label col-sm-2 col-xs-12" for="maturity_date" >
Relationship Manager<label style="color: red;padding-left:3px;">*</label>
</label>

   <div class="col-sm-3 col-xs-10">
     <input type="text" class="form-control"  name="rm_name"  id="rm_name"  value="${rmname}" required onkeyup="this.value = this.value.toUpperCase();"  >
      </div> 
   <div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;"> 
    </div>  
        <label class="control-label  col-sm-2 col-xs-12 " for="maturity_date"  >
 Mobile NO<label style="color: red;padding-left:3px;">*</label>
 </label>
 
       <div class="col-sm-3 col-xs-10" >
     <input type="number" class="form-control" onkeypress="return event.charCode >= 48 && event.charCode <= 57"  name="rm_mobile"  id="rm_mobile"  value="${rmmobile}" required   >
     </div>
   </div>
  <div class="form-group">
        <label class="control-label  col-sm-2 col-xs-12 " for="maturity_date"  >
 Next Contact Date<label style="color: red;padding-left:3px;"></label>
 </label>
 
  <div class="col-sm-3 col-xs-10">
     <input type="text" class="form-control"  name="next_date"  id="next_date"  value="${rmnd}" onkeypress="return false" autocomplete="false" >
      </div> 
     
     
  <div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;"> 
    </div>  
        <label class="control-label  col-sm-2 col-xs-12 " for="maturity_date"  >
 RM-Email<label style="color: red;padding-left:3px;">*</label>
 </label>
 
        <div class="col-sm-3 col-xs-10">
     <input type="email" class="form-control"  name="rm_email"  id="rm_email"  value="${rmemail}" required onkeypress="return AvoidSpace(event);"  >
      </div> 
    
    </div>
      





 <div id = "backhidden1">
 <div id="abcdefghij" >
  <div style="background-color:white;">
  <button type="button"  id="close1" onclick="div_close1()"  name="action" class="btn btn-primary"  value="close" style="background-color:#2B5979;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button>
<div class="wrap1">
    <table class="head1" class=" table table-bordered table-responsive" cellspacing="0" border=2>
						
						
					  <tr>
						  <th style="text-align:center;background-color:#2B5979;color:#ffffff;padding:5px;">Name</th>
						  <th style="text-align:center;background-color:#2B5979;color:#ffffff;padding:5px;">Mobile</th>
						    </tr>
					</table>
        <div class="inner_table1">		 
			
 <table>
   <c:choose>
 <c:when test="${not empty CustName}"> 
					 	 <c:forEach var="screen" items="${CustName}">
       
						    <tr >
						   <td style="text-align:center;">
        <input type='text' class='CustNo1' value="${screen.name}" id="CustNo1" style="padding-left:5px;width:100%;" readonly/>   
          
          </td>
          <td style="text-align:center;">
        <input type='text' class='CustNo2' value="${screen.mobile}" id="CustNo2" style="padding-left:5px;width:100%;" readonly/>   
          
          </td>		  
				</tr>
					
					</c:forEach>
			</c:when>
			 <c:when test="${empty CustName}"> 
			<input type='text' class='nodata' value="No Data Available" id="nodata" style="padding-left:5px;width:100%;text-align:center;color:red;" readonly/>
			
			</c:when>
			</c:choose>
			 </table>
			 </div> 
			 
			 </div>
			 </div>
  </div>
 
    </div>
    
    <div id = "backhidden2">
 <div id="abcdefghij2" >
  <div style="background-color:white;">
  <button type="button"  id="close1" onclick="div_close2()"  name="action" class="btn btn-primary"  value="close" style="background-color:#2B5979;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button>
<div class="wrap1">
    <table class="head1" class=" table table-bordered table-responsive" cellspacing="0" border=2>
						
						
					  <tr>
						  <th style="text-align:center;background-color:#2B5979;color:#ffffff;padding:5px;">Prospect Email</th>
					
						    </tr>
					</table>
        <div class="inner_table1">		 
			
 <table>
   <c:choose>
 <c:when test="${not empty CustEmail}"> 
					 	 <c:forEach var="screen" items="${CustEmail}">
       
						    <tr >
						   <td style="text-align:center;">
        <input type='text' class='custemail' value="${screen}" id="custemail" style="padding-left:5px;width:100%;" readonly/>   
          
          </td>		  
				</tr>
					
					</c:forEach>
			</c:when>
			 <c:when test="${empty CustEmail}"> 
			<input type='text' class='nodata' value="No Data Available" id="nodata" style="padding-left:5px;width:100%;text-align:center;color:red;" readonly/>
			
			</c:when>
			</c:choose>
			 </table>
			 </div> 
			 
			 </div>
			 </div>
  </div>
 
    </div>
  
  <div id = "backhidden3">
  <div id="abcdefghij3" >
  <div style="background-color:white;">
  <button type="button"  id="close1" onclick="div_close3()"  name="action" class="btn btn-primary"  value="close" style="background-color:#2B5979;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button>
<div class="wrap1">
    <table class="head1" class=" table table-bordered table-responsive" cellspacing="0" border=2>
						
						
					  <tr>
						  <th style="text-align:center;background-color:#2B5979;color:#ffffff;padding:5px;">Prospect Mobile No</th>
					
						    </tr>
					</table>
        <div class="inner_table1">		 
			
 <table>
   <c:choose>
 <c:when test="${not empty CustMobile}"> 
					 	 <c:forEach var="screen" items="${CustMobile}">
       
						    <tr >
						   <td style="text-align:center;">
        <input type='text' class='custmobile' value="${screen}" id="custmobile" style="padding-left:5px;width:100%;" readonly/>   
          
          </td>		  
				</tr>
					
					</c:forEach>
			</c:when>
			 <c:when test="${empty CustMobile}"> 
			<input type='text' class='nodata' value="No Data Available" id="nodata" style="padding-left:5px;width:100%;text-align:center;color:red;" readonly/>
			
			</c:when>
			</c:choose>
			 </table>
			 </div> 
			 
			 </div>
			 </div>
  </div>
 
    </div>
    
  
  
  
  
  
  <input type="hidden" id="autoclick" name="autoclick"  value="${LOV}">
 <input type="hidden" class="form-control"  name="fetch"  id="fetch"  value="${fetch}">
  <input type="hidden" class="form-control"  name="map"  id="map"  value="${map}">
    <input type="hidden" class="form-control"  name="size"  id="size"  value="${size}">
     <input type="hidden" class="form-control"  name="modify1"  id="modify1">
        <input type="hidden" id="mod" name="mod"  value="${mode}">
      <input type="hidden" id="version" name="version" value="${version}">
       <input type="hidden" id="once_auth" name="once_auth"  value="${once_auth}">
        <input type="hidden" id="auth_stat" name="auth_stat" value="${auth_stat}" >
<input type="hidden" class="form-control"  name="authorize1"  id="authorize1" value="${authorize1}"> 
    <input type="hidden" id="Blur" name="Blur"  value="${Blur}">
     <input type="hidden" id="BlurPreviour" name="BlurPreviour"  value="${BlurPreviour}">
       <input type="hidden" name="summary" id="summary" value="${summary}">
         <input type="hidden" id="okdelete11" name="okdelete11"  value="${okdelete}">
            <input type="hidden" id="All" name="All"  value="${All}">
             <input type="hidden" class="form-control"  name="delete"  id="delete" value="${delete}"> 
             
               
             
               <input type="hidden" id="chk11" name="chk11" />
               <input type="hidden" id="chk12" name="chk12" />
              <input type="hidden" id="promoid" name="promoid"  value="${promoid}" />
                  <input type="hidden" id="originalid" name="originalid"  value="${originalid}" />
                    <input type="hidden" id="auth_stat2" name="auth_stat2"  value="${auth_stat2}" />
              
            <input type="hidden" id="acctype" name="acctype"  value="${accountclass}"/>
               
               <input type="hidden" id="grou" name="grou"   value="${group1}"/>
 <input type="hidden" id="a" name="a"  value="${AT}">
   <input type="hidden" id="c" name="c"  value="${CP1}">
   <input type="hidden" id="cr" name="cr"  value="${CR}">
   <input type="hidden" id="up" name="up"  value="${UP}">
   <input type="hidden" id="de" name="de"  value="${DE}">
   <input type="hidden" id="vi" name="vi"  value="${VI}">
	<input type="hidden" id="mobile2" name="mobile2">
             
    </div>  
    </div>         
 </form> 
  
 </div>

  </div>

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
	    	    	
	    	     	$("a.NonCustomers").addClass('active'); 
	    	    	$("a.NonCustomersDetails").addClass('active'); 
	    	    		});
	    	    		</script>
	
	
</body>
</html>
