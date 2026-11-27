<%@ page language="java" contentType="text/html; charset=utf-8"
    pageEncoding="utf-8"%>
    <%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
 <%@ page import="java.util.List" %>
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
	
	<script type="text/javascript">
	$(document).ready(function() {
		$("#btn_SMS_Start").attr("disabled", true);
		$("#btn_SMS_Stop").attr("disabled", true);
		$("#lbl_SMS_Start").hide();
		$("#lbl_SMS_Stop").hide();
		$("#btn_NSMS_Start").attr("disabled", true);
		$("#btn_NSMS_Stop").attr("disabled", true);
		$("#lbl_NSMS_Start").hide();
		$("#lbl_NSMS_Stop").hide();
		$("#btn_EMAIL_Start").attr("disabled", true);
		$("#btn_EMAIL_Stop").attr("disabled", true);
		$("#lbl_EMAIL_Start").hide();
		$("#lbl_EMAIL_Stop").hide();
		$("#btn_NEMAIL_Start").attr("disabled", true);
		$("#btn_NEMAIL_Stop").attr("disabled", true);
		$("#lbl_NEMAIL_Start").hide();
		$("#lbl_NEMAIL_Stop").hide();
		$("#btn_APP_Start").attr("disabled", true);
		$("#btn_APP_Stop").attr("disabled", true);
		$("#lbl_APP_Start").hide();
		$("#lbl_APP_Stop").hide();
		$("#btn_EXTERNAL_Start").attr("disabled", true);
		$("#btn_EXTERNAL_Stop").attr("disabled", true);
		$("#lbl_EXTERNAL_Start").hide();
		$("#lbl_EXTERNAL_Stop").hide();
		$("#btn_DCT_Start").attr("disabled", true);
		$("#btn_DCT_Stop").attr("disabled", true);
		$("#lbl_DCT_Start").hide();
		$("#lbl_DCT_Stop").hide();
		$("#btn_MCP_Start").attr("disabled", true);
		$("#btn_MCP_Stop").attr("disabled", true);
		$("#lbl_MCP_Start").hide();
		$("#lbl_MCP_Stop").hide();
	
		$("#btn_SMS_Start").click(function(){
			
			 $.post('jobs.web', {
				 action:"SMS START"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		$("#btn_SMS_Start").attr("disabled", true);
		    	    		}
		    	    	else{
		    	    		
		    	    	}
		    	    	
		    	    }); 
			
			 
			 
		});
		
		$("#btn_SMS_Stop").click(function(){
			
			 $.post('jobs.web', {
				 action:"SMS STOP"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		$("#btn_SMS_Stop").attr("disabled", true);
		    	    		}
		    	    	else{
		    	    		
		    	    	}
		    	    	
		    	    }); 
			
			
		});
		$("#btn_EMAIL_Start").click(function(){
			
			 $.post('jobs.web', {
				 action:"EMAIL START"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		$("#btn_EMAIL_Start").attr("disabled", true);
		    	    		}
		    	    	else{
		    	    		
		    	    	}
		    	    	
		    	    }); 
		  
			
		});
	
		$("#btn_EMAIL_Stop").click(function(){
			
			 $.post('jobs.web', {
				 action:"EMAIL STOP"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		$("#btn_EMAIL_Stop").attr("disabled", true);
		    	    		}
		    	    	else{
		    	    		
		    	    	}
		    	    	
		    	    }); 
			 
			 
		});
		
		
		
		$("#btn_APP_Start").click(function(){
			
			 $.post('jobs.web', {
				 action:"APP START"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		$("#btn_APP_Start").attr("disabled", true);
		    	    		}
		    	    	else{
		    	    		
		    	    	}
		    	    	
		    	    }); 
			  
			 
		});
		
		$("#btn_APP_Stop").click(function(){
			
			 $.post('jobs.web', {
				 action:"APP STOP"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		$("#btn_APP_Stop").attr("disabled", true);
		    	    		}
		    	    	else{
		    	    		
		    	    	}
		    	    	
		    	    }); 
			
			
		});


		$("#btn_EXTERNAL_Start").click(function(){
			 
			 $.post('jobs.web', {
				 action:"EXTERNAL START"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		$("#btn_EXTERNAL_Start").attr("disabled", true);
		    	    		}
		    	    	else{
		    	    			
		    	    	}
		    	    	
		    	    });
			
			
		});
		
		$("#btn_EXTERNAL_Stop").click(function(){
			
			 $.post('jobs.web', {
				 action:"EXTERNAL STOP"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		$("#btn_EXTERNAL_Stop").attr("disabled", true);
		    	    		}
		    	    	else{
		    	    		
		    	    	}
		    	    	
		    	    }); 
			 
			 
		});
		$("#btn_NSMS_Start").click(function(){
			
			 $.post('jobs.web', {
				 action:"NSMS START"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		$("#btn_NSMS_Start").attr("disabled", true);
		    	    		}
		    	    	else{
		    	    		
		    	    	}
		    	    	
		    	    }); 
			 
			
			 
			 
		});
		
		$("#btn_NSMS_Stop").click(function(){
			 
			 $.post('jobs.web', {
				 action:"NSMS STOP"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		$("#btn_NSMS_Stop").attr("disabled", true);
		    	    		}
		    	    	else{
		    	    		
		    	    	}
		    	    	
		    	    }); 
			 
			 
		});
		
		$("#btn_NEMAIL_Start").click(function(){
			
			 $.post('jobs.web', {
				 action:"NEMAIL START"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		$("#btn_NEMAIL_Start").attr("disabled", true);
		    	    		}
		    	    	else{
		    	    		
		    	    	}
		    	    	
		    	    }); 
			
			
		});
	
		$("#btn_NEMAIL_Stop").click(function(){
			
			 $.post('jobs.web', {
				 action:"NEMAIL STOP"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		$("#btn_NEMAIL_Stop").attr("disabled", true);
		    	    		}
		    	    	else{
		    	    		
		    	    	}
		    	    	
		    	    }); 
			 
			 
			
			 
		});
		$("#btn_MCP_Start").click(function(){
			
			 $.post('jobs.web', {
				 action:"MCP START"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		$("#btn_MCP_Start").attr("disabled", true);
		    	    		}
		    	    	else{
		    	    		
		    	    	}
		    	    	
		    	    }); 
			 
		});
	
		$("#btn_MCP_Stop").click(function(){
			
			 $.post('jobs.web', {
				 action:"MCP STOP"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		$("#btn_MCP_Stop").attr("disabled", true);
		    	    		}
		    	    	else{
		    	    		
		    	    	}
		    	    	
		    	    }); 
			 
			
			
			 
		});
		$("#btn_DCT_Start").click(function(){
			 
			 $.post('jobs.web', {
				 action:"DCT START"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		$("#btn_DCT_Start").attr("disabled", true);
		    	    		}
		    	    	else{
		    	    		
		    	    	}
		    	    	
		    	    }); 
			
			
		});
	
		$("#btn_DCT_Stop").click(function(){
			
			 $.post('jobs.web', {
				 action:"DCT STOP"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		$("#btn_DCT_Stop").attr("disabled", true);
		    	    		}
		    	    	else{
		    	    		
		    	    	}
		    	    	
		    	    }); 
			 
			 
		});
		$("#btn_SMS_REFRESH").click(function(){
	
	 		
			 $.post('jobs.web', {
				 action:"SMS REFRESH"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{ 
		    	    		//alert(response);
		    	    		 var obj = JSON.parse(response);
		    	    		 $("#sms_noof_jobs").html(""); 
			    	    	 $("#sms_noof_jobs").html(obj.P_COUNT); 
			    	    	 if(obj.P_START == "Y")
			    	    		 {
			    	    	    $("#btn_SMS_Start").attr("disabled", false);
		    	    			/* $("#btn_SMS_Stop").attr("disabled", true); */
		    	    			$("#lbl_SMS_Start").hide();
		    	    			$("#lbl_SMS_Stop").show();
			    	    		 }
			    	    	 if(obj.P_STOP == "Y")
		    	    		 {
		    	    	    $("#btn_SMS_Stop").attr("disabled", false);
	    	    			/* $("#btn_SMS_Stop").attr("disabled", false); */
	    	    			$("#lbl_SMS_Start").show();
	    	    			$("#lbl_SMS_Stop").hide();
		    	    		 }
			    	    	
		    	    		 } 
		    	     	else{
		    	    		$("#sms_noof_jobs").html(""); 
		    	    		$("#sms_noof_jobs").html(response);
		    	    		
		    	     	}
		    	    	
		    	    }); 
		});
		
		$("#btn_EMAIL_REFRESH").click(function(){
			
			 $.post('jobs.web', {
				 action:"EMAIL REFRESH"
		    	    }, function(response) {
		    	    	
		    	    	if(response != 0)
		    	    		{
		    	    		//alert(response);
		    	    		var obj = JSON.parse(response); 
		    	    		
		    	    		 $("#email_noof_jobs").html(""); 
			    	    	 $("#email_noof_jobs").html(obj.P_COUNT);
			    	    	 if(obj.P_START == 'Y')
			    	    		 {
			    	    	    $("#btn_EMAIL_Start").attr("disabled", false);
		    	    			/* $("#btn_EMAIL_Stop").attr("disabled", true); */
		    	    			$("#lbl_EMAIL_Start").hide();
		    	    			$("#lbl_EMAIL_Stop").show();
			    	    		 }
			    	    	 if(obj.P_STOP == 'Y')
		    	    		 {
		    	    	    /* $("#btn_EMAIL_Start").attr("disabled", true); */
	    	    			$("#btn_EMAIL_Stop").attr("disabled", false);
	    	    			$("#lbl_EMAIL_Start").show();
	    	    			$("#lbl_EMAIL_Stop").hide();
		    	    		 }
			    	    	
		    	    		}
		    	    	else{
		    	    	 	$("#email_noof_jobs").html(""); 
		    	    		$("#email_noof_jobs").html(response);
		    	    		
		    	    	}
		    	    	
		    	    }); 
		});
		
		$("#btn_APP_REFRESH").click(function(){
			
			$.post('jobs.web', {
				 action:"APP REFRESH"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		//alert(response);
		    	    		var obj = JSON.parse(response); 
		    	    		 $("#app_noof_jobs").html(""); 
			    	    	 $("#app_noof_jobs").html(obj.P_COUNT);
			    	    	 if(obj.P_START == 'Y')
			    	    		 {
			    	    	    $("#btn_APP_Start").attr("disabled", false);
		    	    			/* $("#btn_APP_Stop").attr("disabled", true); */
		    	    			$("#lbl_APP_Start").hide();
		    	    			$("#lbl_APP_Stop").show();
			    	    		 }
			    	    	 if(obj.P_STOP == 'Y')
		    	    		 {
		    	    	    /* $("#btn_APP_Start").attr("disabled", true); */
	    	    			$("#btn_APP_Stop").attr("disabled", false);
	    	    			$("#lbl_APP_Start").show();
	    	    			$("#lbl_APP_Stop").hide();
		    	    		 }
			    	    	
		    	    		}
		    	    	else{
		    	    		 $("#app_noof_jobs").html(""); 
			    	    	 $("#app_noof_jobs").html(response);
			    	    	
			 		 	 		
		    	    	}
		    	    	
		    	    }); 
		});
		
		$("#btn_EXTERNAL_REFRESH").click(function(){
			
			 $.post('jobs.web', {
				 action:"EXTERNAL REFRESH"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		var obj = JSON.parse(response); 
		    	    		 $("#external_noof_jobs").html(""); 
			    	    	 $("#external_noof_jobs").html(obj.P_COUNT);
			    	    	 if(obj.P_START == 'Y')
			    	    		 {
			    	    	    $("#btn_EXTERNAL_Start").attr("disabled", false);
		    	    			/* $("#btn_EXTERNAL_Stop").attr("disabled", true); */
		    	    			$("#lbl_EXTERNAL_Start").hide();
		    	    			$("#lbl_EXTERNAL_Stop").show();
			    	    		 }
			    	    	 if(obj.P_STOP == 'Y')
		    	    		 {
		    	    	    /* $("#btn_EXTERNAL_Start").attr("disabled", true); */
	    	    			$("#btn_EXTERNAL_Stop").attr("disabled", false);
	    	    			$("#lbl_EXTERNAL_Start").show();
	    	    			$("#lbl_EXTERNAL_Stop").hide();
		    	    		 }
			    	    	 
		    	    		}
		    	    	else{
		    	    		 $("#external_noof_jobs").html(""); 
			    	    	 $("#external_noof_jobs").html(response);
			    	    	
		    	    	}
		    	    	
		    	    }); 
		});
		$("#btn_NSMS_REFRESH").click(function(){
			
			 $.post('jobs.web', {
				 action:"NSMS REFRESH"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		var obj = JSON.parse(response); 
		    	    		 $("#nsms_noof_jobs").html(""); 
			    	    	 $("#nsms_noof_jobs").html(obj.P_COUNT);
			    	    	 if(obj.P_START == 'Y')
			    	    		 {
			    	    	    $("#btn_NSMS_Start").attr("disabled", false);
		    	    			/* $("#btn_NSMS_Stop").attr("disabled", true); */
		    	    			$("#lbl_NSMS_Start").hide();
		    	    			$("#lbl_NSMS_Stop").show();
			    	    		 }
			    	    	 if(obj.P_STOP == 'Y')
		    	    		 {
		    	    	    /* $("#btn_NSMS_Start").attr("disabled", true); */
	    	    			$("#btn_NSMS_Stop").attr("disabled", false);
	    	    			$("#lbl_NSMS_Start").show();
	    	    			$("#lbl_NSMS_Stop").hide();
		    	    		 }
			    	    	
		    	    		}
		    	    	else{
		    	    		 $("#nsms_noof_jobs").html(""); 
			    	    	 $("#nsms_noof_jobs").html(response);
			    	    	
		    	    	}
		    	    	
		    	    }); 
		});
		$("#btn_NEMAIL_REFRESH").click(function(){
			
			 $.post('jobs.web', {
				 action:"NEMAIL REFRESH"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		var obj = JSON.parse(response); 
		    	    		 $("#nemail_noof_jobs").html(""); 
			    	    	 $("#nemail_noof_jobs").html(obj.P_COUNT);
			    	    	 if(obj.P_START == 'Y')
			    	    		 {
			    	    	    $("#btn_NEMAIL_Start").attr("disabled", false);
		    	    			/* $("#btn_NEMAIL_Stop").attr("disabled", true); */
		    	    			$("#lbl_NEMAIL_Start").hide();
		    	    			$("#lbl_NEMAIL_Stop").show();
			    	    		 }
			    	    	 if(obj.P_STOP == 'Y')
		    	    		 {
		    	    	    /* $("#btn_NEMAIL_Start").attr("disabled", true); */
	    	    			$("#btn_NEMAIL_Stop").attr("disabled", false);
	    	    			$("#lbl_NEMAIL_Start").show();
	    	    			$("#lbl_NEMAIL_Stop").hide();
		    	    		 }
			    	    	
		    	    		}
		    	    	else{
		    	    		 $("#nemail_noof_jobs").html(""); 
			    	    	 $("#nemail_noof_jobs").html(response);
			    	    	
		    	    	}
		    	    	
		    	    }); 
		});
		$("#btn_MCP_REFRESH").click(function(){
			
			 $.post('jobs.web', {
				 action:"MCP REFRESH"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		var obj = JSON.parse(response); 
		    	    		 $("#mcp_noof_jobs").html(""); 
			    	    	 $("#mcp_noof_jobs").html(obj.P_COUNT);
			    	    	 if(obj.P_START == 'Y')
			    	    		 {
			    	    	    $("#btn_MCP_Start").attr("disabled", false);
		    	    			/* $("#btn_MCP_Stop").attr("disabled", true); */
		    	    			$("#lbl_MCP_Start").hide();
		    	    			$("#lbl_MCP_Stop").show();
			    	    		 }
			    	    	 if(obj.P_STOP == 'Y')
		    	    		 {
		    	    	    /* $("#btn_MCP_Start").attr("disabled", true); */
	    	    			$("#btn_MCP_Stop").attr("disabled", false);
	    	    			$("#lbl_MCP_Start").show();
	    	    			$("#lbl_MCP_Stop").hide();
		    	    		 }
			    	    	
		    	    		}
		    	    	else{
		    	    		 $("#mcp_noof_jobs").html(""); 
			    	    	 $("#mcp_noof_jobs").html(response);
			    	    	 
		    	    	}
		    	    	
		    	    }); 
		});
		$("#btn_DCT_REFRESH").click(function(){
			
			 $.post('jobs.web', {
				 action:"DCT REFRESH"
		    	    }, function(response) {
		    	    	if(response != 0)
		    	    		{
		    	    		var obj = JSON.parse(response); 
		    	    		 $("#dct_noof_jobs").html(""); 
			    	    	 $("#dct_noof_jobs").html(obj.P_COUNT);
			    	    	 if(obj.P_START == 'Y')
			    	    		 {
			    	    	    $("#btn_DCT_Start").attr("disabled", false);
		    	    			/* $("#btn_DCT_Stop").attr("disabled", true); */
		    	    			$("#lbl_DCT_Start").hide();
		    	    			$("#lbl_DCT_Stop").show();
			    	    		 }
			    	    	 if(obj.P_STOP == 'Y')
		    	    		 {
		    	    	    /* $("#btn_DCT_Start").attr("disabled", true); */
	    	    			$("#btn_DCT_Stop").attr("disabled", false);
	    	    			$("#lbl_DCT_Start").show();
	    	    			$("#lbl_DCT_Stop").hide();
		    	    		 }
			    	    	 
		    	    		}
		    	    	else{
		    	    		 $("#dct_noof_jobs").html(""); 
			    	    	 $("#dct_noof_jobs").html(response);
			    	    	 
		    	    	}
		    	    	
		    	    }); 
		});
		
	});
</script>

<style>
table>thead>tr>th 
{
text-align: center;
word-wrap: break-word;
} 
td { 
text-align: center !important; 
vertical-align:middle !important;
word-wrap: break-word;
font-weight: 500;
}
.table td, .table>tbody>tr>td, .table>tbody>tr>th, .table>tfoot>tr>td, .table>tfoot>tr>th, .table>thead>tr>td, .table>thead>tr>th
{
padding: 8px !important;
}
 .left
{
text-align:left !important;
}  
tr,td:first-child
{
text-align:left !important;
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
                        
					<li class="sidebar-item active">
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
							 <li class="sidebar-item active"><a class="sidebar-link" href="Jobs">Jobs</a></li>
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
							Jobs
						</h1>
						<nav aria-label="breadcrumb">
							<ol class="breadcrumb">
								<li class="breadcrumb-item"><a href="#">Others</a></li>
								<li class="breadcrumb-item active" aria-current="page">Jobs</li>
							</ol>
						</nav>
					</div>
					<div class="row">
						<div class="col-12 col-xl-12">
							<div class="card">
								<div class="card-header">
									<h5 class="card-title">Jobs</h5>
									
									 
								</div>
								
								<div class="card-body">
								
									<form action="jobs" name="Job" method="post" >
									
									<div class="table-responsive">
								<table class=" table  col-md-12" cellspacing="0"
									border=0 width="100%" style="overflow-x: auto;">
									<!-- <table style="overflow:hidden;"> -->
									<thead>
										<tr style="overflow-x: auto; background-color: #3177b4; color: #ffffff;">
											<th class="left">Job Name</th>
											<th class="center">Job Start</th>
											<th class="center">Job Stop</th>
											<th class="center">Job Status</th>
											<th class="center">Job Refresh</th>
											<th class="center">Jobs Count</th>
										</tr>
									</thead>

									<tbody>
										<tr>
											<td class="left"> Transactional SMS</td>
											<td>
												<button type="button" id="btn_SMS_Start" name="action"
													class="btn btn-primary" VALUE="SMS START" style="padding-left: 17px; padding-right: 17px;">Start</button>
											</td>
											<td>
													<button type="button" id="btn_SMS_Stop" name="action"
														class="btn btn-primary" VALUE="SMS STOP"
														style="padding-left: 20px; padding-right: 20px;">Stop</button>
											</td>
											<td >
											
													<span id="lbl_SMS_Start" style="color: green;" >Running</span>
												<span id="lbl_SMS_Stop" style="color: red;" >Stopped</span>
											</td>
											<td>
													<button type="button" id="btn_SMS_REFRESH" name="action"
														class="btn btn-primary" VALUE="SMS REFRESH"
														style="padding-left: 10px; padding-right: 10px;">Refresh</button>

											</td>
											<td class="center">
												 <span id="sms_noof_jobs" ></span> 
											</td>

										</tr>

										<tr>
											<td >
												Transactional Email
													
											</td>
											<td>
													<button type="button" id="btn_EMAIL_Start" name="action"
														class="btn btn-primary" VALUE="EMAIL START" style="padding-left: 17px; padding-right: 17px;">Start</button>
											</td>
											<td>
													<button type="button" id="btn_EMAIL_Stop" name="action"
														class="btn btn-primary" VALUE="EMAIL STOP"
														style="padding-left: 20px; padding-right: 20px;">Stop</button>

											</td>
											<td>
											
													<span id="lbl_EMAIL_Start" style="color: green;" >Running</span>
													<span id="lbl_EMAIL_Stop" style="color: red;" >Stopped</span> 
													
												
											</td>
											<td>
													<button type="button" id="btn_EMAIL_REFRESH" name="action"
														class="btn btn-primary" VALUE="EMAIL REFRESH"
														style="padding-left: 10px; padding-right: 10px;">Refresh</button>

											</td>
											<td class="center">
												<span  id="email_noof_jobs"></span>
											</td>

										</tr>

										<tr>
											<td >
												
												Transactional Push
												
											</td>
											<td>
												
													<button type="button" id="btn_APP_Start" name="action"
														class="btn btn-primary" VALUE="APP START" style="padding-left: 17px; padding-right: 17px;">Start</button>

											</td>
											<td>
													<button type="button" id="btn_APP_Stop" name="action"
														class="btn btn-primary" VALUE="APP STOP"
														style="padding-left: 20px; padding-right: 20px;">Stop</button>

											</td>
											<td>
													<span id="lbl_APP_Start" style="color: green;">Running</span>
												<span id="lbl_APP_Stop" style="color: red;" >Stopped</span>
												
											</td>
											<td>
													<button type="button" id="btn_APP_REFRESH" name="action"
														class="btn btn-primary" VALUE="APP REFRESH"
														style="padding-left: 10px; padding-right: 10px;">Refresh</button>

											</td>
											<td class="center"><span id="app_noof_jobs"></span></td>

										</tr>
										<tr>
											<td >Transactional External</td>
											<td>
													<button type="button" id="btn_EXTERNAL_Start" name="action"
														class="btn btn-primary" VALUE="EXTERNAL START" style="padding-left: 17px; padding-right: 17px;">Start</button>
											</td>
											<td>
													<button type="button" id="btn_EXTERNAL_Stop" name="action"
														class="btn btn-primary" VALUE="EXTERNAL STOP"
														style="padding-left: 20px; padding-right: 20px;">Stop</button>
											</td>
											<td>
													<span id="lbl_EXTERNAL_Start" style="color: green;">Running</span>
													<span id="lbl_EXTERNAL_Stop" style="color: red;" >Stopped</span> 
												
											</td>
											<td>
													<button type="button" id="btn_EXTERNAL_REFRESH"
														name="action" class="btn btn-primary"
														VALUE="EXTERNAL REFRESH"
														style="padding-left: 10px; padding-right: 10px;">Refresh</button>

											</td>
											<td class="center">
											<span id="external_noof_jobs"></span>
											</td>


										</tr>
										<tr>
											<td >Non Transactional SMS</td>
											<td>
													<button type="button" id="btn_NSMS_Start" name="action"
														class="btn btn-primary" VALUE="SMS START" style="padding-left: 17px; padding-right: 17px;">Start</button>
											</td>
											<td>
													<button type="button" id="btn_NSMS_Stop" name="action"
														class="btn btn-primary" VALUE="SMS STOP"
														style="padding-left: 20px; padding-right: 20px;">Stop</button>
											</td>
											<td>
													<span id="lbl_NSMS_Start" style="color: green;">Running</span>
													<span id="lbl_NSMS_Stop" style="color: red;" >Stopped</span> 
												
											</td>
											<td>
													<button type="button" id="btn_NSMS_REFRESH"
														name="action" class="btn btn-primary"
														VALUE="SMS REFRESH"
														style="padding-left: 10px; padding-right: 10px;">Refresh</button>

											</td>
											<td class="center">
											<span id="nsms_noof_jobs"></span>
											</td>


										</tr>
										<tr>
											<td >Non Transactional Email</td>
											<td>
													<button type="button" id="btn_NEMAIL_Start" name="action"
														class="btn btn-primary" VALUE="EMAIL START" style="padding-left: 17px; padding-right: 17px;">Start</button>
											</td>
											<td>
													<button type="button" id="btn_NEMAIL_Stop" name="action"
														class="btn btn-primary" VALUE="EMAIL STOP"
														style="padding-left: 20px; padding-right: 20px;">Stop</button>
											</td>
											<td>
													<span id="lbl_NEMAIL_Start" style="color: green;">Running</span>
													<span id="lbl_NEMAIL_Stop" style="color: red;" >Stopped</span> 
												
											</td>
											<td>
													<button type="button" id="btn_NEMAIL_REFRESH"
														name="action" class="btn btn-primary"
														VALUE="EMAIL REFRESH"
														style="padding-left: 10px; padding-right: 10px;">Refresh</button>

											</td>
											<td class="center">
											<span id="nemail_noof_jobs"></span>
											</td>


										</tr>
                                         <tr>
											<td>Monthly Charge Posting</td>
											<td>
													<button type="button" id="btn_MCP_Start" name="action"
														class="btn btn-primary" VALUE="MCP" style="padding-left: 17px; padding-right: 17px;">Start</button>
											</td>
											<td>
													<button type="button" id="btn_MCP_Stop" name="action"
														class="btn btn-primary" VALUE="MCP"
														style="padding-left: 20px; padding-right: 20px;">Stop</button>
											</td>
											<td>
													<span id="lbl_MCP_Start" style="color: green;">Running</span>
													<span id="lbl_MCP_Stop" style="color: red;" >Stopped</span> 
												
											</td>
											<td>
													<button type="button" id="btn_MCP_REFRESH"
														name="action" class="btn btn-primary"
														VALUE="MCP REFRESH"
														style="padding-left: 10px; padding-right: 10px;">Refresh</button>

											</td>
											<td class="center">
											<span id="mcp_noof_jobs"></span>
											</td>


										</tr>
										<tr>
											<td>Daily Charge Tracking</td>
											<td>
													<button type="button" id="btn_DCT_Start" name="action"
														class="btn btn-primary" VALUE="DCT START" style="padding-left: 17px; padding-right: 17px;">Start</button>
											</td>
											<td>
													<button type="button" id="btn_DCT_Stop" name="action"
														class="btn btn-primary" VALUE="DCT STOP"
														style="padding-left: 20px; padding-right: 20px;">Stop</button>
											</td>
											<td >
													<span id="lbl_DCT_Start" style="color: green;">Running</span>
													<span id="lbl_DCT_Stop" style="color: red;" >Stopped</span> 
												
											</td>
											<td>
													<button type="button" id="btn_DCT_REFRESH"
														name="action" class="btn btn-primary"
														VALUE="DCT REFRESH"
														style="padding-left: 10px; padding-right: 10px;">Refresh</button>

											</td>
											<td class="center">
											<span id="dct_noof_jobs"></span>
											</td>


										</tr>
									</tbody>
								</table>
							</div>
							
							
							
							
							  <input type="hidden" id="emailstop" value="" /> 
							<input type="hidden" id="emailstart" value="" /> 
							<input type="hidden" id="smsstop" value=""/> 
							<input type="hidden" id="smsstart" value="" /> 
							<input type="hidden" id="appstop" value="" /> 
							<input type="hidden" id="appstart" value="" /> 
							<input type="hidden" id="externalstop" value="" /> 
							<input type="hidden" id="externalstart" value="" /> 
							<input type="hidden" id="nemailstop" value="" /> 
							<input type="hidden" id="nemailstart" value="" /> 
							<input type="hidden" id="nsmsstop" value=""/> 
							<input type="hidden" id="nsmsstart" value="" /> 
							<input type="hidden" id="SMS_JOB" value="" /> 
							<input type="hidden" id="EMAIL_JOB" value="" /> 
							<input type="hidden" id="EXTERNAL_JOB" value="" /> 
							<input type="hidden" id="APP" value="" />
									
										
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


