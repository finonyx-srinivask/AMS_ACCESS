<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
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
	$(document).ready(function() {
		/* var JobStatus_jsp=$("#JobStatus_jsp").val();
		if(JobStatus_jsp=="N")
			{
			 $("#btnStop").attr("disabled", true);
			 $("#btnStop").css("color", "grey");
				$("#lblStop").show();
				$("#lblStart").hide();		
			}
		if(JobStatus_jsp=="Y")
		{
			$("#btnStart").attr("disabled", true);
			$("#btnStart").css("color", "grey");
			$("#lblStart").show();
			$("#lblStop").hide();	
		} */
		// SMS
		sessionStorage.removeItem("SessionName1");
		sessionStorage.removeItem("SessionName2");
		sessionStorage.removeItem("SessionName3");
		sessionStorage.removeItem("SessionName4");
		sessionStorage.removeItem("SessionName5");
		var SMS_JOB = $("#SMS_JOB").val();
		if (SMS_JOB == "FALSE") {
			$("#btn_SMS_Stop").attr("disabled", true);
			$("#btn_SMS_Stop").css("color", "grey");
			$("#lbl_SMS_Stop").show();
			$("#lbl_SMS_Start").hide();
		}
		if (SMS_JOB == "TRUE") {
			$("#btn_SMS_Start").attr("disabled", true);
			$("#btn_SMS_Start").css("color", "grey");
			$("#lbl_SMS_Start").show();
			$("#lbl_SMS_Stop").hide();
		}
		//OD
		var OD_JOB = $("#OD_JOB").val();
		if (OD_JOB == "N") {
			$("#btn_OD_Stop").attr("disabled", true);
			$("#btn_OD_Stop").css("color", "grey");
			$("#lbl_OD_Stop").show();
			$("#lbl_OD_Start").hide();
		}
		if (OD_JOB == "Y") {
			$("#btn_OD_Start").attr("disabled", true);
			$("#btn_OD_Start").css("color", "grey");
			$("#lbl_OD_Start").show();
			$("#lbl_OD_Stop").hide();
		}
		//EMAIL
		var EMAIL_JOB = $("#EMAIL_JOB").val();
		if (EMAIL_JOB == "FALSE") {
			$("#btn_EMAIL_Stop").attr("disabled", true);
			$("#btn_EMAIL_Stop").css("color", "grey");
			$("#lbl_EMAIL_Stop").show();
			$("#lbl_EMAIL_Start").hide();
		}
		if (EMAIL_JOB == "TRUE") {
			$("#btn_EMAIL_Start").attr("disabled", true);
			$("#btn_EMAIL_Start").css("color", "grey");
			$("#lbl_EMAIL_Start").show();
			$("#lbl_EMAIL_Stop").hide();
		}
		
		
		//temporarily
		var APP = $("#APP").val();
		if (APP == "FALSE") {
			$("#btn_APP_Stop").attr("disabled", true);
			$("#btn_APP_Stop").css("color", "grey");
			$("#lbl_APP_Stop").show();
			$("#lbl_APP_Start").hide();
		}
		if (APP == "TRUE") {
			$("#btn_APP_Start").attr("disabled", true);
			$("#btn_APP_Start").css("color", "grey");
			$("#lbl_APP_Start").show();
			$("#lbl_APP_Stop").hide();
		}
		
		//DAILY ALERT
		var DLYAL_JOB = $("#DLYAL_JOB").val();
		if (DLYAL_JOB == "N") {
			$("#btn_DLYAL_Stop").attr("disabled", true);
			$("#btn_DLYAL_Stop").css("color", "grey");
			$("#lbl_DLYAL_Stop").show();
			$("#lbl_DLYAL_Start").hide();
		}
		if (DLYAL_JOB == "Y") {
			$("#btn_DLYAL_Start").attr("disabled", true);
			$("#btn_DLYAL_Start").css("color", "grey");
			$("#lbl_DLYAL_Start").show();
			$("#lbl_DLYAL_Stop").hide();
		}
	});

</script>

<style>	
th, td {
    padding: 15px;
    text-align: left;
    /* text-align:center; */
}


table{
    width:500px;
    border-collapse: collapse;
/*     margin-left:0px; */
} 
table, td, th {    
    border: 0px solid #ddd !important;
}


table tr td {
	/* padding: 8px; */
	border: 0px solid #eee !important;
	width: 50px;
	word-wrap: break-word;
/* 	text-align : left; */
}		
</style>

</head>
<body>
<div id="wrapper">
     <!-- Navigation -->
           <jsp:include page="/WEB-INF/pages/head.jsp"/>
             <!-- Navigation -->
        <div id="page-wrapper">
       <%--   <div class = "container-fluid">
         <div class="row" >
             <nav class="navbar-static-top user_login"  style="margin-left:0px;margin-right:0px;">
             <div style="padding-left:3px;padding-right:3px;">
            <p  href="#"> Welcome ${username}<span style="float:right;">Last Login:${last_logging}</span></p>
            </div>
            </nav>
       </div>
       </div> --%>
        <div class="graphs">
   <!--main page code starts here -->

  <div class="container-fluid">
	
	<form action="jobs" name="Job" method="post" class="form-horizontal">
	  <nav class="navbar-static-top screenhead"  >
     <br>
	<h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Jobs</h3>
	</nav>
	<br><br><br><br>
		 <div class="TopSpacechangepwd">
								<div class="table-responsive " style="border:none;">
									<table style="overflow:hidden;">
										<tbody>
											<tr>
												<td>
												<div class="form-group">
												<label class="control-label" ><font size="3">SMS</font> </label>
												</div>
												</td>
												
												<td>
												<div class="form-group">
												 <button type="submit"  id="btn_SMS_Start"  name="action" class="btn btn-primary" VALUE="SMS START" >START</button>

													</div></td>
												<td>
												<div class="form-group">
												<button type="submit"  id="btn_SMS_Stop"  name="action" class="btn btn-primary" VALUE="SMS STOP" style="padding-left:20px;padding-right:20px;">STOP</button>

													</div></td>
												<td>
												<div class= "form-group">
												<label id="lbl_SMS_Start" style="color: green;" class="control-label"><font size="3">Running</font></label> 
												<label id="lbl_SMS_Stop" style="color: red;" class="control-label"><font size="3">Stopped</font></label>
												</div>
												</td>
											</tr>
								
											<tr>
												<td>
												<div class="form-group">
												<label class="control-label"><font size="3">EMAIL</font> </label>
												</div>
												</td>
												<td>
												<div class="form-group">
												 <button type="submit"  id="btn_EMAIL_Start"  name="action" class="btn btn-primary" VALUE="EMAIL START" >START</button>
										
												</div>
												</td>
												<td>
												<div class="form-group">
												 <button type="submit"  id="btn_EMAIL_Stop"  name="action" class="btn btn-primary" VALUE="EMAIL STOP" style="padding-left:20px;padding-right:20px;">STOP</button>
												
												</div>
												</td>
												<td>
												<div class="form-group">
												<label id="lbl_EMAIL_Start" style="color: green;" class="control-label"><font size="3">Running</font></label> 
												<label id="lbl_EMAIL_Stop" style="color: red;" class="control-label"><font size="3" >Stopped</font></label>
												</div>
												</td>
											</tr>
											
											<tr>
												<td>
												<div class="form-group">
												<label class="control-label"><font size="3">APP</font></label>
												</div>
												</td>
												<td>
												<div class="form-group">
												 <button type="submit"  id="btn_APP_Start"  name="action" class="btn btn-primary" VALUE="APP START" >START</button>
												
													</div></td>
												<td>
												<div class="form-group">
												 <button type="submit"  id="btn_APP_Stop"  name="action" class="btn btn-primary" VALUE="APP STOP" style="padding-left:20px;padding-right:20px;">STOP</button>

													</div></td>
												<td>
												<div class="form-group">
												<label id="lbl_APP_Start" style="color: green;" class="control-label"><font size="3">Running</font></label> <label
													id="lbl_APP_Stop" style="color: red;" class="control-label"><font size="3">Stopped</font></label>
													</div>
													</td>
											</tr>
											
										</tbody>
									</table>
									<input type="hidden" id="SMS_JOB" value="${SMS_JOB}">
									<input type="hidden" id="OD_JOB" value="${OD_JOB}">
									<input type="hidden" id="EMAIL_JOB" value="${EMAIL_JOB}">
									<input type="hidden" id="DLYAL_JOB" value="${DLYAL_JOB}">
									<input type="hidden" id="APP" value="${APP}">
							
								</div>
							</div>

		</form>
	
</div>
    
      <!--main page code ends here -->
		</div>
       </div>
      <!-- /#page-wrapper -->
 
    <!-- /#wrapper -->
    <!-- Bootstrap Core JavaScript -->
    <script src="js/bootstrap.min.js"></script>
	    	    <script type="text/javascript">
$(document).ready(function(){
	$("#side-menu").metisMenu({
	    	    		   activeClass: 'active'
		});
	    	    	
	    	     	$("a.Others").addClass('active'); 
	    	     	$("a.OthersJobs").addClass('active'); 
	    	    		
});
	</script>
	
	
</body>
</html>
