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

		   	
		   	var a=$('#actno').val();
		   	if(a != "" && a != null)
		   		{
		   	 setTimeout(function(){  document.getElementById("accountnumber").value =a; }, 600);
		   		}
		   	var b=$('#media1').val();
		   	if(b != "" && b != null)
		   		{
		   	 setTimeout(function(){  document.getElementById("media").value =b; }, 600);
		   		}
		   	var c=$('#day1').val();
		   	if(c != "" && c != null)
		   		{
		   	 setTimeout(function(){  document.getElementById("day").value =c; }, 600);
		   		}
			var d=$('#month1').val();
		   	if(d != "" && d != null)
		   		{
		   	 setTimeout(function(){  document.getElementById("month").value =d; }, 600);
		   		}
			var e=$('#year1').val();
		   	if(e != "" && e != null)
		   		{
		   	 setTimeout(function(){  document.getElementById("year").value =e; }, 600);
		   		}
		});
	 
	 function MakerEither()
		{
			var accountnumber = $("#accountnumber").val();
			/* alert(accountnumber); */
			if(accountnumber == '')
				{
               alert("Filed Account number is mandatory");
               return false;
				}
			else{
				return true;
			}
		}
    </script>
<style>
.right1{
text-align:right;
}	
.form-control
{
padding:4px 2px;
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
					<li  class="sidebar-item active">
						<a href="#ChargeStatement" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Charge Statement</span>
              </a>
						<ul id="ChargeStatement" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item active"><a class="sidebar-link" href="ChargeStatement">Statement</a></li>
							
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
							Charge Statement
						</h1>
						<nav aria-label="breadcrumb">
							<ol class="breadcrumb">
								<li class="breadcrumb-item"><a href="#">Charge Statement</a></li>
								<li class="breadcrumb-item active" aria-current="page">Statement</li>
							</ol>
						</nav>
					</div>
					<div class="row">
						<div class="col-12 col-xl-12">
							<div class="card">
								<div class="card-header">
									<h5 class="card-title">Charge Statement</h5>
									
								</div>
								
								<div class="card-body">
								
									<form method="post" action="ChargeStatementPost">
									
									<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Account Number</label>
											
											<input type="text" class="form-control"  name="accountnumber"  id="accountnumber" onkeypress="return event.charCode >= 48 && event.charCode <= 57" value="" style="padding:4px 10px;" >
											
										</div>
										</div>
										
										 <div class="col-sm-1 col-xs-2  LoVicon"  >
	               
	                                      </div>
	                  
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Media</label><label style="color: red;padding-left:10px;">*</label>
											 <select class="form-control" id="media" name="media"  >
                                               <option value="SMS">SMS</option>
                                                  <option value="EMAIL">EMAIL</option>
                                                   <option value="PUSH">PUSH</option>
                                                    </select>
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2  LoVicon"  >
										 </div>
										
										<div class="col-sm-4 col-xs-12">
										<div class="form-group">
										
											<label class="form-label">Charge Cycle</label>
											
											<div class="row" >
											
											<div class="col-sm-1.5 col-xs-3" style="padding-left:15px;" >
											 <select class="form-control" id="day" name ="day" >
                                            <option value="23" >23</option>
                                             </select>
                                             </div>
                                           
                                            
                                            <div class="col-sm-1.5 col-xs-3">
                                            <select class="form-control" id="month" name ="month" >
                                            <option value="JAN">JAN</option>
                                           <option value="FEB">FEB</option>
                                             <option value="MAR">MAR</option>
                                              <option value="APR">APR</option>
                                                <option value="MAY">MAY</option>
                                                 <option value="JUN">JUN</option>
                                                 <option value="JUL">JUL</option>
                                                 <option value="AUG">AUG</option>
                                                 <option value="SEP">SEP</option>
                                                  <option value="OCT">OCT</option>
                                                  <option value="NOV">NOV</option>
                                                   <option value="DEC">DEC</option>
                                                  </select>  
                                                   </div>
                                                   
                                                   
                                                     <div class="col-sm-1.5 col-xs-3" > 
                                                       <select class="form-control" id="year" name ="year" > 
                                                         <option value="2020">2020</option>
                                                     <option value="2021">2021</option>
                                                    <option value="2022">2022</option>
                                                    <option value="2023">2023</option>
                                                    <option value="2024">2024</option>
                                                     <option value="2025">2025</option>
                                                   <option value="2026">2026</option>
      
                                                   </select>
                                                   </div>
                                                  
											</div>
										</div>
										</div>
										
										
										
									
										
										
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
                                       

	  <button  class="btn btn-primary" type="submit" name="action" id="Clear" value="Clear"  style="padding-left:10px;padding-right:10px;"  >Clear</button>
      <button  class="btn btn-primary" type="submit" name="action" id="search" value="Search"  style="padding-left:10px;padding-right:10px;"  onclick="return MakerEither();">Search</button>
      </div>
      </div>
      
      </div>
      
   
      
      <input type="hidden" id="actno" value="${actno}" />
     <input type="hidden" id="media1" value="${media1}" />
     <%-- <input type="hidden" id="charge_date1" value="${charge_date1}" /> --%>
     <input type="hidden" id="day1" value="${day}" />
     <input type="hidden" id="month1" value="${month}" />
     <input type="hidden" id="year1" value="${year}" />
      
      <jsp:include page="/WEB-INF/views/includes/header.jsp"/> 

   <h4><u>Charge Details </u></h4>
   
   <table id="example1" class="display" cellspacing="0" border=0  style="overflow-x:auto;background-color:#336bbd;">
				<thead>
					<tr style="color:#ffffff;" >
                        <th>Ext Ref No</th>
                        <th>Account Currency</th>
                         <th>Account Branch</th>
                         <th>Count</th>
                         <th>Total Charge</th>
                         <th>Collected Amount</th>
                        <th>Balance Amount</th>
                        <th>Posted Date</th>
					</tr>
				</thead>
			</table>
			
			<br>
			 <h4><u>Daily Count</u></h4>
			 
			 <table id="example" class="display" cellspacing="0" border=0  style="overflow-x:auto;background-color:#336bbd;">
				<thead>
					<tr style="color:#ffffff;" >
                        <th>Media</th>
                         <th>Alert Category</th>
                         <th>Account Number</th>
                         <th>Alert Count</th>
                         <th>Statement Date</th>
                        <th>Charge Date</th>
					</tr>
				</thead>
			</table>
     
					
										
									
										
									</form>
									
								</div>
							</div>
						</div>
						
						
					</div>

				</div>
			</main>
			
		</div>

	</div>
	
<script type="text/javascript">
	
$(document).ready(function(){
	
	var data =eval('${summary}');
	//alert(data);
	var table = $('#example').DataTable( {
		"oLanguage": {
			"sEmptyTable": "No data available"
			},
		 "data": data,
		  "columns": [
		    { "mData": "MEDIA",sDefaultContent: ''},
		    { "mData": "ALERT_CATEGORY",sDefaultContent: '' },
		    { "mData": "AC_NO",className: "right",sDefaultContent: ''},
		    { "mData": "ALERT_COUNT",className: "right1",sDefaultContent: ''},
		    { "mData": "STMT_DATE",sDefaultContent: ''},
		    { "mData": "CHG_DATE",sDefaultContent: ''}
		    ],
		  "paging":true,
		  
		});
	
	var data1 =eval('${summary1}');
	//alert(data);
	var table = $('#example1').DataTable( {
		"oLanguage": {
			"sEmptyTable": "No data available"
			},
		 "data": data1,
		  "columns": [
		    { "mData": "EXT_REF_NO",sDefaultContent: ''},
		    { "mData": "AC_CCY",sDefaultContent: ''},
		    { "mData": "AC_BRANCH",sDefaultContent: '' },
		    { "mData": "ALERT_COUNT",className: "right1",sDefaultContent: ''},
		    { "mData": "TOTAL_CHARGE",className: "right1",sDefaultContent: ''},
		    { "mData": "COLLECTED_AMOUNT",className: "right1",sDefaultContent: ''},
		    { "mData": "BALANCE_AMOUNT",className: "right1",sDefaultContent: ''},
		    { "mData": "POSTED_DATE",sDefaultContent: ''}
		    ],
		  "paging":true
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