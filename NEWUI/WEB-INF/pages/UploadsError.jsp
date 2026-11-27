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
	
	<script>

 
 $(document).ready(function(){
	 
	 $("#grouptype").hide();
	 
	

	 $('#submit').click(function(){
		 document.getElementById("error").innerHTML = "";
	});
	if(document.getElementById("error").value=="error")
		{
		//alert("block");
		 document.getElementById('pagination').style.display ="block";
		}
	else
		{
	//	alert("none");
		document.getElementById('pagination').style.display ="none";

		}
	 if(document.getElementById("screen").value=="Groups")
	  {
		 $("#grouptype").show();
 //document.getElementById('grouptype').style.display ="block";
 document.getElementById("cust_pros").required =true;
	  }
	  else
		  {
		  $("#grouptype").hide();

	  //document.getElementById('grouptype').style.display ="none";
		  }


		var screenname =$('#screen1').val();
		if(screenname != "" && screenname!= null)
		{

	    $.get('onload', {
	    	 screen:screenname

	     }, function(response) {

	     var select = $('#maker');
	     select.find('option').remove();
	     $('<option>').val("").text("Select").appendTo(select);
	       $.each(response, function(index, value) {
	      	   $('<option>').text(value).appendTo(select);
	   });
	     });
		}


	  $('#screen').change(function(event) {
		  if(document.getElementById("screen").value=="Groups")
		  {
			  $("#grouptype").show();
			 // document.getElementById('grouptype').style.display ="block";
			  document.getElementById('cust_pros').required =true;
		  }
		  else{
			  $("#grouptype").hide();
			  document.getElementById('grouptype').style.display ="none";
		  }
	  var screenname = $("select#screen").val();
     $.get('onload', {
    	 screen:screenname

     }, function(response) {

     var select = $('#maker');
     select.find('option').remove();
     $('<option>').val("").text("Select").appendTo(select);
       $.each(response, function(index, value) {
      	   $('<option>').text(value).appendTo(select);
   });
     });
	   });

 });









 $(function () {


	   	var g=$('#screen1').val();
	   	 setTimeout(function(){  document.getElementById("screen").value =g;},600 );

	 	var h=$('#maker1').val();
	   	 setTimeout(function(){  document.getElementById("maker").value =h;},600);

	});

</script>

	<style>
	/* .right
	{
	color:black;
	background-color:white;
	}
	table tr th {
padding: 15px;
font-size: 0.85em;
    color: #ffffff;
    text-align:center;
    line-height: 1.42857143;
} */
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
					<li class="sidebar-item active">
						<a href="#Uploads" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Uploads</span>
              </a>
						<ul id="Uploads" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item "><a class="sidebar-link" href="uploads">Details</a></li>
							<li class="sidebar-item active"><a class="sidebar-link" href="uploadserror">Summary</a></li>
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
							Uploads
						</h1>
						<nav aria-label="breadcrumb">
							<ol class="breadcrumb">
								<li class="breadcrumb-item"><a href="#">Uploads</a></li>
								<li class="breadcrumb-item active" aria-current="page">Uploads Error</li>
							</ol>
						</nav>
					</div>
					<div class="row">
						<div class="col-12 col-xl-12">
							<div class="card">
								<div class="card-header">
									<h5 class="card-title">Uploads Error</h5>
									
								</div>
								
								<div class="card-body">
								
								
								<form id="form"  action="errorlink" method="post" autocomplete="off" >
								
								 <div class="row">
								 
					 <input type="button"  id="submit" class="btn btn-primary" value="Generate" style="margin-left:10px;" />

    <label id = "error" style="color:red;padding-top:7px;" class="control-label">&nbsp;${error1}</label>
     <label id ="success" style="color:green;padding-top:7px;" class="control-label">&nbsp;${save}</label>
								 
 </div>
						
									 		<br>
									<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Screen Name</label><label style="color: red;padding-left:10px;">*</label>
											
											 <select class="form-control" name="screen" id="screen"  required="required"  >
                                             <option value="">Select</option>
                                              <!-- <option value="Customers">Customers</option>  -->
                                              <option value="New Customers">Prospects</option>
                                            <option value="Groups">Groups</option>
                                              <!-- <option value="Users">Users</option> -->
                                            </select> 
												
											
											
				                     	</div>				
										</div>
										
										<div class="col-sm-3 col-xs-12" >
										<div class="form-group" >
											
											<label class="form-label">Date</label>
											 <input type="text" class="form-control"  id="date"  name="date"   value="${date}"  >
											
											
										</div>
										</div>
										
										<div class="col-sm-3 col-xs-12" >
										<div class="form-group" >
											
											<label class="form-label">Maker</label>
											<select class="form-control" name="maker" id="maker">

                                            </select>
											
											
										</div>
										</div>
										 
										
										
										<div class="col-sm-3 col-xs-12" >
										<div class="form-group" id="grouptype">
											<label class="form-label">Group Type</label><label style="color: red;padding-left:10px;">*</label>
											
											<select class="form-control" name="cust_pros" id="cust_pros">
                                           <option value="" selected >Select</option>
                                           <option value="C" >Customer</option>
                                           <option value="P" >Prospect</option>

                                            </select> 
											
										</div>
										</div>
										
										
										
										</div>
										
										<div id="pagination">
   <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
<%-- <jsp:include page="/WEB-INF/views/includes/bodyforErrorUpload.jsp"/>  --%>
<div class="table-responsive">
<table id="example" class="display" cellspacing="0" width="100%" border=0  style="overflow-x:auto;background-color:#336BBD;">
    <thead>

            	<tr style="color:#ffffff;">
						<th>File Name</th>
                         <th>Link For Download</th>


					</tr>

    </thead>
</table>
</div>
<!-- <table  style="overflow-x:auto">
<tr>
<td style="padding-left:50px;">

<br>


 </td>
     </tr>
</table> -->



 <script type="text/javascript">
 $(document).ready(function(){
	 var response="";

 $('#submit').on("click",function(){

	 /* alert("hello"); */
	// $("#example td").remove();

var screenname=$('#screen').val();
var date=$('#date').val();
var maker=$('#maker').val();
var cust_pros=$('#cust_pros').val();
if(document.getElementById("screen").value=="Groups")
{
if(cust_pros == '')
	{
	alert("Field Group Type is mandatory");
	return false;
	}
}
	if(screenname==''){
	alert("Field Screen Name is mandatory");
	}else{



		



		 document.getElementById('pagination').style.display ="block";
		  $.post('errorlink', {
		    	 screen:screenname,date:date,maker:maker,cust_pros:cust_pros

		     }, function(response) {
		    	 var data =eval(response);
		       $.each(response, function(index, value) {
		    	 //  var data =eval(response);

		  		 $('#example').dataTable({
		  			  destroy: true,
		  			"oLanguage": {
		  				"sEmptyTable": "No data available"
		  				},
		  		     "data": data,

		  		     "columns": [

		  		  {   "data":"FILE_NAME",

		  		      "render": function(data, type, row, meta){
		  		         if(type === 'display'){

		  		      	   data =data;
		  		         }

		  		         return data;
		  		      }

		  		   },
		  		        {
		  		      	         "data":"FILE_NAME",

		  		      	         "render": function(data, type, row, meta){
		  		      	            if(type === 'display'){

		  		          	                data = '<a href="' + "download?id="+row.MAKER_ID+"~"+row.FILE_NAME+"~"+row.MAKER_DT_STAMP+"~"+row.GROUP_TYPE+'">' + data + '</a>';
		  		      	            }

		  		      	            return data;
		  		      	         }

		  		      	      }


		  		     ]
		  		  });

		   });
		       $('#example').dataTable({
		  			  destroy: true,
		  			"oLanguage": {
		  				"sEmptyTable": "No data available"
		  				},
		  		     "data": data,

		  		     "columns": [

		  		  {   "data":"FILE_NAME",

		  		      "render": function(data, type, row, meta){
		  		         if(type === 'display'){

		  		      	   data =data;
		  		         }

		  		         return data;
		  		      }

		  		   },
		  		        {
		  		      	         "data":"FILE_NAME",

		  		      	         "render": function(data, type, row, meta){
		  		      	            if(type === 'display'){

		  		          	                data = '<a href="' + "download?id="+row.MAKER_ID+"~"+row.FILE_NAME+"~"+row.MAKER_DT_STAMP+"~"+row.GROUP_TYPE+'">' + data + '</a>';
		  		      	            }

		  		      	            return data;
		  		      	         }

		  		      	      }


		  		     ]
		  		  });


		     });

		 // var data =eval([{"CUSTNO":"NC000000297","MOBILE":"4545545","NAME":"NETHRA","MAKER_ID":"NETHRA1","VERSION_NO":1,"MOD_NO":0,"AUTH_STAT":"U","RECORD_STAT":"O","ONCE_AUTH":"N","MAKER_DT_STAMP":"Dec 6, 2018 4:19:10 PM","REMARKS":"account open","FILE_NAME":"NCAMSNewCustomers.xlsx","ERR_DESC":"Invalid Email Id$"}]);


	}

	

   });



 });




 </script>
    </div>
    
    <input type="hidden" class="form-control"  name="error"  id="error" value="${error}" >
     <input type="hidden" class="form-control"  name="screenname"  id="screenname"  value="${screenname}">
      <input type="hidden" class="form-control"  name="screen1"  id="screen1" value="${screen}" >
       <input type="hidden" class="form-control"  name="date1"  id="date1" value="${date}" >
        <input type="hidden" class="form-control"  name="maker1"  id="maker1" value="${maker}" >
										
																				
										
										
    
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
			 $("input[name=\"date\"]").daterangepicker({
				 locale: {
			            format: 'DD/MM/YYYY'
			        },
				 singleDatePicker: true,
				opens: "left"
				
			}); 
			
			
			
			
			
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