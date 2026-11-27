<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="javax.servlet.http.HttpSession"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title>Alert Management System</title>
<link rel="icon" href="images/logo.png" type="image/png" size="16x16">
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<meta name="keywords" content="Finonyx" />
<script type="application/x-javascript">
	 addEventListener("load", function() { setTimeout(hideURLbar, 0); }, false); function hideURLbar(){ window.scrollTo(0,1); } 
</script>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css">
 <!-- Bootstrap Core CSS -->
<link href="css/bootstrap.min.css" rel='stylesheet' type='text/css' />
<!-- Custom CSS -->
<link href="css/style.css" rel='stylesheet' type='text/css' />
<!-- Graph CSS -->
<link href="css/lines.css" rel='stylesheet' type='text/css' />
<!-- jQuery -->
<script src="js/jquery.min.js"></script>
<!----webfonts--->
<link href='http://fonts.googleapis.com/css?family=Roboto:400,100,300,500,700,900' rel='stylesheet' type='text/css'>
<!---//webfonts--->  
<!-- Nav CSS -->
<link href="css/custom.css" rel="stylesheet">
<!-- Metis Menu Plugin JavaScript -->
<script src="js/metisMenu.min.js"></script>
<script src="js/custom.js"></script>
<!-- Graph JavaScript -->
<script src="js/d3.v3.js"></script>
<script src="js/rickshaw.js"></script>
      
	<script type="text/javascript">
 
    </script>
<style>
table tr th {
padding: 15px;
font-size: 0.85em;
    color: #ffffff;
    text-align:center;
    line-height: 1.42857143;
}	
</style>
</head>
<body>
<div id="wrapper">
     <!-- Navigation -->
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
	        			<a href="#" class="dropdown-toggle" data-toggle="dropdown"><img width="30px" src="images/logout.png"></a>
	        		<ul class="dropdown-menu">	
					<li class="dropdown-menu-header text-center">
							<strong></strong>
						</li> 
						 <c:set var="contextPath" value="${pageContext.request.contextPath}"/>
						<li class="m_2"><a href="${contextPath}/account/logout.html"><i class="fa fa-lock"></i> Logout</a></li>	
	        		</ul>
	      		</li>
			</ul>
			<!-- <form class="navbar-form navbar-right">
              <input type="text" class="form-control" value="Search..." onfocus="this.value = '';" onblur="if (this.value == '') {this.value = 'Search...';}">
            </form> -->
			<br>
           <div class="navbar-default sidebar" role="navigation">
                 <div class="sidebar-nav navbar-collapse">
                      <ul class="nav" id="side-menu">
             
                           <li>
                             <a href="#" ><i class="fa fa-check-square-o nav_icon"></i>User<span class="fa arrow"></span></a>
                           <ul class="nav nav-second-level">
                               
                                <li>
                                    <a href="user_creation" >Details</a>
                                  
                                </li>
                                <li>
                                    <a href="user_summary">Summary</a>
                                  
                                </li>
                                
                             
                            </ul>
                            <!-- /.nav-second-level -->
                        </li>
						<li>
                            <a href="#"><i class="fa fa-check-square-o nav_icon"></i>Customer<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                                <li>
                                    <a href="customermaintenance">Details</a>
                                  
                                </li>
                                <li>
                                    <a href="cust_summary">Summary</a>
                                  
                                </li>
                             
                            </ul>
                            <!-- /.nav-second-level -->
                        </li>
						<li>
                            <a href="#"><i class="fa fa-check-square-o nav_icon"></i>Message<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                                <li>
                                    <a href="messagemaintenance">Details</a>
                                  
                                </li>
                                <li>
                                    <a href="message_summary">Summary</a>
                                  
                                </li>
                             
                            </ul>
                            <!-- /.nav-second-level -->
                        </li>
						<li>
                            <a href="#" ><i class="fa fa-check-square-o nav_icon"></i>Role<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                                <li>
                                    <a href="Roles" >Details</a>
                                  
                                </li>
                                <li>
                                    <a href="summary" class="side">Summary</a>
                                  
                                </li>
                             
                            </ul>
                            <!-- /.nav-second-level -->
                        </li>
                         <!--  <li>
                            <a href="#"><i class="fa fa-check-square-o nav_icon"></i>Promotions<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                                <li>
                                    <a href="promotions">Details</a>
                                  
                                </li>
                                <li>
                                    <a href="promotion_summary">Summary</a>
                                  
                                </li>
                             
                            </ul>
                            /.nav-second-level
                        </li> -->
                      <!--   <li>
                            <a href="#" ><i class="fa fa-check-square-o nav_icon"></i>Group<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                                <li>
                                    <a href="GroupCreation">Details</a>
                                  
                                </li>
                                <li>
                                    <a href="GroupSummary" >Summary</a>
                                  
                                </li>
                             
                            </ul>
                            /.nav-second-level
                        </li>
                        <li>
                            <a href="#" ><i class="fa fa-check-square-o nav_icon"></i>Parameters<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                              <li>
                                    <a href="propertylist.html" >Details</a>
                                </li>
                             
								 <li>
                                    <a href="propertylist_summary.html"  >Summary</a>
                                </li>
                                
                           
                            </ul>
                            /.nav-second-level
                        </li>
                        <li>
                            <a href="#" ><i class="fa fa-check-square-o nav_icon"></i>Prospects<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                              <li>
                                    <a href="noncustomers"  >Details</a>
                                </li>
                             
								 <li>
                                    <a href="noncustomer_summary" >Summary</a>
                                </li>
                                
                           
                            </ul>
                            /.nav-second-level
                        </li>
                        <li>
                            <a href="#" ><i class="fa fa-check-square-o nav_icon"></i>Uploads<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                                <li>
                                    <a href="uploads" >Details</a>
                                  
                                </li>
                               <li>
                                    <a href="uploadserror">Error</a>
                                  
                                </li>
                             
                            </ul>
                            /.nav-second-level
                        </li> -->
                          <li>
                            <a href="#"  class="side"><i class="fa fa-check-square-o nav_icon"></i>Others<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                              <li>
                                    <a href="changepassword">Change Password</a>
                                </li>
                             <li>
                                    <a href="session_terminatn">Terminate Session</a>
                                </li>
								 <li>
                                    <a href="AuditScreen" class=" ">Application Audit</a>
                                </li>
                                              <li>
                      <a href="Jobs">Jobs</a>
                      </li>
                        <li>
                      <a href="Stats" class="side">Statistics</a>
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
        <div id="page-wrapper">
         <div class = "container-fluid">
         <div class="row">
             <nav class="navbar-static-top user_login"  style="margin-left:0px;margin-right:0px;">
             <div style="padding-left:3px;padding-right:3px;">
            <p  href="#"> Welcome ${username}<span style="float:right;">Last Login:${last_logging}</span></p>
            </div>
            </nav>
             <%-- <div style="border-bottom:3px solid black;margin:5px;"><p> Welcome ${user_id}<span style="float:right">Last Login Date Is :${last_logging}</span></p></div> --%>
       </div>
       </div>
        <div class="graphs">
   <!--main page code starts here -->
   
   <div class="container-fluid">
<form class="form-group" action="Stats" method="get">
 <nav class="navbar-static-top screenhead"  >
     <br>
 <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Statistics Confirm</h3>
    </nav>
     <br><br><br><br>
 <!-- text fields div starts here -->
  <div class="TopSpacechangepwd">
  <label style="color:green;padding-top:7px;font-size:16px;" class="control-label" id = "">&nbsp;${mess}</label>
<%--      <b> ${mess}</b> --%>
<br>
   <button type ="submit" id="add"  name="action" class ="btn btn-primary" value="Ok" style="padding-left:29px;padding-right:29px;margin-left:40px;" >Ok</button>  
  
  </div>
  </form>  
  </div>
   
   
   
      <!--main page code ends here -->
		</div>
       </div>
      <!-- /#page-wrapper -->
   </div> 
    <!-- /#wrapper -->
    <!-- Bootstrap Core JavaScript -->
    <script src="js/bootstrap.min.js"></script>
	    	    <script type="text/javascript">
$(document).ready(function(){
    $(".nav a").click(function(){
		  $("a").removeClass("side");
		  $(this).addClass("side");
		});
});
	</script>
	
	
</body>
</html>
