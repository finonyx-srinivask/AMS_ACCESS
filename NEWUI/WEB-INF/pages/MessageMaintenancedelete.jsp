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
	
	<!-- END SETTINGS -->
	
<style>
table tr th {
    text-align:center;
}

table{
    width:100%;
    border-collapse: collapse;
}


.wrap {
	width: 100%;
}

.wrap table {
	width: 100%;
	table-layout: fixed;
}
 table tr td {
	padding: 1px;
	border: 1px solid #eee;
/* 	width: 100px; */
	word-wrap: break-word;
	align : left;
}
.inner_table {
	min-width:100%;
	height: 205px;
	 overflow-y: auto;
	 overflow-x:scroll;
}
.inner_table table tr td {
    padding-left: 2px;
	border: 1px solid black;
	word-wrap: break-word;
	text-align : left;
}

</style>
	
<script type="text/javascript">
$(document).ready(function() {
    var text_max = 4000;
    $('#textarea_feedback').html(text_max + ' characters remaining');
        var text_length = $('#email_Message').val().length;
        var text_remaining = text_max - text_length;
        $('#textarea_feedback').html(text_remaining + ' characters remaining');

        $('#email_Message').keyup(function() {
        var text_length = $('#email_Message').val().length;
        var text_remaining = text_max - text_length;
        $('#textarea_feedback').html(text_remaining + ' characters remaining');
    });
        $('#Sms_Message').keyup(function() {
            var Sms_Message_text_length = $('#Sms_Message').val().length;
            $('#Sms_Message_textarea_feedback').html(Sms_Message_text_length + ' characters used');
});
        $('#APP_Message').keyup(function() {
            var APP_Message_text_length = $('#APP_Message').val().length;
            var Sms_Message_text_length = $('#Sms_Message').val().length;
            if(APP_Message_text_length != Sms_Message_text_length )
            	{
            	 $('#APP_DTLS').attr('checked', false);
            	}
            $('#APP_Message_textarea_feedback').html(APP_Message_text_length + ' characters used');
        });
});
	$(document).ready(function(){
		  $('#okd').click(function(){
			  var table_id = document.getElementById("tbl_Id").value;
			  var event = document.getElementById("operation").value;
			  var lang = document.getElementById("lang_Code").value;
			  var makerid = document.getElementById("makerid").value;
			  var custcat = document.getElementById("Customer_Category").value;
			  var showbal = "";
			  if($('input[name="SHOW_BALANCE"]').prop("checked") == true){
			  showbal = 'Y';
			  }
			  else{
			  showbal = 'N';
			  }
	  		  alert("Are You Sure to Delete this Record");
	 	  	window.location="messagemaintenance_delete_id?searched_id="+$("#searched_id").val()+"&table_id="+table_id+"&event="+event+"&lang="+lang+"&makerid="+makerid+"&custcat="+custcat+"&showbal="+showbal;
	 	  	

	   	 });
	//	 $("#modify").hide();
		 $("#copy").hide();
		//   $("#authorize").hide();
		   $("#okd").hide();
		 var val=document.getElementById("fetch").value;
	  	   var p=document.getElementById("copy_val").value;
	  	 //  var p1=document.getElementById("auth_val").value;
	  	   var p2=document.getElementById("del").value;
	  	 // alert(p2);
	  	  // var p3=document.getElementById("update").value;
 	   if(val=="fetch"){

  	   	if(p==1){
  	   				// alert("p loop");
  	   				 $("#back").show();
  	   				 $("#copy").show();
  	   			    			 }

  	  	  //alert(p2);
  	   	if(p2==1){
  	  //  alert(p2);
  	   	$("#back").show();
  	   		// alert("p2loop");
  	   		 $("#okd").show();
  	   		   }else{
  	   			// alert("p2-loop");
  	  	   		 $("#okd").hide();
  	   		   }


  	   }
 	  $('#previous').click(function(){
 	  		window.location="messagemaintenence_Edit_delete?user_details_id="+p5;

 	  	 });
 	  	 $('#next').click(function(){
 	   		window.location="messagemaintenence_Edit_delete?user_details_id="+p6;

 	   	 });
 	  	 $('#latest').click(function(){
 	   		window.location="messagemaintenence_Edit_delete?user_details_id="+p7;

 	   	 });
 	   	 $('#initail').click(function(){
 	    		window.location="messagemaintenence_Edit_delete?user_details_id="+p8;

 	    	 });


		//$('#allTextBox').find('input, textarea').attr('disabled',true);
		
		
		 $("#tbl_Id").attr('disabled',true); 
		  $("#description").attr('disabled',true);
		  $("#operation").attr('disabled',true);
		  $("#lang_Code").attr('disabled',true);
			 $("#SHOW_BALANCE").attr('disabled',true);
			 $("#email_Message").attr('disabled',true);
			 $("#APP_Message").attr('disabled',true);
			 $("#APP_DTLS").attr('disabled',true);
		
		
		document.getElementById('S').style.display ="none";

		   document.getElementById('lan').style.display = "none";
			$("#record_Stat").attr('disabled',true);
			$("#Sms_Message").attr('disabled',true);
			$("#file_Name").attr('disabled',true);
			$("#Customer_Category").attr('disabled',true);
			 document.getElementById('lov').style.display = "none";

			 document.getElementById('operation1').style.display = "none";

		 var p5=document.getElementById("previous_c").value;
		   var p6=document.getElementById("next_c").value;
		   var p7=document.getElementById("latest_c").value;
		   var p8=document.getElementById("initial_c").value;

		   var p9=document.getElementById("searched_id").value;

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

	 if(document.getElementById("S_BALANCE").value=="Y")
	   {

	$("input[name='SHOW_BALANCE']").prop('checked', true);

 }
     });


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
					<li class="sidebar-item active">
						<a href="#Message" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Message</span>
              </a>
						<ul id="Message" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item active"><a class="sidebar-link" href="messagemaintenance">Details</a></li>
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
							Message Details
						</h1>
						<nav aria-label="breadcrumb">
							<ol class="breadcrumb">
								<li class="breadcrumb-item"><a href="#">Message</a></li>
								<li class="breadcrumb-item active" aria-current="page">Message Details</li>
							</ol>
						</nav>
					</div>
					<div class="row">
						<div class="col-12 col-xl-12">
							<div class="card">
								<div class="card-header">
									<h5 class="card-title">Message Details</h5>
									
								</div>
								
								<div class="card-body">
								
								<form  method="get" action="messagemaintenance_delete_id" onsubmit="return validation();">	
								
								 <div class="row">
								 
								 <button type="button"  id="back"  onclick="location.href='back'"    name="back" class="btn btn-primary"  style="margin-left:10px;">Cancel</button>


 <input type="submit"  id="S"  onsubmit="greeter()"  name="action" class="btn btn-primary" value="Save" style="margin-left:10px;"  />


    <!-- <button type="submit"  id="copy" value="copy"  name="action" class="btn btn-primary"  style="margin-left:5px;border-radius:5px;" >Copy</button> -->
 <button type="button"  id="okd"     name="action" class="btn btn-primary" value="Delete" style="margin-left:10px;" >Delete</button>


  <label style="color:green;padding-top:7px;" class="control-label">&nbsp;${save}</label>
 		<label style="color:red;padding-top:7px;" class="control-label" id = "error">&nbsp;${error}</label>
					
																
 </div>
						
									 		<br>
									<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Message group</label><label style="color: red;padding-left:10px;">*</label>
											
											<input type="text" class="form-control"  name="tbl_Id"  id="tbl_Id"  value="${tab_id}"  required onkeyup="myFunction()">
											
				                     	</div>				
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
                                      <img onclick="div_show()" src="images/LOV.png" width="22px;" class="img-rounded" alt="Cinque Terre"  id="lov" style="padding-top:30px;margin-left:-20px;">
                                      </div>
										
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Description</label>
											
											<input type="text" class="form-control"  name="description"  id="description" value="${des}" required onkeyup="myFunction3()">
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
										 </div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Event</label><label style="color: red;padding-left:10px;">*</label>
											
											<input type="text" class="form-control"  name="operation"  id="operation"  value="${operation}" required onkeyup="myFunction1()">
											
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
                                         
                                         </div>
										
																				
										</div>
										
										<div class="row">
										
										 <div class="col-sm-3 col-xs-12">
										<div class="form-group">
										<label class="form-label">File Name</label>
											 <input type="text" class="form-control"  name="file_Name"  id="file_Name" value="${file}">
										</div>
										</div>
										
										  <div class="col-sm-1 col-xs-2 LoVicon" style="">
										 </div>
										
										
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Language</label><label style="color: red;padding-left:10px;">*</label>
											
											  <input type="text" class="form-control"  name="lang_Code"  id="lang_Code" value="${lang}" required onkeyup="myFunction2()">
											  
											
										</div>
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
                                       <img onclick="div_show1()" src="images/LOV.png" width="22px" class="img-rounded" alt="Cinque Terre"  id="lan" style="padding-top:30px;margin-left:-20px;">
                                         </div>
										
										
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
										<c:choose>
                                        <c:when test="${status=='C'}">
                                        <label class="form-label">Record Status </label>
                                        <select class="form-control" name="record_Stat" id="record_Stat">
                                       <option value="O" >Open</option>
                                        <option value="C" selected>Close</option>

                                         </select>
                                         </c:when>
                                         <c:when test="${status=='O'}">
                                          <label class="form-label">Record Status </label>
                                          <select class="form-control" name="record_Stat" id="record_Stat">
                                          <option value="O" selected >Open</option>
                                          <option value="C" >Close</option>
                                           </select>
                                           </c:when>
                                           
                                            <c:otherwise>
                                            <label class="form-label">Record Status</label>
                                            <select class="form-control" name="record_Stat" id="record_Stat">
                                            <option value="O" selected >Open</option>
                                            <option value="C" >Close</option>
                                             </select>
											 </c:otherwise>
                                             </c:choose>
										</div>
										</div>
										
										</div>
										
										<div class="row">
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">SMS Message</label><label style="color: red;padding-left:10px;">*</label>
											
											  <textarea   type="text" class="form-control"  id="Sms_Message" name="Sms_Message" >${message}</textarea>
											  
											
										</div>
										</div>
										<div class="col-sm-1">
                                         <label id="Sms_Message_textarea_feedback" class="form-label" style="margin-top:30px;margin-left:-20px;"></label>
                                         </div>
                                         
                                         <div class="col-sm-3 col-xs-12">
										<div class="form-group">
										
											<label class="form-label" style="margin-top:30px;">Show Balance</label>
											
											<input type="checkbox" class="col-sm-1 checkbox-inline" id="SHOW_BALANCE" name="SHOW_BALANCE" >
											  
											
										</div>
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
										</div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Email Message</label><label style="color: red;padding-left:10px;">*</label>
											
											   <textarea   type="text" class="form-control"  id="email_Message" name="email_Message" maxlength="4000" >${email_Message}</textarea>
											  
											
										</div>
										</div>
										 <div class="col-sm-1">
                                           <label id="textarea_feedback" class="form-label" style="margin-top:30px;margin-left:-20px;"></label>
                                           </div>
										
										
										</div>
										
										<div class="row">
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Customer Category</label>
											
											 <c:choose>
    <c:when test="${cust_cat=='OTHER'}">
 <select class="form-control" name="CUSTOMER_CATEGORY" id="Customer_Category">
 <option  value="OTHER" selected>OTHER</option>
 <option  value="HNC">HNC</option>
</select>
</c:when>
    <c:when test="${cust_cat=='HNC'}">
 <select class="form-control" name="CUSTOMER_CATEGORY" id="Customer_Category">
 <option  value="HNC" selected>HNC</option>
  <option  value="OTHER" >OTHER</option>
</select>
</c:when>
<c:otherwise>
 <select class="form-control" name="CUSTOMER_CATEGORY" id="Customer_Category">
</select>
</c:otherwise>
</c:choose>
											  
											
										</div>
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
										</div>
                                         
                                         <div class="col-sm-3 col-xs-12">
										<div class="form-group">
											 
											   <c:choose>
                               <c:when test="${message==message1 }">
					         <label class="form-label"  style="margin-top:30px;"> <input style="margin-right:10px;" type="checkbox" id="APP_DTLS" name="APP_DTLS" checked >Push Message Same As SMS</label>
								</c:when>
								<c:otherwise>
							 <label class="form-label"  style="margin-top:30px;"><input style="margin-right:10px;" type="checkbox" id="APP_DTLS" name="APP_DTLS"   >Push Message Same As SMS</label>
								</c:otherwise>
								 </c:choose>											  
											
										</div>
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
										</div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Push Message</label><label style="color: red;padding-left:10px;">*</label>
											
											 <textarea   type="text" class="form-control"  id="APP_Message" name="APP_Message"  >${message1}</textarea>
											  
											
										</div>
										</div>
										 <div class="col-sm-3">
                                       <label id="APP_Message_textarea_feedback" class="form-label" style="margin-top:30px;margin-left:-20px;"></label>
                                       </div>
										
										
										</div>
										
							
    
    <div class="table-responsive " id="gridd">
<table class=" table table-bordered col-md-12" cellspacing="0" border=2	width="100%" style="overflow-x: auto;">
				<thead>
					<tr
						style="overflow-x: auto; background-color: #3177b4; color: #ffffff;">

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
			<td>${auth_status}</td>
			<td>${version_mod}</td>
			<td>${maker_ids}</td>
				<td>${maker_date_stamp}</td>
					<td>${authorizer}</td>
					<td>${authorizer_date_stamp}</td>
			</tr>
			<tr></tr>
				</tbody>
			</table>
			<tr>

   <td colspan="4" align="left">
  
   <button type="button"  id="initail"  name="action" class="btn btn-primary"    value="First" style="margin-left:5px;"><<</button>
   <button type="button"  id="previous"  name="previous" class="btn btn-primary"    value="previous" ><</button>
   <button type="button"  id="next"  name="next" class="btn btn-primary" value="next" >></button>
   <button type="button"  id="latest"  name="action" class="btn btn-primary"    value="Last" >>></button>
<!--
                      <button> << </button>
                    &nbsp;<button> < </button>
                    &nbsp;<button> > </button>
                    &nbsp;<button> >> </button>      -->

                    </td>


</tr>

			</div>
			
			<input type="hidden" id="autoclick" name="autoclick"  value="${LOV}">
 <input type="hidden" class="form-control"  name="fetch"  id="fetch"  value="${fetch}">


                 <input type="hidden" id="description1" name="description1"  value="${des}">
                   <input type="hidden" id="ajaxdiff" name="ajaxdiff">
            <input type="hidden" id="lang_Code1" name="lang_Code1"  value="${lang}">
                <input type="hidden" id="tbl_Id1" name="tbl_Id1"  value="${tab_id}">
                 <input type="hidden" id="operation1" name="operation1"  value="${operation}">

                    <input type="hidden" class="form-control" id="previous_c" value="${previous}" name="previous_c">
	  <input type="hidden" class="form-control" id="next_c" value="${next}" name="next_c">
	   <input type="hidden" class="form-control" id="latest_c" value="${latest_id}" name="previous_c">
	  <input type="hidden" class="form-control" id="initial_c" value="${initial_id}" name="next_c">
	  <input type="hidden" class="form-control" id="searched_id" value="${searched_id}" name="searched_id">
               <input type="hidden" id="searched_id" name="id" value="${id}">
               <input type="hidden" class="form-control" id="query" value="${query}" name="query">
	  <input type="hidden" class="form-control" id="copy_val" value="${copy}" name="copy_val">
	   <input type="hidden" class="form-control" id="del" value="${del}" name="del">
	    <input type="hidden" class="form-control" id="auth_val" value="${auth1}" name="auth_val">
	    <input type="hidden" class="form-control" id="view" value="${view}" name="view">
	     <input type="hidden" class="form-control" id="create" value="${create}" name="create">
	  <input type="hidden" class="form-control" id="update" value="${update}" name="update">
	  <input type="hidden" class="form-control" id="role" value="${role_id}" name="role">
	  <input type="hidden" id="S_BALANCE" name="S_BALANCE"  value="${SHOW_BALANCE}">
	  <input type="hidden" id="makerid" name="makerid"  value="${maker_ids}">
						
    
  
   										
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