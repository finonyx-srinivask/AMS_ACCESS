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
	

	 

	
 
 $(function () {

		   	var g=$('#from').val();
		   	 setTimeout(function(){  document.getElementById("record_Stat").value =g; }, 600);
		   	 
		 	var h=$('#auth').val();
		   	 setTimeout(function(){  document.getElementById("auth_stat").value =h; }, 600);
	 });
 
 
 $(document).ready(function() {
	 $("#lov").click(function(){


		 document.getElementById('mapping1').style.display = "block";
  		  $.get('roleajaxfetch1', {

	       }, function(response) {
	    	   var select = $('#nethu2');
	    	   select.find('td').remove();
	    	   if(response=="")
	    		   {
	    		   document.getElementById('mapped9').value ="No Data Available";

	    		   document.getElementById('error').style.display="block";
	    		   document.getElementById('nethu2').style.display = "none";
	    		   }

		       response.forEach(function(data) {

		    	   document.getElementById('error').style.display="none";
		    	   document.getElementById('mapping1').style.display = "block";
		    	   
		    	   if(data.description != undefined)
		    		   {
		    		  /*  alert(data.description); */
				   var new_row=
					"<table><tr><td style='width:50%;'><input class='roleid1'  name='' type='text'  value='"+data.role_id+"' style='padding-left:5px;width:100%;' readonly></td><td style='width:50%;'><input class='roledesc'  name='' type='text'  value='"+data.description+"' style='padding-left:5px;width:100%;' readonly></td></tr></table>";
		    		   }
		    	   else{
		    		   var new_row=
							"<table><tr><td style='width:50%;'><input class='roleid1'  name='' type='text'  value='"+data.role_id+"' style='padding-left:5px;width:100%;' readonly></td><td style='width:50%;'><input class='roledesc'  name='' type='text'  value='' style='padding-left:5px;width:100%;' readonly></td></tr></table>";  
		    	   }
					
					$("#nethu2").append(new_row);


		    	   });
		       });
	 });
     
     
	 $('#nethu2').on( 'click', '.roleid1', function (e) {
			var val = $(this).closest('tr').find('.roleid1').val();
			 document.getElementById("id").value=val;
			$("#backhidden1").fadeOut(200);
			document.getElementById('abc1').style.display = "none";
			 $("html").removeClass("htmlcss");

			});
	 $('#nethu2').on( 'click', '.roledesc', function (e) {
			var val = $(this).closest('tr').find('.roleid1').val();
			 document.getElementById("id").value=val;
			$("#backhidden1").fadeOut(200);
			document.getElementById('abc1').style.display = "none";
			 $("html").removeClass("htmlcss");

			});
		
		$('#id').keypress(function(event) {
			
			var id=document.getElementById("id").value;
			var description=document.getElementById("description").value;
			
			var record_Stat=document.getElementById("record_Stat").value;
			var auth_stat=document.getElementById("auth_stat").value;
		
			
			
		    var keycode = (event.keyCode ? event.keyCode : event.which);
		    if (keycode == '13') {
		    	
		    	
		    	
		    	if(id=='' && description=='' && record_Stat=='' && auth_stat=='')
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
		
		
$('#description').keypress(function(event) {
	
	
			
			var description=document.getElementById("description").value;
			var id=document.getElementById("id").value;
			
			var record_Stat=document.getElementById("record_Stat").value;
			var auth_stat=document.getElementById("auth_stat").value;
			
			
		    var keycode = (event.keyCode ? event.keyCode : event.which);
		    if (keycode == '13') {
		    	
		    	
		    	
		    	if(description=='' && id=='' && record_Stat=='' && auth_stat=='')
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
 function div_close1()
 {
 	$("#backhidden1").fadeOut(200);
 	document.getElementById('abc1').style.display = "none";
 	 $("html").removeClass("htmlcss");
 	return true;
 }
 function roleid()
 {

 	$("#backhidden1").fadeTo(200, 1);
 	document.getElementById('abc1').style.display = "block";
 	 $("html").addClass("htmlcss");
 	return true;
 	}
 function Mysearch(){
	    var id = document.getElementById("id").value;
	     var AUTH_STAT = document.getElementById("auth_stat").value;  
	     if(AUTH_STAT == 'U')
	    	{
	    	return true;
	    	} 
	    if(id == '')
	    	{
	    	alert("Field Role ID is mandatory");
	    	return false;
	    	}
	    else{
	    	return true;
	    }
		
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
.inner_table1{
	min-width:100% ;
	height: 192px;
	overflow-x: scroll;
	overflow-y:auto;
}
 .inner_table1 table tr td {
    padding-left: 2px;
	border: 1px solid black;
	word-wrap: break-word;
	text-align : left;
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
					<li class="sidebar-item active">
						<a href="#Role" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Role</span>
              </a>
						<ul id="Role" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item "><a class="sidebar-link" href="Roles">Details</a></li>
							<li class="sidebar-item active"><a class="sidebar-link" href="summary">Summary</a></li>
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
							Role Summary
						</h1>
						<nav aria-label="breadcrumb">
							<ol class="breadcrumb">
								<li class="breadcrumb-item"><a href="#">Role</a></li>
								<li class="breadcrumb-item active" aria-current="page">Role Summary</li>
							</ol>
						</nav>
					</div>
					<div class="row">
						<div class="col-12 col-xl-12">
							<div class="card">
								<div class="card-header">
									<h5 class="card-title">Role Summary</h5>
									
								</div>
								
								<div class="card-body">
								
									<form method="post" action="sumamryview">
									
									<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Role ID</label>
											
											   <input type="text" class="form-control" id="id"  name="id" value="${id}" onkeyup="this.value = this.value.toUpperCase();"  >
											
										</div>
										</div>
										
										 <div class="col-sm-1 col-xs-2  LoVicon"  >
	                 <a style="display:inline-block;padding-top:30px;" id="lov" class="lov_Data" ><img src="images/Lov.gif" width="22px" onclick="roleid()" style="margin-left:-20px;"></img></a>
	                  </div>
	                  
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Auth Status</label>
											  <select class="form-control" id="auth_stat" name="auth_stat" >
                                               <option value="">Select</option>
                                               <option value="A">Auth</option>
                                                <option value="U">Unauth</option>
                                                 </select>
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2  LoVicon"  >
										 </div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Record Status</label>
											 <select class="form-control" id=record_Stat name="record_Stat">
                                             <option value="">Select</option>
                                              <option value="O">Open</option>
                                               <option value="C">Close</option>
                                                 </select>
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2  LoVicon"  >
										 </div>
										
									
										
										
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
                                       

	  <button id="Clear" type = "Submit"  name="action" value="Clear" class = "btn btn-primary"  style="padding-left:15px;padding-right:15px;">Clear</button>
  <button  class="btn btn-primary" id="Search" type="submit" name="action" value="Search" style="padding-left:15px;padding-right:15px;" onclick="return Mysearch();"> Search</button>
      </div>
      </div>
      
      </div>
      
      <input type="hidden" name="from" id="from" value="${status}">
 
  <input type="hidden" name="auth" id="auth" value="${auth}">
      
      
     <div id = "backhidden1">

  <div id="abc1" >
  <div style="background-color:white;">
  <button type="button"  id="close1" onclick="div_close1()"  name="action" class="btn btn-primary"  value="close" style="background-color:#3177b4;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button>
<div class="wrap1">
<div id="nethu3">
	<div  id="mapping1">
      <table class="head"    width="100%" class="table  table-bordered table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">

						<thead>
					  <tr style="background-color: #3177b4; color: #ffffff;text-align: center;">
						  
						  <th  width="50%" style="padding:5px;"><font color='white'>ROLE</font></th>
						   <th  width="50%" style="padding:5px;"><font color='white'>DESCRIPTION</font></th>
						    </tr>
						    </thead>
					</table>
					<div class="inner_table1" style="background-color:white;" id="nethu2"  >
					<!-- <div id="load" style="background-color:white;" > -->
				  <table >

				  </table>
				 </div>
				 <div class="inner_table1" style="background-color:white;" id="error"  >
				 <table>
				 <input type="text"  id="mapped9" name="mapped9" style="text-align:center;width:100%;color:red;" readonly>
				 </table>
				 </div>
			 </div>
			 </div>
			 </div>
			 </div>
			 </div>
  </div>
      
   


  <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
  <jsp:include page="/WEB-INF/views/includes/bodyforRoleSummary.jsp"/>
     
					
										
									
										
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