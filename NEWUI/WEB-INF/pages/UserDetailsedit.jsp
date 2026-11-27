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
	
<!-- Custom CSS -->
 <link href="css/style.css" rel='stylesheet' type='text/css' /> 
	<title>Alert Management System</title>
 
	<link href="css/modern.css" rel="stylesheet">  
	
	<script src="js/settings.js"></script>
 
 <script src="js/app.js"></script> 
	
	<!-- END SETTINGS -->
	
	<script type="text/javascript">
	
	$(document).ready(function(){
		
	  	 
		 $('#user_id').prop('readonly', 'readonly');
		 $('#name').prop('readonly', 'readonly');
		 $('#email').prop('readonly', 'readonly');
		 $('#address').prop('readonly', 'readonly');
		 $('#city').prop('readonly', 'readonly');
		 $('#zipcode').prop('readonly', 'readonly');
		 $('#disabled_reason').prop('readonly', 'readonly');
		 $('#ROLE_ID').prop('readonly', 'readonly');
		 
		 $('#mobile_no').prop('readonly', 'readonly');
		 $('#alt_mobile_no').prop('readonly', 'readonly');
	  
		  $('#user_status').prop('disabled', 'disabled');
		  $('#record_stat').prop('disabled', 'disabled');
		  $('#home_branch').prop('disabled', 'disabled');
		$("#OK").click(function(){
    	   	var id_delete=$("#grplist1").val();
    	   	/* var userid = document.getElementById("user_id").value; */
    	  //  alert(id_delete);
    	    if(id_delete!=''){

    	   		window.location="user_details_Edit_delete?user_details_id="+id_delete;
    	    }else{
    	    	alert("Select the Version and Mod for deletion");
    	    	return false;
    	    }

    	});

			 $("#delete").click(function(){
				 var id=$("#searched_id").val();
				// alert("click");
				 var userid = document.getElementById("user_id").value;
			    $.post('user_detailsdelete.web', {
		    	    id:id,
		    	    userid:userid
		    	    }, function(response) {

		    	    var select = $('#grplist1');
		    	    select.find('option').remove();
		    	      $('<option>').val("").text(" Select The Version Mod ").appendTo(select);


		    	   $.each(response, function(index, value) {


		    	    	  $('<option>').val(value.ids).text(value.version).appendTo(select);

		    	  });
		    	    });
				});
			 });





		function div_close()
		{
			$("#user").fadeOut(200);
		document.getElementById('abcdefg').style.display = "none";
		$("html").removeClass("htmlcss");
			return true;
		}
    function div_show() {
    	$("#user").fadeTo(200, 1);
    		document.getElementById('abcdefg').style.display = "block";
    		 $("html").addClass("htmlcss");
    		}
    $(document).ready(function() {

    	  $(function() {
    	 $("#delete").click(function() {
    	   $("#backhidden4").fadeTo(200, 1);
    	   $("html").addClass("htmlcss");
    	 });
    	 $("#close").click(function() {
    	   $("#backhidden4").fadeOut(200);
    	 });
    	});
    	$("#Execute").hide();


    	  $("#auth").hide();
    	   $("#copy").hide();
    		 $("#delete").hide();
    		 $("#modify").hide();
    		   $("#align").hide();
    	  	   $("#align1").hide();
    	  	   $("#align2").hide();
    	  	   $("#save1").hide();
    	  	   $("#save").hide();
    	  	   $("#modify").hide();
    	  	   $("#delete").hide();
    	  	   $("#copy").hide();
    	  	   $("#Clear").hide();
    	  	 //  $("#back1").show();
    	  	   $("#auth").hide();
    	  	   $("#l_view").hide();
    	  	 $("#l_view").hide();
    	  	 $("#n").hide();
    	  	 /* $("#back1").hide(); */
  		   $("#back").hide();


    	  	$("#Status").prop('disabled', 'disabled');

    	  	  if(document.getElementById("allbrnacess").value=="Y")
    	  	 {
			  $("input[name='allbranchacess']").prop('checked', true);
			  }
		   	else
			 {
			  $("input[name='allbranchacess']").prop('checked', false);
			 }
    	  	 /*  if(document.getElementById("allbrnacess").value=="Y")
    	  		  {

    	  		  } */
			$('#auto_auth').prop('disabled', true);
			$('#allbranchacess').prop('disabled', true);

    	  	   $("#execute_query").hide();
    	  	 //user_status1
    	  	document.getElementById("record_stat").value= 	document.getElementById("record_status1").value;
    	  	/* document.getElementById("home_branch").value= 	document.getElementById("home_branch1").value; */
    	  	document.getElementById("user_status").value= 	document.getElementById("status1").value;
    		document.getElementById("auto_auth").value= 	document.getElementById("auto").value;
    	 var val=document.getElementById("query1").value;
  	    var p=document.getElementById("copy_val").value;
  	   var p1=document.getElementById("auth_val").value;
  	   var p2=document.getElementById("del").value;
  	   var p3=document.getElementById("update").value;
 if(p=='1'){

	$("#copy").show();
}else{
	$("#copy").hide();
}

  	 var p5=document.getElementById("previous_c").value;
	   var p6=document.getElementById("next_c").value;
	   var p7=document.getElementById("latest_c").value;
	   var p8=document.getElementById("initial_c").value;
	   var p9=document.getElementById("id").value;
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
/*    if(p8!=''){
	  // alert(p8);
	   $("#initail").show();
	   $("#initail").attr('disabled',false);

	   }else{ $("#initail").show();
		   $("#initail").attr('disabled','disabled');
	   }
	    */

  	   if(val=="query1"){


  	   		    if(p==1){
  	   				// alert("p loop");
  	   				// $("#back1").show();
  	   				 $("#copy").show();
  	   			    			 }
  	   		  if(p1==1){
  	   			   //alert("p1 loop");
  	   			  $("#auth").show();
  	   		   }
  	   	if(p2==1){
  	   		 //alert("p2 loop");
  	   		 $("#delete").show();
  	   		   }
  	   	if(p3==1){
  	   		//alert("p3 loop");
  	   		 $("#modify").show();
  	   	}
  	   }

		   var q1=document.getElementById("nback").value;

			if(q1=="backvalue")
				{
				$("#back").show();
				$("#back1").hide();

				}
			var userid = document.getElementById("user_id").value;
  	 $('#previous').click(function(){
  		if(q1=="backvalue")
  		window.location="User_details_Edit?id="+p5+"~0";
  		else
  			window.location="User_details_Edit?id="+p5;

  	 });
  	 $('#next').click(function(){
  		if(q1=="backvalue")
   		window.location="User_details_Edit?id="+p6+"~0";
  		else
  			window.location="User_details_Edit?id="+p6;

   	 });
  	 $('#latest').click(function(){
  		if(q1=="backvalue")
   		window.location="User_details_Edit?id="+p7+"~0";
  		else
  			window.location="User_details_Edit?id="+p7;

   	 });
   	 $('#initail').click(function(){
   		if(q1=="backvalue")
    		window.location="User_details_Edit?id="+p8+"~0";
   		else
   			window.location="User_details_Edit?id="+p8;

    	 });
   	  $('#copy').click(function(){
   		// alert("copy");

   		//to clear label values
	  document.getElementById("sl").innerHTML = "";

   		 $("#n").hide();
   		 $("#modify").hide();
   		 $("#delete").hide();
   		 $("#auth").hide();
   		 $("#copy").hide();
   		 $("#save").hide();

   		$("#back1").hide();

 	  	$('#auto_auth').prop('disabled', false);
 	  	$('#allbranchacess').prop('disabled', false);
 	  	$("#Status").prop('disabled', false);
 	  	$("#ROLE_ID").prop('disabled', false);

 	  	   $('#form :input[type="text"]').attr("readonly", false);


 	  	   $('#form :input[type="number"]').attr("readonly", false);
   	 });


  	 $('#back1').click(function(){


  		window.location="user_creation";
  	 });
  	$('#auth').click(function(){
  		// alert("AUTH");
   		 $("#n").hide();
   		 $("#modify").hide();
   		 $("#delete").hide();
   		 $("#auth").hide();
   		  $("#copy").hide();
   		 $("#save").show();

	  	   $('#form :input[type="text"]').attr("readonly", false);
	  	 $('#record_status').prop('disabled', false);
	  	   $('#form :input[type="number"]').attr("readonly", false);

   	 });
	 $('#save').click(function(){

	   		 $("#n").hide();
	   		 $("#modify").hide();
	   		 $("#delete").hide();
	   		 $("#auth").hide();
	   		  $("#copy").hide();
	   		 $("#save").show();
	   		 $('#record_status').prop('disabled', false);

	 	  	   $('#form :input[type="text"]').attr("readonly", false);

	 	  	   $('#form :input[type="number"]').attr("readonly", false);

	 	  	// alert(p10);

	   	 });

  	 $('#modify').click(function(){

  		//to clear label values
  		 document.getElementById("sl").innerHTML = "";


  		 	$('#auto_auth').prop('disabled', false);
  		 	$('#allbranchacess').prop('disabled', false);
  			$("#back1").show();
  			$("#back").hide();


  		$('#form :input[type="text"]').attr("readonly", false);
  		 $('#user_id').prop('disabled',true);
  		 $('#disabled_reason').attr("readonly", true);
		 $('#form :input[type="number"]').attr("readonly", false);

		  $('#ROLE_ID').prop('disabled',true);
		  $('#user_status').prop('disabled', false);
		  $('#record_stat').prop('disabled', false);
		  $('#home_branch').prop('disabled', true);
		  $("#n").hide();
 		 $("#modify").hide();
 		 $("#delete").hide();
 		 $("#auth").hide();
 		  $("#copy").hide();
 		 $("#save").show();
 		/* $("#lov").show(); */


  		// alert("modify");
    	 });


  	/* $("#lov").click(function(){


		 document.getElementById('mapping1').style.display = "block";
 		  $.get('roleajaxfetch', {

	       }, function(response) {
	    	   var select = $('#nethu2');
	    	   select.find('td').remove();
	    	   if(response=="")
	    		   {
	    		   document.getElementById('mapped9').value ="No data available";

	    		   document.getElementById('error').style.display="block";
	    		   document.getElementById('nethu2').style.display = "none";
	    		   }

		       response.forEach(function(data) {

		    	   document.getElementById('error').style.display="none";
		    	   document.getElementById('mapping1').style.display = "block";
		    	   if(data.description != undefined)
	    		   {
				   var new_row=
					   "<table><tr><td ><input class='roleid1'  name='' type='text'  value='"+data.role_id+"' style='padding-left:5px;width:100%;' readonly></td><td ><input class='roledesc'  name='' type='text'  value='"+data.description+"' style='padding-left:5px;width:100%;' readonly></td></tr></table>";
	    		   }
		    	   else{
		    		   var new_row=
						   "<table><tr><td ><input class='roleid1'  name='' type='text'  value='"+data.role_id+"' style='padding-left:5px;width:100%;' readonly></td><td ><input class='roledesc'  name='' type='text'  value='' style='padding-left:5px;width:100%;' readonly></td></tr></table>";
		    	   }
					$("#nethu2").append(new_row);


		    	   });
		       });
	 });
  	 $('#nethu2').on( 'click', '.roleid1', function (e) {
			var val = $(this).closest('tr').find('.roleid1').val();
			 document.getElementById("ROLE_ID").value=val;
			$("#backhidden1").fadeOut(200);
			document.getElementById('abc1').style.display = "none";
			 $("html").removeClass("htmlcss");

			});
  	 $('#nethu2').on( 'click', '.roledesc', function (e) {
			var val = $(this).closest('tr').find('.roleid1').val();
			 document.getElementById("ROLE_ID").value=val;
			$("#backhidden1").fadeOut(200);
			document.getElementById('abc1').style.display = "none";
			 $("html").removeClass("htmlcss");

			}); */
     });

    </script>
    <script>
function myFunction() {
	//alert("hai");
	 $('#user_id').prop('disabled',false);
}

function emailvalidation(){
	 var user_email=document.getElementById("email").value;
	 var mailformat = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
		+ "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";

	   if(!user_email.match(mailformat) && user_email!='')  {
		 alert("Please enter the valid Email Address");
		 document.getElementById("email").value="";
        return false;
	}else{
		 return true;
	}
}
$(function() {

	




});

</script>

<style>
table tr th {
    text-align:center;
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
					<li class="sidebar-item active">
						<a href="#user" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">User</span>
              </a>
						<ul id="user" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item active"><a class="sidebar-link" href="user_creation">Details</a></li>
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
							User Details
						</h1>
						<nav aria-label="breadcrumb">
							<ol class="breadcrumb">
								<li class="breadcrumb-item"><a href="#">User</a></li>
								<li class="breadcrumb-item active" aria-current="page">User Details</li>
							</ol>
						</nav>
					</div>
					<div class="row">
						<div class="col-12 col-xl-12">
							<div class="card">
								<div class="card-header">
									<h5 class="card-title">User Details</h5>
									
									<input type="hidden" id="id_delete" name="id_delete" />

                                     <input type="hidden" id="id" name="id" value="${id}">
                                     <input type="hidden" value="" name="action" id="AuthType" />
	                                 <input type="hidden" class="form-control" id="query1" value="${query1}" name="query">
	                                 <input type="hidden" id="t_status"  value="${status}" name="t_status">
                                     <input type="hidden" id="user_type" name="user_type" value="${user_type}">
                                     
                                      <input type="hidden" class="form-control" id="query" value="${query}" name="query">
	  <input type="hidden" class="form-control" id="copy_val" value="${copy}" name="copy_val">
	   <input type="hidden" class="form-control" id="del" value="${del}" name="del">
	    <input type="hidden" class="form-control" id="auth_val" value="${auth1}" name="auth_val">
	    <input type="hidden" class="form-control" id="view" value="${view}" name="view">
	     <input type="hidden" class="form-control" id="create" value="${create}" name="create">
	  <input type="hidden" class="form-control" id="update" value="${update}" name="update">
	  <input type="hidden" class="form-control" id="role" value="${role_id}" name="role">
         <input type="hidden" class="form-control" id="previous_c" value="${previous}" name="previous_c">
	  <input type="hidden" class="form-control" id="next_c" value="${next}" name="next_c">
	   <input type="hidden" class="form-control" id="latest_c" value="${latest_id}" name="latest_c">
	  <input type="hidden" class="form-control" id="initial_c" value="${initial_id}" name="initial_c">
                                     
           <input type="hidden" class="form-control" id="searched_id" value="${searched_id}" name="searched_id">
	  <input type="hidden" class="form-control" id="record_status1" value="${record_status}" name="record_status1">
	   <input type="hidden" class="form-control" id="home_branch1" value="${home_branch1}" name="home_branch1">
	    <input type="hidden" class="form-control" id="status1" value="${user_status1}" name="status1">
	      <input type="hidden" class="form-control" id="role1" value="${role1}" name="role1">
	   <input type="hidden" class="form-control" id="onceauth" value="${once_auth}" name="onceauth">

	 <input type="hidden" class="form-control" id="auto" value="${auto_auth}" name="auto">
 		<input type="hidden" id="allbrnacess" value="${AllBranch}"/>
 		<input type="hidden" class="form-control" id="nback" value="${bshow}" name="nback">                           
                                 
                                     
								</div>
								
								<div class="card-body">
								
								 <form action="User_details_modifying" method="post" onsubmit="myFunction()">	
									
									 <button type="button"  id="n"  name="n" class="btn btn-primary" value="New">New</button>
		  		<button type="button"  id="back1"  name="back" class="btn btn-primary" value="Cancel" >Cancel</button>
		   <button type="button"  id="back"  onclick="location.href='user_summary'"    name="back" class="btn btn-primary"  >Back</button>
	<input type="button"  id="Execute"  name="Execute" class="btn btn-primary" value="Execute" style="margin-left:5px;">
 		<input type="submit" id="save"  name="act"  class="btn btn-primary" value="Save" style="margin-left:5px;">
 		<input type="submit" id="copy"  name="act"  class="btn btn-primary" value="Copy" style="margin-left:5px;">
<!--    		<input type="submit" id="save1"  name="action" class="btn btn-primary" value="Save" style="margin-left:5px;">
 -->
 
 <input type="button"  id="modify"  name="act" class="btn btn-primary" value="Modify" style="margin-left:5px;">
  		<input type="submit"  id="auth"  name="act" class="btn btn-primary" value="Authorize" style="margin-left:5px;">
 <input type="button"  id="delete" onclick="div_show()" name="act" class="btn btn-primary" value="Delete" style="margin-left:5px;" />
 		<label style="color:green;padding-top:7px;" class="control-label" id="sl">&nbsp;${successmessge}</label>
       <label style="color:red;padding-top:7px;" class="control-label" id="error">&nbsp;${error}</label>
 
 		<br><br>
 		
 		<div id="backhidden4">
             <div id="abcdefg">
 <button type="button"  id="close" onclick="div_close()"  name="action" class="btn btn-primary" value="close" style="float:right;"><i class="fa fa-times" ></i></button>
  <br><br>
        <div class="row " style="padding-left:50px;padding-right:50px;">
    <div class="col-sm-12" >
    <div class="form-group" style = "text-align:center;" >

       <label class="" for="pwd" style="color:white;">Version Mod</label>
       <br>
        </div>
        <div class="form-group" >
      <div class="">
          <select class="form-control" id="grplist1" name="grplist1">
      </select>
      </div>
   </div>
     <div class="form-group">
    <div class="" style = "text-align:center;" >
    <br>
    <button type = "button"  name="action" value="Ok" id="OK"  class = "btn btn-primary" style="padding-left:29px;padding-right:29px;">Ok</button>
      </div>
      </div>
      </div>
   </div>
  </div>
  </div>
 						<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">User ID</label><label style="color: red;padding-left:10px;">*</label>
											
											 <input type="text" class="form-control" id="user_id"  name="user_id" value="${user_id1}"  onkeypress="return AvoidSpace(event)" required>
											
										</div>
										</div>
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Name</label><label style="color: red;padding-left:10px;">*</label>
											
											  <input type="text" class="form-control" id="name"  name="name" value="${name}" required>
											
										</div>
										</div>
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Email</label><label style="color: red;padding-left:10px;">*</label>
											
											   <input type="text" class="form-control" id="email"  name="user_email" value="${mail}" onkeyup="this.value = this.value.toLowerCase();" onblur="emailvalidation()" required>
											
										</div>
										</div>
										
										 <div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Mobile Number</label><label style="color: red;padding-left:10px;">*</label>
											
											<input type="number"  onkeypress="return event.charCode >= 48 && event.charCode <= 57"  class="form-control" id="mobile_no"  name="mobile_no" value="${mbl_no}" required placeholder="">
											
										</div>
										</div>
										
										</div>
										
										<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Telephone No</label>
											
											 <input type="number" onkeypress="return event.charCode >= 48 && event.charCode <= 57"   class="form-control" id="alt_mobile_no"  name="telephone_no" value="${telpn_no}">
											
										</div>
										</div>
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Address</label>
											
											 <input type="text"  class="form-control" id="address"  name="address" value="${address}">
											
										</div>
										</div>
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Status</label>
											
											 <select  name="user_status" id="user_status" required class="form-control"  >
                                             <option value="" >Select the status</option>
                                             <option value="E">Enable</option>
                                             <option value="D">Disable</option>
                                            </select>
											
										</div>
										</div>
										
										 <div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">City</label>
											
											 <input type="text" class="form-control" id="city"  name="city" value="${city}">
											
										</div>
										</div>
										
										</div>
										
										<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Role ID</label><label style="color: red;padding-left:10px;">*</label>
											
											 <input type="text" class="form-control" id="ROLE_ID"  name="user_role"  value="${role1}" required>
											
										</div>
										
										</div>
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Zipcode</label>
											
											  <input type="text" class="form-control" id="zipcode"  name="zipcode" value="${zipcode}">
											
										</div>
										</div>
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Record Status</label>
											
											<select  name="record_stat" id="record_stat" required class="form-control" >
                                            <option value="" >Select</option>
                                            <option value="O">Open</option>
                                            <option value="C">Close</option>
                                            </select>
											
										</div>
										</div>
										
										 <div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Disabled Reason</label>
											
											  <input type="text" class="form-control" id="disabled_reason"  name="disabled_reason" value="${disabled_reasn}">
											
										</div>
										</div>
										
										</div>
										
										<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Auto Auth</label>
											
											<select  name="auto_auth" id="auto_auth"  class="form-control" >
                                            <!--  <option value="" >Select the auth status</option> -->
                                              <option value="Y">Yes</option>
                                             <option value="N">No</option>
                                              </select>
											
										</div>
										</div>
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Home Branch</label><label style="color: red;padding-left:10px;">*</label>
											
											   <select  name="home_branch" id="home_branch"  class="form-control"  required>
                                              <option value="${home_branch1}">${home_branch1}</option>

                                              </select>
											
										</div>
										</div>
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
										<label class="form-label" style="padding-bottom:20px;"></label>
										
											<label class="custom-control custom-checkbox">
                                          <input type="checkbox" class="custom-control-input" id="allbranchacess" name="allbranchacess" style ="margin-top:10px;">
                                           <span class="custom-control-label">All Branch Access</span>
                                            </label>
										</div>
										</div>
										
										
										</div>
										
									</form>
									
									<br>
  
  
  <div class="table-responsive " id="gridd">
<table class=" table table-bordered col-md-12" cellspacing="0" border=1	width="100%" style="overflow-x: auto;">
				<thead>
					<tr
						style="overflow-x: auto; background-color: #336bbd; color: #ffffff;">

                <th  >Auth Status</th>
                 <th  >Version</th>
                  <th  >Maker</th>
                   <th >Maker Date Stamp</th>
                  <th  >Checker</th>
                   <th  >Checker Date Stamp</th>

                </tr>
            </thead>
            <tbody>


                 <tr>
                    <td> ${auth_status} </td>
                    <td> ${version_mod} </td>
                    <td > ${maker_ids} </td>
                    <td> ${maker_date_stamp} </td>
                  <%--  <td> <fmt:formatDate   value = "${maker_date_stamp}" /></td> --%>
                     <td>${authorizer}</td>
                         <td>${authorizer_date_stamp}</td>
                     <%--    <td>   <fmt:formatDate    value = "${authorizer_date_stamp}" /></td> --%>

</tr>
         <tr></tr>
            </tbody>
        </table>
 <tr>

   <td colspan="4" align="left">
  
   <button type="button"  id="initail"  name="action" class="btn btn-primary"    value="First" style="margin-left:5px;"><<</button>
   <button type="button"  id="previous"  name="previous" class="btn btn-primary"    value="previous" ><</button>
   <button type="button"  id="next"  name="next" class="btn btn-primary" value="next">></button>
   <button type="button"  id="latest"  name="action" class="btn btn-primary"    value="Last" >>></button>


                    </td>


</tr>


 </div>
									
									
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