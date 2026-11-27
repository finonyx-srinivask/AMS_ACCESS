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
	 
	<style>
	
	table tr th {
    text-align:center;
}
			</style>
	
	<script src="js/settings.js"></script>
	
	<!-- END SETTINGS -->
	
	<script type="text/javascript">
	
	$(document).ready(function() {
		  $(window).keydown(function(event){
		    if(event.keyCode == 13) {
		      event.preventDefault();
		      return false;
		    }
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
			 alert("Please enter the valid Email Address");
			 document.getElementById("email").value="";
	         return false;
		}else{
			 return true;
		}
	}
	 $(document).ready(function(){
		 	var f=$('#role1').val();
			var f1=$('#home_branch1').val();

		 $.post('role_id', {

			}, function(response) {

			var select = $('#ROLE_ID');

			select.find('option').remove();

			$('<option>').val("").text("Select").appendTo(select);
			$.each(response, function(index, value) {

			 $('<option>').val(value).text(value).appendTo(select);


			});

			});

		 $.post('home_branch', {

			}, function(response) {

			var select = $('#home_branch');

			select.find('option').remove();

			$('<option>').val("").text("Select").appendTo(select);
			$.each(response, function(index, value) {

			 $('<option>').val(value).text(value).appendTo(select);


			});

			});



		  setTimeout(function(){		document.getElementById("ROLE_ID").value =f;	 }, 1000);
		  setTimeout(function(){		document.getElementById("home_branch").value =f1;	 }, 1000);
		 $("#execute_query").hide();
		 $("#save").hide();
		 $("#property_name1").hide();

		 $("#back1").hide();
		 $("#modify").hide();
		 $("#copy").hide();
		 $("#delete").hide();
		 $("#Clear").hide();
		 $("#auth").hide();
		 $("#save1").hide();

		 $('#user_id').prop('readonly', 'readonly');
		 $('#name').prop('readonly', 'readonly');
		 $('#email').prop('readonly', 'readonly');
		 $('#address').prop('readonly', 'readonly');
		 $('#city').prop('readonly', 'readonly');
		 $('#zipcode').prop('readonly', 'readonly');
		 $('#disabled_reason').prop('readonly', 'readonly');
		

		/*  $('#form :input[type="text"]').attr("readonly", true); */
		/*  $('#form :input[type="number"]').attr("readonly", true); */
		 $('#mobile_no').prop('readonly', 'readonly');
		 $('#alt_mobile_no').prop('readonly', 'readonly');
		 
		  $('#ROLE_ID').prop('disabled', 'disabled');
		  $('#user_status').prop('disabled', 'disabled');
		  $('#home_branch').prop('disabled', 'disabled');

		  $('#record_stat').prop('disabled', 'disabled');
	  //$('#auto_auth').attr("readonly", true);
			 $('#auto_auth').prop('disabled', 'disabled');
			 $('#allbranchacess').prop('disabled', 'disabled');
		  var copy_DB=$('#copy_DB').val();

			  var p=document.getElementById("create").value;
			  if(p!=''){
				   $("#new").show();


			   }else{
				   $("#new").hide();

			   }

		  if(copy_DB=='copy'){
			  document.getElementById("user_status").value ="E";
				 document.getElementById("record_stat").value ="O";
				 if(p!=''){
					 $("#save").show();
					 $("#back1").show();
				 }
				$('#auto_auth').prop('disabled', false);
				 $('#allbranchacess').prop('disabled', false);
				 $("#new").hide();
				 $("#enter_query").hide();
				 
				
				
				  $('#form :input[type="text"]').attr("readonly", false);
				 $('#form :input[type="number"]').attr("readonly", false); 
				
				 
				 $('#disabled_reason').attr("readonly", true);
				  $('#ROLE_ID').prop('disabled',false);
				  $('#home_branch').prop('disabled',false);
		  }


		/*   $('#save').click(function(){
			  $('#auto_auth').prop('disabled', false);
		  });  */

		 $('#new').click(function(){
			//alert("new");


			//to clear label values
		     document.getElementById("sl").innerHTML = "";
		     document.getElementById('error').innerHTML ="";
			 document.getElementById("user_status").value ="E";
			 document.getElementById("record_stat").value ="O";
			// document.getElementById("auto_auth").value ="N";
			 $("#save").show();
			 $("#back1").show();
			 $("#new").hide();
			 $("#enter_query").hide();
			 $('#home_branch').prop('disabled',false);
			 
			
			 $('#user_id').prop('readonly',false);
			  $('#name').prop('readonly',false);
			 $('#email').prop('readonly', false);
			 $('#address').prop('readonly',false);
			 $('#city').prop('readonly',false);
			 $('#zipcode').prop('readonly', false);
			 $('#disabled_reason').prop('readonly', false);
			
			 $('#mobile_no').prop('readonly',false);
			 $('#alt_mobile_no').prop('readonly', false); 
			 

			 /* $('#form :input[type="text"]').attr("readonly", false);
			 $('#form :input[type="number"]').attr("readonly", false); */
			 $('#disabled_reason').attr("readonly", true);
			  $('#ROLE_ID').prop('disabled',false);
			  $('#auto_auth').prop('disabled', false);
			  $('#allbranchacess').prop('disabled', false);

		 });
		 $('#enter_query').click(function(){

			//to clear label values
				document.getElementById("sl").innerHTML = "";
				document.getElementById('error').innerHTML ="";
			 $("#save").hide();
			 $("#back1").show();
			 $("#new").hide();
			 $("#enter_query").hide();
			 $("#execute_query").show();

			 $('#form :input[type="text"]').attr("readonly", true);
			
			 $('#user_id').attr("readonly", false);
		 });
		 $('#execute_query').click(function(){
	 // alert("execute_query"); 
          
		  $('#form :input[type="text"]').prop('required',null);

		 });
		 $('#back1').click(function(){
			 window.location="user_creation";
		 });
	 });

	 $(function() {

		




	 });

	 function MakerEither()
	 {

	  var userids=document.getElementById("user_id").value ;
	  //alert(userids);
	  document.getElementById('error').innerHTML ="";
	    if (userids!='') {
	 	    var user_id1 = document.getElementById("userid1").value;

	 	   if(userids === user_id1)
	 		   {
	 		  document.getElementById("user_id").value = "";
		    	return false;
	 		   }
	 	   else{
	 		 	
	 		    $.post('userdetails.web', {
	 		    	userids : userids
						}, function(response) {
	 		    	if(response!=0){
	 		    	//	alert(response);
	 		 	window.location="User_details_Edit?"+response;

	 		    	}else{
	 		    		/* alert("No data available"); */
	 		    		
	 		    		document.getElementById('error').innerHTML = "No data available";
	 		    	}
	});
	 	   }
	 } else{
		 alert("User ID is mandatory");

		 $('#form :input[type="text"]').prop('required','required');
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
					<li class="sidebar-item">
						<a href="#NonCustomers" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Prospects</span>
              </a>
						<ul id="NonCustomers" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="noncustomers">Details</a></li>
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
					<li class="sidebar-item active">
						<a href="#user" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">User</span>
              </a>
						<ul id="user" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item active"><a class="sidebar-link" href="user_creation">Details</a></li>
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
							User Details
						</h1>
						<nav aria-label="breadcrumb">
							<ol class="breadcrumb">
								<li class="breadcrumb-item"><a href="#">User</a></li>
								<li class="breadcrumb-item active" aria-current="page">User Details</li>
							</ol>
						</nav>
					</div>
					<div class="row">
						<div class="col-12 col-xl-12">
							<div class="card">
								<div class="card-header">
									<h5 class="card-title">User Details</h5>
									<input type="hidden" class="form-control" id="create" value="${create}" name="create">
                                    <input type="hidden" value="" name="action" id="AuthType" />
	                              <input type="hidden" value="${copy_DB}" name="copy_DB" id="copy_DB" />
	                        <input type="hidden" class="form-control" id="new_val" value="${new_id}" name="new_id">
 		<input type="hidden" class="form-control" id="query1" value="${query1}" name="query">
 		 <input type="hidden" class="form-control" id="role1" value="${role1}" name="role1">
 		 <input type="hidden" class="form-control" id="home_branch1" value="${home_branch1}" name="home_branch1">
 		 <input type ="hidden" value="${user_id}" id ="userid1"/>
								</div>
								
								<div class="card-body">
								
								 <form action="save_user" method="post" >	
									
									 <button  class="btn btn-primary"  type="button" id="new"  name="new" value="New"   >New</button>
   <input  class="btn btn-primary"  type="reset" id="Clear" name="Clear" value="Clear" onclick="my_Clear()" style="margin-left:-15px;" >
     <button  class="btn btn-primary"  type="button" id="enter_query"  name="enter_query"style="margin-left:5px;" value="Enter Query">Enter Query</button>
    <input type="button"  id="copy"  name="copy" class="btn btn-primary" value="Copy" style="margin-left:5px;">
     		<input type="button"  id="back1"  name="back" class="btn btn-primary" value="Cancel"  >

  		<input type="submit" id="save"  name="act"  class="btn btn-primary" value="Save" style="margin-left:5px;" >
   	  <input type="button" id="execute_query" class="btn btn-primary" name="action" value="Execute Query" onclick="return MakerEither();" style="margin-left:5px;"/>
	 <input type="submit"  id="delete"  name="act" class="btn btn-primary" value="delete" style="margin-left:5px;">
  		<input type="submit"  id="auth"  name="act" class="btn btn-primary" value="Authorize" style="margin-left:5px;">
 		<input type="button"  id="modify"  name="act" class="btn btn-primary" value="Modify" style="margin-left:5px;">
 		<label style="color:green;padding-top:7px;" class="control-label" id="sl">&nbsp;${successmessge}</label>
 		<label style="color:red;padding-top:7px;" class="control-label" id="error">&nbsp;${error}</label>
 		<br><br>
									<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">User ID</label><label style="color: red;padding-left:10px;">*</label>
											
											 <input type="text" class="form-control" id="user_id" onkeyup="this.value = this.value.toUpperCase();" name="user_id" value="${user_id1}"  onkeypress="return AvoidSpace(event)" required>
											
										</div>
										</div>
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Name</label><label style="color: red;padding-left:10px;">*</label>
											
											 <input type="text" class="form-control" id="name"  name="name" value="${name}" required>
											
										</div>
										</div>
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Email</label><label style="color: red;padding-left:10px;">*</label>
											
											 <input type="text" class="form-control" id="email"  onkeyup="this.value = this.value.toLowerCase();" name="user_email" value="${mail}" onblur="emailvalidation()" required>
											
										</div>
										</div>
										
										 <div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Mobile Number</label><label style="color: red;padding-left:10px;">*</label>
											
											 <input type="number"  onkeypress="return event.charCode >= 48 && event.charCode <= 57"  class="form-control" id="mobile_no"  name="mobile_no" value="${mbl_no}" required placeholder="">
											
										</div>
										</div>
										
										</div>
										
										<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Telephone No</label>
											
											 <input type="number" onkeypress="return event.charCode >= 48 && event.charCode <= 57"   class="form-control" id="alt_mobile_no"  name="telephone_no" value="${telpn_no}">
											
										</div>
										</div>
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Address</label>
											
											 <input type="text"  class="form-control" id="address"  name="address" value="${address}">
											
										</div>
										</div>
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Status</label>
											
											<select  name="user_status" id="user_status"  class="form-control"  >
                                             <option value="" >Select</option>
                                             <option value="E">Enable</option>
                                             <option value="D">Disable</option>
                                             </select>
											
										</div>
										</div>
										
										 <div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">City</label>
											
											 <input type="text" class="form-control" id="city"  name="city" value="${city}">
											
										</div>
										</div>
										
										</div>
										
										<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Role ID</label><label style="color: red;padding-left:10px;">*</label>
											
											<select  name="user_role" id="ROLE_ID"  class="form-control" value="${role1}"  required>
                                           <option value="" >Select</option>
                                           </select>
											
										</div>
										</div>
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Zipcode</label>
											
											  <input type="text" class="form-control" id="zipcode"  name="zipcode" value="${zipcode}">
											
										</div>
										</div>
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Record Status</label>
											
											 <select  name="record_stat" id="record_stat"  class="form-control"  >

                                                <option value="O">Open</option>
                                                </select>
											
										</div>
										</div>
										
										 <div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Disabled Reason</label>
											
											 <input type="text" class="form-control" id="disabled_reason"  name="disabled_reason" value="${disabled_reasn}">
											
										</div>
										</div>
										
										</div>
										
										<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Auto Auth</label>
											
											 <select  name="auto_auth" id="auto_auth"  class="form-control"  >
                                             <!--  <option value="" >Select the auth status</option> -->
                                             <option value="Y">Yes</option>
                                             <option value="N">No</option>
                                             </select>
											
										</div>
										</div>
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Home Branch</label><label style="color: red;padding-left:10px;">*</label>
											
											  <select  name="home_branch" id="home_branch"  class="form-control" value="${home_branch1}" required>
                                              <option value="" >Select</option>
                                               </select>
											
										</div>
										</div>
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
										<label class="form-label" style="padding-bottom:20px;"></label>
											<label class="custom-control custom-checkbox">
                                           <input type="checkbox" class="custom-control-input" id="allbranchacess" name="allbranchacess">
                                           <span class="custom-control-label">All Branch Access</span>
                                            </label>
										</div>
										</div>
										
										
										</div>
										
									</form>
									
								</div>
							</div>
						</div>
						
						
					</div>

				</div>
			</main>
			
		</div>

	</div>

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