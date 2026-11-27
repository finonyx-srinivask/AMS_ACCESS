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
}

.wrap table {
		min-width: 100%;
	table-layout: fixed;
}

 /* table tr td {
	padding: 1px;
	border: 1px solid #eee;
/* 	width: 100px; */
	word-wrap: break-word;
	align : left;
} */
.inner_table table tr td {
    padding-left: 2px;
	border: 1px solid black;
	word-wrap: break-word;
	text-align : left;
}
.inner_table {
	min-width: 100%;
height: 205px;
	overflow-y:auto;
	 overflow-x:scroll;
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

		$("#lov").hide();
		$("#S").hide();
		$("#back1").hide();
		$("#save").hide();

		$('#RECORD_STAT').attr('disabled',true);

	  var q1=document.getElementById("nback").value;

		if(q1=="backvalue")
			{
			$("#back1").show();
			$("#back").hide();

			}



		//$('#allTextBox').find('input, text').attr('readonly',true);
		
		$('#name').attr('readonly',true);
		 $('#email').attr('readonly',true);
		 $('#mobile').attr('readonly',true);
		 $('#remarks').attr('readonly',true);
		 
		 $('#rm_name').attr('readonly',true);
		 $('#rm_mobile').attr('readonly',true);
		 $('#next_date').attr('readonly',true);
		 $('#rm_email').attr('readonly',true);



		$('#TextBox').find('input, text').attr('readonly',true);

		document.getElementById("address").readOnly =true;

		document.getElementById("next_contact_date").disabled =true;

		document.getElementById("rm_name").disabled =true;
		document.getElementById("rm_mobile").disabled =true;
		document.getElementById("rm_email").disabled =true;

		  var p5=document.getElementById("previous_c").value;
		   var p6=document.getElementById("next_c").value;
		   var p7=document.getElementById("latest_c").value;
		   var p8=document.getElementById("initial_c").value;
		   var p9=document.getElementById("id").value;

		   $("#previous").hide();
		   $("#next").hide();
		   $("#latest").hide();
		   $("#initail").hide();

		   if(p5!=''){


			   $("#previous").show();
			    $("#initail").show();

		   }else{

			   $("#previous").show();
			   $("#previous").attr('disabled','disabled');
			   $("#initail").show();
			    $("#initail").attr('disabled','disabled');
		   }
	if(p6!=''){

		   $("#next").show();
		   }else{
			   $("#next").show();
			   $("#next").attr('disabled','disabled');
		   }
	if(p7!=''){
		if(p7==p9){

			 $("#latest").show();
			   $("#latest").attr('disabled','disabled');

		}else{
		   $("#latest").show();
		}
		   }else{
			   $("#latest").show();
			   $("#latest").attr('disabled','disabled');
		   }



		    $('#previous').click(function(){

		    	if(q1=="backvalue")
		    		{
		    		window.location="noncustomerfetch?id="+p5+"~0";
		    		}
		    	else
		    		{

		  		      window.location="noncustomerfetch?id="+p5;
		    		}

		  	 });

		  	 $('#next').click(function(){

		  		 if(q1=="backvalue")
	    		{
	    		window.location="noncustomerfetch?id="+p6+"~0";
	    		}
		  		else
		  	    {
		   		window.location="noncustomerfetch?id="+p6;
		  	    }

		   	 });

		  	 $('#latest').click(function(){

		  		if(q1=="backvalue")
	    		{
	    		window.location="noncustomerfetch?id="+p7+"~0";
	    		}
		  		else
		  	    {
		   		window.location="noncustomerfetch?id="+p7;
		  	    }

		   	 });

		   	 $('#initail').click(function(){

		   		if(q1=="backvalue")
	    		{
	    		window.location="noncustomerfetch?id="+p8+"~0";
	    		}
		   		else
		   		{
		    		window.location="noncustomerfetch?id="+p8;
		   		}


		    	 });

		   	var val=document.getElementById("query1").value;
		   	var p=document.getElementById("copy_val").value;
		  	   var p1=document.getElementById("auth_val").value;
		  	   var p2=document.getElementById("del").value;
		  	   var p3=document.getElementById("update").value;

			  if(val=="query1"){
				  if(p==1){


	 	   				 $("#copy").show();
	 	   			    			 }
				   else
		   			  {
		   			 $("#copy").hide();
		   			  }
		   		  if(p1==1){


		   			  $("#authorize").show();
		   		   }else
		   			   {

		   			 $("#authorize").hide();
		   			   }

		   	if(p2==1){

		   		 $("#okd").show();
		   		   }
		   	else
		   		{
		   		$("#okd").hide();
		   		}

		   	if(p3==1){

		   		 $("#modify").show();
		   	}
		   	else
		   		{
		   		$("#modify").hide();
		   		}
			}

			  $('#copy').click(function(){
				 //to clear label values
				  document.getElementById("sl").innerHTML = "";
				  document.getElementById("name").value ="";
					 document.getElementById("email").value ="";
					 document.getElementById("mobile").value ="";

				  $('#TextBox').find('input, text').attr('readonly',false);

				  $("#back1").hide();
				  $("#save").hide();
				  $("#copy").hide();
				  $("#S").show();
				  $("#back").show();
				  $("#modify").hide();
				  $("#authorize").hide();
		    	  $("#okd").hide();
		    	  $("#gridd").hide();
				//  $('#allTextBox').find('input, text').attr('readonly',false);
				
				
				$('#name').attr('readonly',false);
		 $('#email').attr('readonly',false);
		 $('#mobile').attr('readonly',false);
		 $('#remarks').attr('readonly',false);
		 
		 $('#rm_name').attr('readonly',false);
		 $('#rm_mobile').attr('readonly',false);
		 $('#next_date').attr('readonly',false);
		 $('#rm_email').attr('readonly',false);
				
				  document.getElementById("address").readOnly =false;
				  document.getElementById("rm_name").disabled =false;
					document.getElementById("rm_mobile").disabled =false;
					document.getElementById("rm_email").disabled =false;
				  $("#custno").attr('readonly',true);
				  document.getElementById("custno").value="";
				  $('#RECORD_STAT').attr('disabled',false);

				  document.getElementById("RECORD_STAT").value="O";


				 $('#RECORD_STAT').attr('disabled',true);

				 document.getElementById("next_contact_date").disabled =false;




			  });

			  $('#modify').click(function(){

			   	//to clear label values
				   document.getElementById("sl").innerHTML = "";

				   $('#TextBox').find('input, text').attr('readonly',false);

			    		 $("#modify").hide();
			    		 $("#delete").hide();
			    		 $("#okd").hide();
			    		 $("#authorize").hide();
			    		 $("#back").show();
			    		 $("#S").hide();
			    		 $("#save").show();
			    		 $("#back1").hide();
			    		 $("#copy").hide();

			    		 $("#gridd").hide();
			    		 $("#initail").hide();
			    		 $("#previous").hide();
			    		 $("#next").hide();
			    		 $("#latest").hide();
			    		 
			    		 $('#remarks').attr('readonly',false);

			    		// $('#allTextBox').find('input, text').attr('readonly',false);
			    		 document.getElementById("address").readOnly =false;
			    		 document.getElementById("rm_name").disabled =false;
			    			document.getElementById("rm_mobile").disabled =false;
			    			document.getElementById("rm_email").disabled =false;

			    	 	$("#custno").attr('readonly',true);
			    	 	$("#email").attr('readonly',true);
			    	 	$("#mobile").attr('readonly',true);
			    	 	$("#name").attr('readonly',true);

			    	 	$('#rm_name').attr('readonly',false);
			   		 $('#rm_mobile').attr('readonly',false);
			   		
			   		 $('#rm_email').attr('readonly',false);

			    	 	$('#RECORD_STAT').attr('disabled',false);
			    	 	document.getElementById("next_contact_date").disabled =false;


			    	 });




			 //in popup version.mod num displaying in front end,custno in back end
			 $(okd).click(function(){


		    		var custno=document.getElementById("custno").value;


		    	       $.get('ver_mod1', {
		    	    	  id:custno


		    	       }, function(response) {

		    	       var select = $('#multi_del');
		    	       select.find('option').remove();
		    	       $('<option>').val("").text("Select The Version Mod").appendTo(select);

		    	         $.each(response, function(index, value) {
		    	        	 $('<option>').val(value.custno).text(value.version).appendTo(select);
		    	     });
		    	       });
		    	  });


			 //here we are passing custno,mod_no and version_no
			 $("#OK").click(function(){


		    	   	var custno=$("#multi_del").val();




		    	    if(custno!=''){

		    	   		window.location="noncustomer_fetch_delete?grplist="+custno;
		    	    }
		    	    else {
		    	    	alert("Select the Version and Mod for deletion");
		    	    	return false;
		    	    }
			 });


	 });



function div_close4()
{

	$("#backhidden4").fadeOut(200);
	document.getElementById('abcdefg').style.display = "none";
	 $("html").removeClass("htmlcss");
	return true;
}

function div_show4() {
	$("#backhidden4").fadeTo(200, 1);
	document.getElementById('abcdefg').style.display = "block";
	 $("html").addClass("htmlcss");
	return true;

	}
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
								
								<form  method="POST" action="noncustomer_fetch_save" onsubmit="return validation();">
								
					<div class="row">	
					
					 <button type="button"  id="back"   name="back"   onclick="location.href='noncustomers'"  class="btn btn-primary"  style="margin-left:10px;">Cancel</button>

 <button type="button"  id="back1"   name="back1"   onclick="location.href='noncustomer_summary'"  class="btn btn-primary"  style="margin-left:10px;">Back</button>
 <input type="submit"  id="S"  onsubmit="greeter()"  name="action" class="btn btn-primary" value="Save" style="margin-left:10px;"/>
 <button type="submit"  id="save"  onclick="return mySave1();"  name="action" class="btn btn-primary"  value="modify"  style="margin-left:10px;">Save</button>
 <button type="button"  id="copy"   name="action" class="btn btn-primary"   style="margin-left:10px;">Copy</button>
  <button type="button"  id="modify"   name="action" class="btn btn-primary"  style="margin-left:10px;" >Modify</button>
   <input type="submit"  id="authorize"   name="action" class="btn btn-primary" value="Authorize" style="margin-left:10px;" />
   <button type="button"  id="okd"  onclick="div_show4()"  name="action" class="btn btn-primary" value="Delete" style="margin-left:10px;" >Delete</button>

<label style="color:green;padding-top:7px" class="control-label" id="sl">&nbsp;${save}</label>			


			</div>	
						
									 		<br>
									<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Prospect Name</label><label style="color: red;padding-left:10px;">*</label>
											
											<input type="text" class="form-control"  name="name"  id="name"  value="${custname}" required onkeyup="this.value = this.value.toUpperCase();" >
											
				                     	</div>				
										</div>
										
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
										 </div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Prospect ID</label>
											
											<input type="text" class="form-control"  name="custno"  id="custno"  value="${custid}"  readonly  >
											
										</div>
										</div>
										
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
										 </div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Email</label><label style="color: red;padding-left:10px;">*</label>
											
											  <input type="email" class="form-control"  name="email"  id="email"  value="${custemail}" required onblur="emailvalidation()">
											
											
										</div>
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
											
											 <input type="text" class="form-control"  name="mobile"  id="mobile"  value="${custmobile}" required  >
											  
											
										</div>
										</div>
										
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
										 </div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Remarks</label>
											
											<input type="text" class="form-control"  name="remarks"  id="remarks"  value="${custremarks}" >
											
										</div>
										</div>
										
										
										</div>
										
										<div class="row">
										
									 <div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Address</label><label style="color: red;padding-left:10px;">*</label>
											
											  <textarea type="text" class="form-control" id="address" name="address" required>${custaddress}</textarea>
											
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
											
											  <input type="text" class="form-control"  name="next_contact_date"  id="next_contact_date"  value="${rmnd}" onkeypress="return false" autocomplete="off" >
											
										</div>
										</div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">RM-Email</label><label style="color: red;padding-left:10px;">*</label>
											
											 <input type="email" class="form-control"  name="rm_email"  id="rm_email"  value="${rmemail}" required onblur="emailvalidation1()" >
											
										</div>
										</div>
										
										
										
										</div>
										
										<div id="backhidden4">
  <div id="abcdefg">
 <button type="button"  id="close" onclick="div_close4()"  name="action" class="btn btn-primary"  value="close" style="float:right;"><i class="fa fa-times" ></i></button> 
<br><br>
    <div class="row " style="padding-left:50px;padding-right:50px;">
    <div class="col-sm-12" >
    <div class="form-group" style = "text-align:center;" >

       <label class="" for="pwd" style="color:white;">Version Mod</label>
 <br>
        </div>
         <div class="form-group" >
      <div class="">
          <select class="form-control" id="multi_del" name="multi_del" >
          <option></option>
      </select>
      </div>
    </div>

<div class="form-group">
    <div class="" style = "text-align:center;" >
    <br>
    <button type = "button"  name="action" value="Ok" id="OK" class = "btn btn-primary" style="padding-left:29px;padding-right:29px;" >Ok</button>
      </div>
      </div>

      </div>

      </div>
      </div>
  </div> 
  
     
    <div class="table-responsive " id="gridd">
			<table class=" table table-bordered col-md-12" cellspacing="0" border=1	width="100%" style="overflow-x: auto;">
				<thead>
					<tr
						style="overflow-x: auto; background-color: #336bbd; color: #ffffff;">

						<th>Auth Status</th>
						<th>Version</th>
                         <th>Maker</th>
                         <th>Maker Date Stamp</th>
                          <th>Checker</th>
                           <th>Checker Date Stamp</th>



					</tr>
				</thead>
				<tbody>
				<tr>
			<td>${auth_stat1}</td>
			<td>${version_mod1}</td>
			<td>${maker}</td>
			<td>${maker1}</td>
			<td>${checker}</td>
			<td>${maker2}</td>
			</tr>
			<tr></tr>
				</tbody>
			</table>

					<tr>
                   <td colspan="4" style="align:right;">
           

   <button type="button"  id="initail"  name="action" class="btn btn-primary"    value="First" ><<</button>
   <button type="button"  id="previous"  name="previous" class="btn btn-primary"    value="previous" ><</button>
   <button type="button"  id="next"  name="next" class="btn btn-primary" value="next"   >></button>
   <button type="button"  id="latest"  name="action" class="btn btn-primary"    value="Last" >>></button>


     </td>


</tr>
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

               <input type="hidden" id="smsalert1" name="smsalert1"  value="${smsalert}"/>
                 <input type="hidden" id="emailalert1" name="emailalert1"  value="${emailalert}"/>

              <input type="hidden" id="app1" name="app1"  value="${appalert}"/>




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



      <input type="hidden" class="form-control" id="query1" value="${query1}" name="query">
       <input type="hidden" class="form-control" id="previous_c" value="${previous}" name="previous_c">
	  <input type="hidden" class="form-control" id="next_c" value="${next}" name="next_c">
	   <input type="hidden" class="form-control" id="latest_c" value="${latest_id}" name="previous_c">
	  <input type="hidden" class="form-control" id="initial_c" value="${initial_id}" name="next_c">


	   <input type="hidden" id="id" name="id" value="${id}">
	   <input type="hidden" class="form-control" id="query1" value="${query1}" name="query">
	   <input type="hidden" class="form-control" id="auth_val" value="${auth1}" name="auth_val">
	  <input type="hidden" class="form-control" id="copy_val" value="${copy}" name="copy_val">
	   <input type="hidden" class="form-control" id="del" value="${del}" name="del">
	   <input type="hidden" class="form-control" id="update" value="${update}" name="update">

	   <input type="hidden" class="form-control" id="searched_id" value="${searched_id}" name="searched_id">

	   <input type="hidden" class="form-control" id="nback" value="${bshow}" name="nback">

	   <input type="hidden" class="form-control" id="astat" value="${astat}" name="astat">

<input type="hidden" id="onceauthm" name="onceauthm" value="${onceauthm}">
	   <input type="hidden" id="authstatm" name="authstatm" value="${authstatm}">
	   <input type="hidden" id="authidm" name="authidm" value="${authidm}">
   										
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
			 $("input[name=\"next_contact_date\"]").daterangepicker({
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