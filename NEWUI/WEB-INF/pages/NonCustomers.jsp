<%@ page language="java" contentType="text/html; charset=utf-8"
	pageEncoding="utf-8"%>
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
<link rel="icon" href="images/logo.png" type="image/png" size="16x16">
	<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />

	<script src="https://ajax.googleapis.com/ajax/libs/jquery/1.6.2/jquery.min.js"></script>
	

	<title>Alert Management System</title>
	
	<link href="css/modern.css" rel="stylesheet">  
	
	<script src="js/settings.js"></script>
 
 <script src="js/app.js"></script> 
	
	
	<!-- Custom CSS -->
 <link href="css/style.css" rel='stylesheet' type='text/css' />
 
 
	
	<!-- END SETTINGS -->
	
	 <style>

/* table tr th {
padding: 15px;
font-size: 0.85em;
    color: #ffffff;
    text-align:center;
    line-height: 1.42857143;
} */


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

/*  table tr td {
	padding: 1px;
	border: 1px solid #eee;
/* 	width: 100px; */
	word-wrap: break-word;
	align : left;
}  */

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

		 $("#backhidden1").hide();
		 $("#backhidden2").hide();
		 $("#backhidden3").hide();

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


		// $('#allTextBox').find('input, text').attr('disabled',true);
		
		$('#name').attr('disabled',true);
		 $('#email').attr('disabled',true);
		 $('#mobile').attr('disabled',true);
		 $('#remarks').attr('disabled',true);
		 
		 $('#rm_name').attr('disabled',true);
		 $('#rm_mobile').attr('disabled',true);
		 $('#next_date').attr('disabled',true);
		 $('#rm_email').attr('disabled',true);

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

					//$('#allTextBox').find('input, textarea').attr('disabled',false);
					
					$('#name').attr('disabled',false);
					 $('#email').attr('disabled',false);
					 $('#mobile').attr('disabled',false);
					 $('#remarks').attr('disabled',false);
					 
					 $('#rm_name').attr('disabled',false);
					 $('#rm_mobile').attr('disabled',false);
					 $('#next_date').attr('disabled',false);
					 $('#rm_email').attr('disabled',false);
					 $('#address').attr('disabled',false);
					
					
					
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

		// document.getElementById('lov2').style.display = "none";
		 document.getElementById("mobile").value=val1;

		// document.getElementById('lov1').style.display = "none";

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

		 //document.getElementById('lov2').style.display = "none";
		 document.getElementById("mobile").value=val1;

		 //document.getElementById('lov1').style.display = "none";

		$("#backhidden1").fadeOut(200);
		document.getElementById('abcdefghij').style.display = "none";

		$.post('custemail.web', {
			val:val,
			val1:val1

		 },function(response) {

			// alert("email"+response)
			 document.getElementById("email").value=response;
			    });



		});
});

$(function() {
	$('.custemail').click(function(e){


		var val = $(this).closest('tr').find('.custemail').val();
		 document.getElementById("email").value=val;

		// document.getElementById('lov').style.display = "none";
		//document.getElementById('lov2').style.display = "none";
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

		// document.getElementById('lov').style.display = "none";
		// document.getElementById('lov1').style.display = "none";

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


function emailvalidation(){
	var user_email=document.getElementById("email").value;
	var mailformat = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
	+ "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";

	  if(!user_email.match(mailformat) && user_email!='')  {
	alert("Please enter a valid Email");
	document.getElementById("email").value="";
	        return false;
	}else{
	return true;
	}
	}

function emailvalidation1(){
	var user_email=document.getElementById("rm_email").value;
	var mailformat = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
	+ "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";

	  if(!user_email.match(mailformat) && user_email!='')  {
	alert("Please enter a valid Email");
	document.getElementById("rm_email").value="";
	        return false;
	}else{
	return true;
	}
	}
</script>	
	
	
</head>

<body>
	<div class="splash active">
		<div class="splash-icon"></div>
	</div>
	

	<div class="wrapper">
		<nav id="sidebar" class="sidebar">
		
	      <a class="sidebar-brand" href="index">
          <svg>
            <use xlink:href="#ion-ios-pulse-strong"></use>
          </svg>
          Finonyx
        </a>
			<div class="sidebar-content">
				<div class="sidebar-user">
					<img src="images/avatar.png" class="img-fluid rounded-circle mb-2" alt="Linda Miller" />
					<div class="font-weight-bold"> Welcome ${username}</div>
					<small>Last Login:${last_logging}</small>
				</div>

				<ul class="sidebar-nav">
					<!-- <li class="sidebar-header">
						Main
					</li> -->
					 <c:choose>
                        <c:when test="${not empty Sidemenulist}">
                        <c:forEach var="screen" items="${Sidemenulist}">
                      <c:if test="${screen.SCREEN_ID == 'CGM' && screen.has_Read_Permission == true}">
					<li class="sidebar-item ">
						<a href="#Charg" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Charge</span>
              </a>
						<ul id="Charg" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item "><a class="sidebar-link" href="Charge">Details</a></li>
							<li class="sidebar-item "><a class="sidebar-link" href="Charge_summary">Summary</a></li>
							
						</ul>
					</li>
					</c:if>
					 <c:if test="${screen.SCREEN_ID == 'CGS' && screen.has_Read_Permission == true}"> 
					<li  class="sidebar-item">
						<a href="#ChargeStatement" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Charge Statement</span>
              </a>
						<ul id="ChargeStatement" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="ChargeStatement">Statement</a></li>
							
						</ul>
					</li>
					</c:if>
					  <c:if test="${screen.SCREEN_ID == 'CPS' && screen.has_Read_Permission == true}">
					<li class="sidebar-item">
						<a href="#ProfileSummary" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Profile Summary</span>
              </a>
						<ul id="ProfileSummary" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="ProfileSummary">Summary</a></li>
							
						</ul>
					</li>
					</c:if>
					   <c:if test="${screen.SCREEN_ID == 'CRM' && screen.has_Read_Permission == true}">
					<li class="sidebar-item">
						<a href="#Customer" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Default Profile</span>
              </a>
						<ul id="Customer" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="customermaintenance">Details</a></li>
							<li class="sidebar-item"><a class="sidebar-link" href="cust_summary">Summary</a></li>
						</ul>
					</li>
					</c:if>
					  <c:if test="${screen.SCREEN_ID == 'CRMA' && screen.has_Read_Permission == true}">
					<li class="sidebar-item">
						<a href="#Customeradd" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Additional Profile</span>
              </a>
						<ul id="Customeradd" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="customermaintenanceadd">Details</a></li>
							<li class="sidebar-item"><a class="sidebar-link" href="cust_summaryadd">Summary</a></li>
						</ul>
					</li>
					</c:if>
					 <c:if test="${screen.SCREEN_ID == 'GPM' && screen.has_Read_Permission == true}">
					<li class="sidebar-item">
						<a  href="#Group" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Group</span>
              </a>
						<ul id="Group" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="GroupCreation">Details</a></li>
							<li class="sidebar-item"><a class="sidebar-link" href="GroupSummary">Summary</a></li>
						</ul>
					</li>
					</c:if>
					 <c:if test="${screen.SCREEN_ID == 'MSM' && screen.has_Read_Permission == true}">
					<li class="sidebar-item">
						<a href="#Message" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Message</span>
              </a>
						<ul id="Message" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="messagemaintenance">Details</a></li>
							<li class="sidebar-item"><a class="sidebar-link" href="message_summary">Summary</a></li>
						</ul>
					</li>
					</c:if>
					<c:if test="${screen.SCREEN_ID == 'PMT' && screen.has_Read_Permission == true}">
					<li class="sidebar-item">
						<a href="#Promotions" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Promotions</span>
              </a>
						<ul id="Promotions" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="promotions">Details</a></li>
							<li class="sidebar-item"><a class="sidebar-link" href="promotion_summary">Summary</a></li>
						</ul>
					</li>
					</c:if>
					<c:if test="${screen.SCREEN_ID == 'PRS' && screen.has_Read_Permission == true}">
					<li class="sidebar-item active">
						<a href="#NonCustomers" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Prospects</span>
              </a>
						<ul id="NonCustomers" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item active"><a class="sidebar-link" href="noncustomers">Details</a></li>
							<li class="sidebar-item"><a class="sidebar-link" href="noncustomer_summary">Summary</a></li>
						</ul>
					</li>
					</c:if>
					  <c:if test="${screen.SCREEN_ID == 'RLM' && screen.has_Read_Permission == true}">
					<li class="sidebar-item">
						<a href="#Role" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Role</span>
              </a>
						<ul id="Role" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="Roles">Details</a></li>
							<li class="sidebar-item"><a class="sidebar-link" href="summary">Summary</a></li>
						</ul>
					</li>
					</c:if>
					  <c:if test="${screen.SCREEN_ID == 'URM' && screen.has_Read_Permission == true}">
					<li class="sidebar-item">
						<a href="#user" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">User</span>
              </a>
						<ul id="user" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="user_creation">Details</a></li>
							<li class="sidebar-item"><a class="sidebar-link" href="user_summary">Summary</a></li>
						</ul>
					</li>
					</c:if>
					 <c:if test="${screen.SCREEN_ID == 'UPD' && screen.has_Read_Permission == true}">
					<li class="sidebar-item">
						<a href="#Uploads" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Uploads</span>
              </a>
						<ul id="Uploads" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="uploads">Details</a></li>
							<li class="sidebar-item"><a class="sidebar-link" href="uploadserror">Summary</a></li>
						</ul>
					</li>
					</c:if>
					
					</c:forEach>
					</c:when>
					</c:choose>

					<!-- <li class="sidebar-header">
						Extras
					</li> -->
					 <c:choose>
                        <c:when test="${not empty Sidemenulist}">
                        
					<li class="sidebar-item">
						<a href="#Others" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Others</span>
              </a>
						<ul id="Others" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
						<c:forEach var="screen" items="${Sidemenulist}">
						 <c:if test="${screen.SCREEN_ID == 'CPD' && screen.has_Read_Permission == true}">
							<li class="sidebar-item"><a class="sidebar-link" href="changepassword">Change Password</a></li>
							</c:if>
							  <c:if test="${screen.SCREEN_ID == 'TMN' && screen.has_Read_Permission == true}">
							<li class="sidebar-item"><a class="sidebar-link" href="session_terminatn">Terminate User</a></li>
							</c:if>
							  <c:if test="${screen.SCREEN_ID == 'ADT' && screen.has_Read_Permission == true}">
							<li class="sidebar-item"><a class="sidebar-link" href="AuditScreen">Application Audit</a></li>
							</c:if>
							 <c:if test="${screen.SCREEN_ID == 'JOB' && screen.has_Read_Permission == true}">
							 <li class="sidebar-item"><a class="sidebar-link" href="Jobs">Jobs</a></li>
							 </c:if>
							  <c:if test="${screen.SCREEN_ID == 'STA' && screen.has_Read_Permission == true}">
							  <li class="sidebar-item"><a class="sidebar-link" href="Stats">Status</a></li>
							  </c:if>
							  </c:forEach>
						</ul>
						
					</li>
					</c:when>
					</c:choose>
					
					
				</ul>
			</div>
			 
					</nav>
		<div class="main">
			<nav class="navbar navbar-expand navbar-theme" style="height:64px;">
			
			<div class="navbar-collapse collapse">
					<ul class="navbar-nav ml-auto">
						
							<li class="nav-item dropdown ml-lg-2">
							<a class="nav-link dropdown-toggle position-relative" href="#" id="userDropdown" data-toggle="dropdown">
                <i class="align-middle fas fa-cog"></i>
              </a>
							<div class="dropdown-menu dropdown-menu-right" aria-labelledby="userDropdown">
								
								 <c:set var="contextPath" value="${pageContext.request.contextPath}"/>
								<a class="dropdown-item" href="${contextPath}/account/logout"><i class="align-middle mr-1 fas fa-fw fa-arrow-alt-circle-right"></i> Sign out</a>
							</div>
						</li>
					</ul>
				</div>
			
			</nav>
			<main class="content">
				<div class="container-fluid">
				
				

					<div class="header">
						<h1 class="header-title">
							Prospects Details
						</h1>
						<nav aria-label="breadcrumb">
							<ol class="breadcrumb">
								<li class="breadcrumb-item"><a href="#">Prospects</a></li>
								<li class="breadcrumb-item active" aria-current="page">Prospects Details</li>
							</ol>
						</nav>
					</div>
					<div class="row">
						<div class="col-12 col-xl-12">
							<div class="card">
								<div class="card-header">
									<h5 class="card-title">Prospects Details</h5>
									
								</div>
								
								<div class="card-body">
								
								<form  method="POST" action="noncustomerSave" >	
								
					<div class="row">	
								

 <button type="button"  id="n"  name="action"  class="btn btn-primary" style="margin-left:10px;">New</button>

 <button type="button"  id="q"  name="action" class="btn btn-primary"  style="margin-left:10px;">Enter Query</button>

 <input type="submit"  id="S"  onsubmit="greeter()"  name="action" class="btn btn-primary" value="Save" style="margin-left:10px;"/>


   <input type="button"  id="qy"    name="action" class="btn btn-primary" value="Execute Query" onclick="return MakerEither();" style="margin-left:10px;" />
   
   <button type="button"  id="back"   name="back"   onclick="location.href='noncustomers'"  class="btn btn-primary" style="margin-left:10px;" >Cancel</button>
									
 <label style="color:green;padding-top:7px;" class="control-label" id="sl">&nbsp;${save}</label>
 <label style="color:red;padding-top:7px;" class="control-label" id="el">&nbsp;${error}</label>
			</div>	
						
									 		<br>
									<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Prospect Name</label><label style="color: red;padding-left:10px;">*</label>
											
											<input type="text" class="form-control"  name="name"  id="name"  value="${name}" required onkeyup="this.value = this.value.toUpperCase();">
												
											
											
				                     	</div>				
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
                                            <img onclick="div_show()" src="images/LOV.png" class="img-rounded" width="22px" alt="Cinque Terre"  id="lov" style="padding-top:30px;margin-left:-20px;">
                                             </div> 
										
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Prospect ID</label>
											
											<input type="text" class="form-control"  name="custno"  id="custno" readonly  />
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
										 </div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Email</label><label style="color: red;padding-left:10px;">*</label>
											
											<input type="email" class="form-control"  name="email"  id="email"  value="${email}" required onkeypress="return AvoidSpace(event);" onblur="emailvalidation()">
											
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
                                             <img onclick="div_show2()" src="images/LOV.png" class="img-rounded" width="22px" alt="Cinque Terre"  id="lov1" style="padding-top:30px;margin-left:-20px;">
                                             </div>
										
																				
										</div>
										
										<div class="row">
										
										 <div class="col-sm-3 col-xs-12">
										<div class="form-group">
										<c:choose>
                                        <c:when test="${status=='C'}">
											<label class="form-label">Record Status</label>
											
											   <select class="form-control" name="RECORD_STAT" id="RECORD_STAT">
                                              <option value="O" >Open</option>
                                              <option value="C" selected>Close</option>

                                              </select>
                                              </c:when>
                                               <c:when test="${status=='O'}">
											<label class="form-label">Record Status</label>
											
											   <select class="form-control" name="RECORD_STAT" id="RECORD_STAT">
                                               <option value="O" selected >Open</option>
                                               <option value="C" >Close</option>

                                               </select>
                                              </c:when>
                                              <c:otherwise>
											<label class="form-label">Record Status</label>
											
											    <select class="form-control" name="RECORD_STAT" id="RECORD_STAT">
                                                 <option value="O" selected >Open</option>
                                                <option value="C" >Close</option>

                                                 </select>
                                              </c:otherwise>
                                              </c:choose>
											
										</div>
										</div>
										
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
										 </div>
										
										
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Mobile NO</label><label style="color: red;padding-left:10px;">*</label>
											
											 <input type="number" class="form-control" onkeypress="return event.charCode >= 48 && event.charCode <= 57"  name="mobile"  id="mobile"  value="${mobile}" required   >
											  
											
										</div>
										</div>
										
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
                                               <img onclick="div_show3()" src="images/LOV.png" class="img-rounded" width="22px" alt="Cinque Terre"  id="lov2" style="padding-top:30px;margin-left:-20px;">
                                                </div>
										
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Remarks</label>
											
											 <input type="text" class="form-control"  name="remarks"  id="remarks"  value="${remark}">
											
										</div>
										</div>
										
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
										</div>
										
										
										
										</div>
										
										<div class="row">
										
									 <div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Address</label><label style="color: red;padding-left:10px;">*</label>
											
											 <textarea   type="text"  class="form-control"  id="address" name="address" value="${address}" required></textarea>
											
										</div>
										</div> 
										
										
										
										
										</div>
										
										<br>
										
									<h5 class="card-title">Relationship Manager Details</h5>
									
								
								
								<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Relationship Manager</label><label style="color: red;padding-left:10px;">*</label>
											
											<input type="text" class="form-control"  name="rm_name"  id="rm_name"  value="${rmname}" required onkeyup="this.value = this.value.toUpperCase();"  >
											
										</div>
										</div>
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Mobile NO</label><label style="color: red;padding-left:10px;">*</label>
											
											 <input type="number" class="form-control" onkeypress="return event.charCode >= 48 && event.charCode <= 57"  name="rm_mobile"  id="rm_mobile"  value="${rmmobile}" required   >
											
										</div>
										</div>
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Next Contact Date</label>
											
											 <input type="text" class="form-control" name="next_date"  id="next_date"  value="${rmnd}" onkeypress="return false" autocomplete="off" >
											
										</div>
										</div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">RM-Email</label><label style="color: red;padding-left:10px;">*</label>
											
											 <input type="email" class="form-control"  name="rm_email"  id="rm_email"  value="${rmemail}" required onkeypress="return AvoidSpace(event);"  onblur="emailvalidation1()">
											
										</div>
										</div>
										
										
										
										</div>
										
										<div id = "backhidden1">
 <div id="abcdefghij" >
  <div style="background-color:white;">
  <button type="button"  id="close1" onclick="div_close1()"  name="action" class="btn btn-primary"  value="close" style="background-color:#3177b4;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button>
<div class="wrap1">
    <table class="head1" class=" table table-bordered table-responsive" cellspacing="0" border=2>


					  <tr>
						  <th style="text-align:center;background-color:#3177b4;color:#ffffff;padding:5px;">Name</th>
						  <th style="text-align:center;background-color:#3177b4;color:#ffffff;padding:5px;">Mobile</th>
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
  <button type="button"  id="close1" onclick="div_close2()"  name="action" class="btn btn-primary"  value="close" style="background-color:#3177b4;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button>
<div class="wrap1">
    <table class="head1" class=" table table-bordered table-responsive" cellspacing="0" border=2>


					  <tr>
						  <th style="text-align:center;background-color:#3177b4;color:#ffffff;padding:5px;">Prospect Email</th>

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
  <button type="button"  id="close1" onclick="div_close3()"  name="action" class="btn btn-primary"  value="close" style="background-color:#3177b4;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button>
<div class="wrap1">
    <table class="head1" class=" table table-bordered table-responsive" cellspacing="0" border=2>


					  <tr>
						  <th style="text-align:center;background-color:#3177b4;color:#ffffff;padding:5px;">Prospect Mobile No</th>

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
										
									</form>
									
								</div>
							</div>
						</div>
						
						
					</div>

				</div>
			</main>
			
		</div>

	</div>

	 	  	<script>
		$(function() {
			
			
			// Daterangepicker
			 $("input[name=\"next_date\"]").daterangepicker({
				 locale: {
			            format: 'DD/MM/YYYY'
			        },
				 singleDatePicker: true,
				opens: "left"
				
			}); 
			
			
			/* $("input[name=\"next_date\"]").daterangepicker({
				singleDatePicker: true,
				showDropdowns: true
			}); */
			
			
		});
	</script> 
	
	<svg width="0" height="0" style="position:absolute">
    <defs>
      <symbol viewBox="0 0 512 512" id="ion-ios-pulse-strong">
        <path
          d="M448 273.001c-21.27 0-39.296 13.999-45.596 32.999h-38.857l-28.361-85.417a15.999 15.999 0 0 0-15.183-10.956c-.112 0-.224 0-.335.004a15.997 15.997 0 0 0-15.049 11.588l-44.484 155.262-52.353-314.108C206.535 54.893 200.333 48 192 48s-13.693 5.776-15.525 13.135L115.496 306H16v31.999h112c7.348 0 13.75-5.003 15.525-12.134l45.368-182.177 51.324 307.94c1.229 7.377 7.397 11.92 14.864 12.344.308.018.614.028.919.028 7.097 0 13.406-3.701 15.381-10.594l49.744-173.617 15.689 47.252A16.001 16.001 0 0 0 352 337.999h51.108C409.973 355.999 427.477 369 448 369c26.511 0 48-22.492 48-49 0-26.509-21.489-46.999-48-46.999z">
        </path>
      </symbol>
    </defs>
  </svg>

</body>

</html>