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
		   	 setTimeout(function(){document.getElementById("record_Stat").value =g; }, 600);

		 	var h=$('#auth').val();
		   	 setTimeout(function(){document.getElementById("auth_Stat").value =h; }, 600);
	 });



 $(document).ready(function() {

		$('#operation').keypress(function(event) {

			var evt=document.getElementById("operation").value;
			var des=document.getElementById("description").value;


			var record_Stat=document.getElementById("record_Stat").value;
	        var auth_Stat=document.getElementById("auth_Stat").value;


		    var keycode = (event.keyCode ? event.keyCode : event.which);
		    if (keycode == '13') {



		    	if(evt=='' && des=='' && record_Stat=='' && auth_Stat=='')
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



			var des=document.getElementById("description").value;
			var evt=document.getElementById("operation").value;

			var record_Stat=document.getElementById("record_Stat").value;
	        var auth_Stat=document.getElementById("auth_Stat").value;


		    var keycode = (event.keyCode ? event.keyCode : event.which);
		    if (keycode == '13') {



		    	if(des=='' && evt=='' && record_Stat=='' && auth_Stat=='')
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
$("#lov").click(function(){

		  $.get('Messagegroupdetails', {

       }, function(response) {
    	   var select = $('#nethu2');
    	   select.find('td').remove();

	       response.forEach(function(data) {


	    	  /*  document.getElementById('load').style.display = "none"; */
	    	   document.getElementById('delay').style.display = "block";

			   var new_row=
				"<table><tr><td><input class='table_id'  name='' type='text'  value='"+data.EVENT+"' style='padding-left:5px;width:100%;' readonly></td><td ><input class='des'  name='' type='text'  value='"+data.DESCRIPTION+"' style='padding-left:5px;width:100%;' readonly></td></tr></table>";

				$("#nethu2").append(new_row);


	    	   });
	       });

	  });

$('#nethu2').on( 'click', '.table_id', function ( user ) {

	var val = $(this).closest('tr').find('.table_id').val();

	 document.getElementById("operation").value=val;

	$("#backhidden").fadeOut(200);
	document.getElementById('abcdefghi').style.display = "none";
	$("html").removeClass("htmlcss");
	});


  $('#nethu2').on( 'click', '.des', function ( user ) {
	var val = $(this).closest('tr').find('.table_id').val();

	 document.getElementById("operation").value=val;

	$("#backhidden").fadeOut(200);
	document.getElementById('abcdefghi').style.display = "none";
	$("html").removeClass("htmlcss");
	});

	});


 function Mysearch(){
	    var operation = document.getElementById("operation").value;
	    var AUTH_STAT = document.getElementById("auth_Stat").value;
	    /* var RECORD_STAT = document.getElementById("record_Stat").value;  */
	     if(AUTH_STAT == 'U')
	    	{
	    	return true;
	    	}
	    if(operation == '')
	    	{
	    	alert("Field Event is mandatory");
	    	return false;
	    	}
	    else{
	    	return true;
	    }

	}
 function div_show() {

		$("#backhidden").fadeTo(200, 1);
		document.getElementById('abcdefghi').style.display = "block";
		$("html").addClass("htmlcss");
		return true;

		}
 function div_close()
	{
		$("#backhidden").fadeOut(200);
		document.getElementById('abcdefghi').style.display = "none";
		$("html").removeClass("htmlcss");
		return true;
	}

    </script>
<style>
.inner_table>table>tr>th {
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
	/* border: 1px solid #eee; */
/* 	width: 100px; */
	word-wrap: break-word;
	align : left;
}
.inner_table {
	min-width: 100%;
	height:205px;
	overflow-y:auto;
	 overflow-x:scroll;
}
 .inner_table table tr td {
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
					<li class="sidebar-item active">
						<a href="#Message" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Message</span>
              </a>
						<ul id="Message" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item "><a class="sidebar-link" href="messagemaintenance">Details</a></li>
							<li class="sidebar-item active"><a class="sidebar-link" href="message_summary">Summary</a></li>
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
							Message Summary
						</h1>
						<nav aria-label="breadcrumb">
							<ol class="breadcrumb">
								<li class="breadcrumb-item"><a href="#">Message</a></li>
								<li class="breadcrumb-item active" aria-current="page">Message Summary</li>
							</ol>
						</nav>
					</div>
					<div class="row">
						<div class="col-12 col-xl-12">
							<div class="card">
								<div class="card-header">
									<h5 class="card-title">Message Summary</h5>
									
								</div>
								
								<div class="card-body">
								
									 <form method="post" action="messageview">
									
									<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Event</label>
											
											   <input type="text" class="form-control" id="operation"  name="operation" value="${operation}">
											
										</div>
										</div>
										
										  <div class="col-sm-1 col-xs-2 LoVicon" >
    <img onclick="div_show()" src="images/LOV.png" width="22px;" class="img-rounded" alt="Cinque Terre"  id="lov" style="padding-top:30px;margin-left:-20px;">
   </div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Description</label>
											    <input type="text" class="form-control" id="description"  name="description" value="${des}"  >
											
										</div>
										</div>
										
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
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
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Auth Status</label>
											  <select class="form-control" id="auth_Stat" name="auth_Stat" >
                                              <option value="">Select</option>
                                               <option value="A">Auth</option>
                                                <option value="U">Unauth</option>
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
                                       

	 <button id="Clear" type = "Submit"  name="action" value="Clear" class = "btn btn-primary"  style="padding-left:15px;padding-right:15px;">Clear</button>
  <button  class="btn btn-primary" id="Search" type="submit" name="action" value="Search" style="padding-left:15px;padding-right:15px;" onclick="return Mysearch();"> Search</button>
      </div>
      </div>
      
      </div>
      
      
     <div id = "backhidden">
  <div id="abcdefghi">

 <div style="background-color:#3177b4;"> <button type="button"  id="close" onclick="div_close()"  name="action" class="btn btn-primary"  value="close" style="background-color:#3177b4;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button> </div>
   <div style="background-color:white;">
<div class="wrap">
    		  <table class="head"  width="100%" class="table  table-bordered table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">

						    	<thead>
					  <tr style="background-color: #3177b4; color: #ffffff;text-align: center;">
						  <th  style="padding:5px;"><font color='white'>Event</font></th>
						  <th  style="padding:5px;"><font color='white'>Description</font></th>
						    </tr>
						    </thead>

					</table>
        <div class="inner_table" style="background-color:white;">

        <%-- <div id="load">
            	 <table>



						 <c:forEach var="screen" items="${Message}">

						    <tr>
						   <td style="width:25%;">
        <input type='text' class='table_id' value="${screen.tbl_Id}" id="tbl_Id"  style="padding-left:5px;width:100%;"  readonly/>

          </td>

						  			   <td style="width:75%;">
          <input type='text' class='des' value="${screen.description}" id="description" style="padding-left:5px;width:100%;" readonly/>

          </td>

          <input type='hidden' class='type1' value="${screen.type}" id="description" style="padding-left:5px;width:100%;" readonly/>
				</tr>

					</c:forEach>

				 </table>




				 </div> --%>
				 <div id="delay">
				 <table id="nethu2">

			</table>

				 </div>
			</div>


			 </div>
  </div>
  </div>

  </div> 
      
   <input type="hidden" name="from" id="from" value="${status}">

  <input type="hidden" name="auth" id="auth" value="${auth}">


  <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
<jsp:include page="/WEB-INF/views/includes/bodyforMessageSummary.jsp"/>
     
					
										
									
										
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