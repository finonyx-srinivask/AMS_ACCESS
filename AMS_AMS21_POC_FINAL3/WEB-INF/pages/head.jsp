<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@page import="org.springframework.validation.ObjectError"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="javax.servlet.http.HttpSession"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>

<script type="text/javascript">

$(function() {		
	
	
	$("#link1").click(function(){
		
		 
		 $("#loaderHidden").fadeTo(200, 1); 
   		document.getElementById('loader').style.display = "block";
		 
		 
	 });
	
	 $("#link2").click(function(){
		
		 
		 $("#loaderHidden").fadeTo(200, 1); 
  		document.getElementById('loader').style.display = "block";
		 
		 
	 }); 
/* $("#link3").click(function(){
		
		 
		 $("#loaderHidden").fadeTo(200, 1); 
  		document.getElementById('loader').style.display = "block";
		 
		 
	 });  */
$("#link4").click(function(){
	
	 
	 $("#loaderHidden").fadeTo(200, 1); 
		document.getElementById('loader').style.display = "block";
	 
	 
}); 
/* $("#link5").click(function(){
	
	 
	 $("#loaderHidden").fadeTo(200, 1); 
		document.getElementById('loader').style.display = "block";
	 
	 
}); 
$("#link6").click(function(){
	
	 
	 $("#loaderHidden").fadeTo(200, 1); 
		document.getElementById('loader').style.display = "block";
	 
	 
}); 
$("#link7").click(function(){
	
	 
	 $("#loaderHidden").fadeTo(200, 1); 
		document.getElementById('loader').style.display = "block";
	 
	 
}); 
$("#link8").click(function(){
	
	 
	 $("#loaderHidden").fadeTo(200, 1); 
		document.getElementById('loader').style.display = "block";
	 
	 
});  */
$("#link9").click(function(){
	
	 
	 $("#loaderHidden").fadeTo(200, 1); 
		document.getElementById('loader').style.display = "block";
	 
	 
}); 

$("#link10").click(function(){
	
	 
	 $("#loaderHidden").fadeTo(200, 1); 
		document.getElementById('loader').style.display = "block";
	 
	 
}); 	
/* $("#link11").click(function(){
	
	 
	 $("#loaderHidden").fadeTo(200, 1); 
		document.getElementById('loader').style.display = "block";
	 
	 
});  */
$("#link12").click(function(){
	
	 
	 $("#loaderHidden").fadeTo(200, 1); 
		document.getElementById('loader').style.display = "block";
	 
	 
}); 
	 
	 
	 
});


</script>




</head>


<body>

  <nav class="top1 navbar navbar-default navbar-fixed-top" role="navigation" style="margin-bottom: 0">
            <div class="navbar-header">
                <button type="button" class="navbar-toggle" data-toggle="collapse" data-target=".navbar-collapse">
                    <span class="sr-only">Toggle navigation</span>
                    <span class="icon-bar"></span>
                    <span class="icon-bar"></span>
                    <span class="icon-bar"></span>
                </button>
				 <a  href="index"><img src="images/logo.png" width="150px" align="top" style="float:left;"/> </a> 
              <!-- <a class="navbar-brand" href="index"> WelCome To Finonyx Admin Panel</a> -->
            </div>
            <!-- /.navbar-header -->
            <ul class="nav navbar-nav navbar-right">
			    <li class="dropdown">
			    <br>
	        		<a href="#" class="dropdown-toggle " data-toggle="dropdown"><img width="30px" src="images/logout.png"></a>
	        		<ul class="dropdown-menu">	
					<li class="dropdown-menu-header text-center">
							<strong></strong>
						</li> 
						 <c:set var="contextPath" value="${pageContext.request.contextPath}"/>
						<li class="m_2"><a href="${contextPath}/account/logout"><i class="fa fa-lock"></i> Logout</a></li>	
	        		</ul>
	      		</li>
			</ul>
			<!-- <form class="navbar-form navbar-right">
              <input type="text" class="form-control" value="Search..." onfocus="this.value = '';" onblur="if (this.value == '') {this.value = 'Search...';}">
            </form> -->
			<br>
           <div class="navbar-default sidebar" role="navigation">
           <div id ="loaderHidden">
<div id ="loader" class="spinner">
  <div class="bounce1"></div>
  <div class="bounce2"></div>
  <div class="bounce3"></div>
</div>
</div>
               <div class="sidebar-nav navbar-collapse">
                      <ul class="nav" id="side-menu">
                     
            <li>
                            <a href="#" class="Charg"><i class="fa fa-check-square-o nav_icon"></i>Charge<span class="fa arrow"></span></a>
                            <ul id="link1" class="nav nav-second-level">
                               
                              <li>
                                    <a  href="Charge" class="Charge_Details" >Details</a>
                                </li>
                             
								 <li>
                                    <a href="Charge_summary" class="ChargeSummary" >Summary</a>
                                </li>
                                
                           
                            </ul>
                            <!-- /.nav-second-level -->
                        </li>
             
             <li>
                            <a href="#" class="Customer"><i class="fa fa-check-square-o nav_icon"></i>Customer<span class="fa arrow"></span></a>
                            <ul id="link2" class="nav nav-second-level">
                               
                                <li>
                                    <a href="customermaintenance" class="CustomerDetails">Details</a>
                                  
                                </li>
                                <li>
                                    <a href="cust_summary" class="CustomerSummary">Summary</a>
                                  
                                </li>
                             
                            </ul>
                            <!-- /.nav-second-level -->
                        </li>
             
             <!--  <li>
                            <a href="#" class="Group"><i class="fa fa-check-square-o nav_icon"></i>Group<span class="fa arrow"></span></a>
                            <ul id="link3" class="nav nav-second-level">
                               
                                <li>
                                    <a href="GroupCreation" class="GroupDetails">Details</a>
                                  
                                </li>
                                <li>
                                    <a href="GroupSummary" class="GroupSummary">Summary</a>
                                  
                                </li>
                             
                            </ul>
                            /.nav-second-level
                        </li> -->
             
             
             <li>
                            <a href="#" class="Message"><i class="fa fa-check-square-o nav_icon"></i>Message<span class="fa arrow"></span></a>
                            <ul id="link4" class="nav nav-second-level">
                               
                                <li>
                                    <a href="messagemaintenance" class="MessageDetails">Details</a>
                                  
                                </li>
                                <li>
                                    <a href="message_summary" class="MessageSummary">Summary</a>
                                  
                                </li>
                             
                            </ul>
                            <!-- /.nav-second-level -->
                        </li>
                        
                          <!-- <li>
                            <a href="#" class="paym"><i class="fa fa-check-square-o nav_icon"></i>Payment<span class="fa arrow"></span></a>
                            <ul id="link5" class="nav nav-second-level">
                               
                              <li>
                                    <a href="Payment" class="Payment_Details">Details</a>
                                </li>
                             
								 <li>
                                    <a href="Payment_summary" class="PaymentSummary" >Summary</a>
                                </li>
                                
                           
                            </ul>
                            /.nav-second-level
                        </li> -->
                        <!--   <li>
                            <a href="#" class="Parameters"><i class="fa fa-check-square-o nav_icon"></i>Parameters<span class="fa arrow"></span></a>
                            <ul id="link6" class="nav nav-second-level">
                               
                              <li>
                                    <a href="propertylist.html" class="ParametersDetails">Details</a>
                                </li>
                             
								 <li>
                                    <a href="propertylist_summary.html"  class="ParametersSummary">Summary</a>
                                </li>
                                
                           
                            </ul>
                            /.nav-second-level
                        </li> -->
                        
                        <!--  <li>
                            <a href="#" class="Promotions"><i class="fa fa-check-square-o nav_icon"></i>Promotions<span class="fa arrow"></span></a>
                            <ul id="link7" class="nav nav-second-level">
                               
                                <li>
                                    <a href="promotions" class="PromotionsDetails">Details</a>
                                  
                                </li>
                                <li>
                                    <a href="promotion_summary" class="PromotionsSummary">Summary</a>
                                  
                                </li>
                             
                            </ul>
                            /.nav-second-level
                        </li> -->
                       
                      
             
             <!--  <li>
                            <a href="#" class="NonCustomers"><i class="fa fa-check-square-o nav_icon"></i>Prospects<span class="fa arrow"></span></a>
                            <ul id="link8" class="nav nav-second-level">
                               
                              <li>
                                    <a href="noncustomers" class="NonCustomersDetails">Details</a>
                                </li>
                             
								 <li>
                                    <a href="noncustomer_summary"  class="NonCustomersSummary">Summary</a>
                                </li>
                                
                           
                            </ul>
                            /.nav-second-level
                        </li> -->
                        
                        <li>
                            <a href="#" class="Role"><i class="fa fa-check-square-o nav_icon"></i>Role<span class="fa arrow"></span></a>
                            <ul id="link9" class="nav nav-second-level">
                               
                                <li>
                                    <a href="Roles" class="RoleDetails">Details</a>
                                  
                                </li>
                                <li>
                                    <a href="summary" class="RoleSummary">Summary</a>
                                  
                                </li>
                             
                            </ul>
                            <!-- /.nav-second-level -->
                        </li>
                           <li >
                             <a href="#" class="user"><i class="fa fa-check-square-o nav_icon"></i>User<span class="fa arrow"></span></a>
                           <ul id="link10" class="nav nav-second-level">
                               
                                <li>
                                    <a href="user_creation" class="userdetail">Details</a>
                                  
                                </li>
                                <li>
                                    <a href="user_summary" class="usersummary">Summary</a>
                                  
                                </li>
                                
                             
                            </ul>
                            <!-- /.nav-second-level -->
                        </li>
						
                       
                        <!-- <li>
                            <a href="#" class="Uploads"><i class="fa fa-check-square-o nav_icon"></i>Uploads<span class="fa arrow"></span></a>
                            <ul id="link11" class="nav nav-second-level">
                               
                                <li>
                                    <a href="uploads" class="UploadsDetails">Details</a>
                                  
                                </li>
                               <li>
                                    <a href="uploadserror" class="UploadsError">Error</a>
                                  
                                </li>
                             
                            </ul>
                            /.nav-second-level
                        </li> -->
                        
                          <li>
                            <a href="#"  class="Others"><i class="fa fa-check-square-o nav_icon"></i>Others<span class="fa arrow"></span></a>
                            <ul id="link12" class="nav nav-second-level">
                               
                              <li>
                                    <a href="changepassword" class="OthersChangePassword">Change Password</a>
                                </li>
                             <li>
                                    <a href="session_terminatn" class="OthersTerminateSession">Terminate User</a>
                                </li>
								 <li>
                                    <a href="AuditScreen" class="OthersApplicationAudit">Application Audit</a>
                                </li>
                                     <li>
                      <a href="Jobs" class="OthersJobs">Jobs</a>
                      </li>
                        <li>
                      <a href="Stats"class="OthersStatistics">Statistics</a>
                      </li>
                           
                            </ul>
                            <!-- /.nav-second-level -->
                        </li>
                   
                            </ul>
                            <!-- /.nav-second-level -->
                        
                </div>
                <!-- /.sidebar-collapse -->
            </div>
            <!-- /.navbar-static-side -->
        </nav>
 <div class = "container-fluid">
        <div class="row" >
             <nav class="navbar-static-top user_login"  style="margin-left:0px;margin-right:0px;">
             <div style="padding-left:3px;padding-right:3px;">
            <p  href="#"> Welcome ${username}<span style="float:right;">Last Login:${last_logging}</span></p>
            </div>
            </nav>
       </div>
       </div>