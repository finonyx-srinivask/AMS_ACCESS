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
	
<script type="text/javascript">
/* $(document).ready(function(){ */
	/* $('#Search').click(function(){
		  $("#loaderHidden").fadeTo(200, 1); 
			document.getElementById('loader').style.display = "block";
			  $("html").addClass("htmlcss");
	});
 
	}); */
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

   	var g=$('#auth_stat1').val();
   	if(g != "" && g != null)
   		{
   	 setTimeout(function(){  document.getElementById("AUTH_STAT").value =g; }, 600);
   		}
   	
});
$(function () {

	var l=$('#custno').val();
	if(l != "" && l != null)
{
	 setTimeout(function(){  document.getElementById("Customer_Number").value =l; }, 600);
}
});
$(function () {

	var d=$('#gname').val();
	if(d != "" && d != null)
{
	 setTimeout(function(){  document.getElementById("group_name").value =d; }, 600);
}
});
$(function () {

	var k=$('#record').val();
	if(k != "" && k != null)
	{
	 setTimeout(function(){  document.getElementById("RECORD_STAT").value =k; }, 600);
	}
});
function AvoidSpace(event) {
    var k = event ? event.which : window.event.keyCode;
    if (k == 32) return false;
}

$(document).ready(function() {
	
	$("#lov").click(function(){
		/* alert("helo"); */
		  document.getElementById('mapped9').style.display = "block"; 
  		  $.get('GroupQueryFetch', {

	       }, function(response) {
	    	   var select = $('#groupnamefetch');
	    	   select.find('td').remove();
	    	   if(response=="")
	    		   {
	    		   /* alert("hello"); */
	    		   document.getElementById('mapped9').value ="No data available";
	    		   document.getElementById('error').style.display="block";
	    		   document.getElementById('groupnamefetch').style.display = "none";
	    		   }

		       response.forEach(function(data) {
             /* alert(data);  */
		    	   document.getElementById('error').style.display="none";
		    	   document.getElementById('groupnamefetch').style.display = "block";

				   var new_row=

					"<table><tr><td style='width:20%;'><input class='groupname'  name='' type='text'  value='"+data+"' style='padding-left:5px;width:100%;' readonly></td></tr></table>";
					$("#groupnamefetch").append(new_row);


		    	   });
		       });
	 });
	 
	 $('#groupnamefetch').on( 'click', '.groupname', function (e) {

			var val = $(this).closest('tr').find('.groupname').val();
			 document.getElementById("group_name").value=val;
			$("#backhidden1").fadeOut(200);
			document.getElementById('abc1').style.display = "none";
			 $("html").removeClass("htmlcss");

			});
	
	$('#Customer_Number').keypress(function(event) {
		
		var cust_pros_no=document.getElementById("Customer_Number").value;
		var grpnm=document.getElementById("group_name").value;
		
		var RECORD_STAT=document.getElementById("RECORD_STAT").value;
		var AUTH_STAT=document.getElementById("AUTH_STAT").value;
		
		
	    var keycode = (event.keyCode ? event.keyCode : event.which);
	    if (keycode == '13') {
	    	
	    	if(cust_pros_no=='' && grpnm=='' && RECORD_STAT=='' && AUTH_STAT=='')
	    		{
	    
	              $('#clear').click();
	    		}
	    	else
	    		{
	    		
	    		document.getElementById("clear").value="";
	    		
	    		 $('#Search').click();
	    		    return false; //acts as e.preventDefault ie prevent default browser event
	    		
	    	
	    	  
	    		}
	    }
	});
	
	
$('#group_name').keypress(function(event) {

	
		var grpnm=document.getElementById("group_name").value;
		var cust_pros_no=document.getElementById("Customer_Number").value;
		
		var RECORD_STAT=document.getElementById("RECORD_STAT").value;
		var AUTH_STAT=document.getElementById("AUTH_STAT").value;
		
	    var keycode = (event.keyCode ? event.keyCode : event.which);
	    if (keycode == '13') {
	    	
	    	
	    	
	    	if(grpnm=='' && cust_pros_no=='' && RECORD_STAT=='' && AUTH_STAT=='')
	    		{
	    
	              $('#clear').click();
	    		}
	    	else
	    		{
	    		document.getElementById("clear").value="";
	    		
	    		 $('#Search').click();
	    		    return false; //acts as e.preventDefault ie prevent default browser event
	    		
	    		}
	    }
	});
	
	
});  



function Mysearch(){
	
    var AUTH_STAT = document.getElementById("AUTH_STAT").value; 
    var grp_name = document.getElementById("group_name").value; 
    var custno = document.getElementById("Customer_Number").value;
     if(AUTH_STAT == 'U')
    	{
    	return true;
    	} 
     else if(grp_name == '' && custno == ''){
    	alert("Field Group Name or Customer/Prospect number is Mandatory");
    	return false;
    } 
     else{
    	 return true;
     }
	
}
function groupName()
{
	
	$("#backhidden1").fadeTo(200, 1); 
	document.getElementById('abc1').style.display = "block";
	$("html").addClass("htmlcss");
	return true;
	}
function div_close1()
{
	$("#backhidden1").fadeOut(200);
	document.getElementById('abc1').style.display = "none";
	$("html").removeClass("htmlcss");
	return true;
}


</script>
<style>
.wrap1 {
	min-width:100% ;
}

.wrap1 table {
	min-width:100% ;
	table-layout: fixed;
}
	.inner_table1 {
	min-width:100% ;
	height: 192px;
	overflow-x: scroll;
	overflow-y:auto;
}	
</style>
	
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
					<li class="sidebar-item active">
						<a  href="#Group" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Group</span>
              </a>
						<ul id="Group" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item "><a class="sidebar-link" href="GroupCreation">Details</a></li>
							<li class="sidebar-item active"><a class="sidebar-link" href="GroupSummary">Summary</a></li>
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
							Group Summary
						</h1>
						<nav aria-label="breadcrumb">
							<ol class="breadcrumb">
								<li class="breadcrumb-item"><a href="#">Group</a></li>
								<li class="breadcrumb-item active" aria-current="page">Group Summary</li>
							</ol>
						</nav>
					</div>
					<div class="row">
						<div class="col-12 col-xl-12">
							<div class="card">
								<div class="card-header">
									<h5 class="card-title">Group Summary</h5>
									
								</div>
								
								<div class="card-body">
								
									 <form method="post" action="GroupSummary">
									
									<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Group Name</label>
											
											 <input type="text" class="form-control" id="group_name"  name="group_name" onkeyup="this.value = this.value.toUpperCase();" onkeypress="return AvoidSpace(event);">
											
										</div>
										</div>
										
										  <div class="col-sm-1 col-xs-2  LoVicon" style="" >  
	                 <a style="display:inline-block;padding-top:30px;margin-left:-20px;" id="lov" class="lov_Data1" ><img src="images/Lov.gif" width="22px" onclick="groupName()" ></img></a>
	                  </div> 
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Record Status</label>
											  <select class="form-control" id="RECORD_STAT" name="RECORD_STAT">
                                              <option value="" selected>Select</option>
                                               <option value="O">Open</option>
                                              <option value="C">Close</option>
                                                 </select>
											
										</div>
										</div>
										
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
										 </div>
										 
										 
										 <div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Customer/Prospect Number</label>
											
											 <input type="text" class="form-control" id="Customer_Number"  name="Customer_Number" value="" onkeypress="return AvoidSpace(event);" >
											
										</div>
										</div>
										
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
										 </div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Auth Status</label>
											 <select class="form-control" id="AUTH_STAT" name="AUTH_STAT" >
                                           <option value="">Select</option>
                                            <option value="A">Auth</option>
                                           <option value="U">UnAuth</option>
                                            </select>
											
										</div>
										</div>
										
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
										</div>
										</div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
										</div>
										</div>
										
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
										</div>
										</div>
										
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
                                       

	  <button id="clear" type = "Submit"  name="action" value="Clear" class = "btn btn-primary"  style="padding-left:15px;padding-right:15px;">Clear</button>
 
  <button  id="Search" class="btn btn-primary" type="submit" name="action" value="Search" style="padding-left:15px;padding-right:15px;" onclick="return Mysearch();" > Search</button>
      </div>
      </div>
      
      </div>
     
   <input type="hidden" name="auth_stat1" id="auth_stat1" value="${auth_stat}">
    <input type="hidden" name="record" id="record" value="${record_stat}">
      <input type="hidden" name="custno" id="custno" value="${Customer_Number}">
        <input type="hidden" name="gname" id="gname" value="${group_name}">
 
  <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
<jsp:include page="/WEB-INF/views/includes/bodyforgroupsummary.jsp"/>  
     
					
					<div id = "backhidden1">
   
  <div id="abc1" >
  <div style="background-color:white;">
  <button type="button"  id="close1" onclick="div_close1()"  name="action" class="btn btn-primary"  value="close" style="background-color:#336BBD;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button>
<div class="wrap1">
    <table class="head1" class=" table table-bordered table-responsive" cellspacing="0" border=2>
						
						
					  <tr>
						  <th style="text-align:center;background-color:#336BBD;color:#ffffff;padding:5px;">Group Names</th>
					
						    </tr>
					</table>
        <div class="inner_table1" id="groupnamefetch">		 
			
 <table>
  <%--  <c:choose>
 <c:when test="${not empty Group}"> 
					 	 <c:forEach var="screen" items="${Group}">
       
						    <tr >
						   <td style="text-align:center;">
        <input type='text' class='GroupName1' value="${screen}" id="GroupName1" style="padding-left:5px;width:100%;" readonly/>   
          
          </td>		  
				</tr>
					
					</c:forEach>
			</c:when>
			</c:choose> --%>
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