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
	
<style>

table tr th {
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
	border: 1px solid #eee;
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
	
<script type="text/javascript">

$(document).ready(function() {

 $(window).keydown(function(event){
	    if(event.keyCode == 13) {
	      event.preventDefault();
	      return false;
	    }
	  });
	var f=$('#custcategory').val();
 $.get('Customer_Category.web', {

 }, function(response) {

 	//var data1=response[0];

 var select = $('#Customer_Category');
 //select.find('option').remove();
   $('<option>').val("").text("Select").appendTo(select);


$.each(response, function(index, value) {

	  $('<option>').val(value).text(value).appendTo(select);

});
if(f != '')
	{
setTimeout(function(){document.getElementById("Customer_Category").value =f;}, 600);
	}
});
	});

$(document).ready(function(){
		 var p=document.getElementById("create").value;
		  if(p!=''){

			   $("#n").show();


		   }else{
			   $("#n").hide();

		   }

		 document.getElementById('qy').style.display ="none";
		   document.getElementById('back').style.display ="block";


         var return_back=document.getElementById("fetch").value;
		 /* alert(return_back+"return_back"); */
		 var comp_val="fetch";
		   var comp_val1="Error";
		     var comp_val2="Error1";

		 var a1=document.getElementById("c").value;
		 var a2=document.getElementById("de").value;
		 var a3=document.getElementById("up").value;
		 var a4=document.getElementById("a").value;

		 $("#textarea_feedback").hide();
		 if(return_back==comp_val){

			 var strrr=document.getElementById("okdelete11").value;

			 document.getElementById('back').style.display ="block";
			  document.getElementById('gridd').style.display ="block";
			  $('#allTextBox').find('input, textarea').attr('disabled',true);
			  
					document.getElementById('S').style.display ="none";
					   document.getElementById('qy').style.display ="none";
					   document.getElementById('q').style.display ="none";
					   document.getElementById('n').style.display ="none";
					   document.getElementById('lan').style.display = "none";
						$("#record_Stat").attr('disabled',true);
						$("#Sms_Message").attr('disabled',true);
						$("#Customer_Category").attr('disabled',true);
						$("#file_Name").attr('disabled',true);
						
						

						 document.getElementById('lov').style.display = "none";

						 document.getElementById('operation1').style.display = "none";

		 }
		 else  if(return_back==comp_val1){

			 document.getElementById('qy').style.display ="none";
			   document.getElementById('back').style.display ="block";
			 document.getElementById('copy').style.display ="none";
			 document.getElementById('gridd').style.display ="none";
			   document.getElementById('S').style.display ="block";
				$("#record_Stat").attr('disabled',false);
				$("#Customer_Category").attr('disabled',false);
				 document.getElementById('lov').style.display = "block";
				 document.getElementById('lan').style.display = "block";
				 document.getElementById('operation1').style.display = "block";
				 document.getElementById('q').style.display ="none";
				 document.getElementById('n').style.display ="none";
				 if(document.getElementById("S_BALANCE").value == "Y")
				   {

				$("input[name='SHOW_BALANCE']").prop('checked', true);
		           }
			 }
		 else  if(return_back==comp_val2){

			 document.getElementById('qy').style.display ="block";
			   document.getElementById('back').style.display ="block";
			//   document.getElementById('modify').style.display ="none";
			 //  document.getElementById('authorize').style.display ="none";
			 document.getElementById('copy').style.display ="none";
			 document.getElementById('gridd').style.display ="none";
			// document.getElementById('okd').style.display = "none";
			 //  document.getElementById('okdelete').style.display = "none";
			   document.getElementById('S').style.display ="none";
				$("#record_Stat").attr('disabled',true);
				$("#Customer_Category").attr('disabled',true);
				 document.getElementById('lov').style.display = "block";
				 document.getElementById('lan').style.display = "block";
				 document.getElementById('operation1').style.display = "block";
				 document.getElementById('q').style.display ="none";
				 document.getElementById('n').style.display ="none";
			 }
		 else
			 {
		//	 alert("4");
			 var a2 = document.getElementById("cr").value;
			 var a5 = document.getElementById("vi").value;

		$('#allTextBox').find('input, textarea').attr('disabled',true);
		   document.getElementById('qy').style.display ="none";
		   document.getElementById('back').style.display ="none";
		 //  document.getElementById('modify').style.display ="none";
		 //  document.getElementById('authorize').style.display ="none";
		   if(a5=="VI")
			 {
	    		 document.getElementById('q').style.display ="block";
			 }
	    	 else
	    		 {
	    		 document.getElementById('q').style.display ="none";
	    		 }
		   if(a2=="CR")
			 {
	    		 document.getElementById('n').style.display ="block";
			 }
	    	 else
	    		 {
	    		 document.getElementById('n').style.display ="none";
	    		 }
			 document.getElementById('copy').style.display ="none";
			 document.getElementById('gridd').style.display ="none";
			// document.getElementById('okd').style.display = "none";
			 //  document.getElementById('okdelete').style.display = "none";
			   document.getElementById('S').style.display ="none";
				$("#record_Stat").attr('disabled',true);
				$("#Customer_Category").attr('disabled',true);
				$("#email_Message").attr('disabled',true);
				$("#APP_Message").attr('disabled',true);
				$("#APP_DTLS").attr('disabled',true);
				
				
				 $("#tbl_Id").attr('disabled',true); 
				  $("#description").attr('disabled',true);
					 $("#operation").attr('disabled',true);
					 $("#file_Name").attr('disabled',true);
					 
					 $("#lang_Code").attr('disabled',true);
					 $("#Sms_Message").attr('disabled',true);
					 $("#SHOW_BALANCE").attr('disabled',true); 
				
				
				
				//APP_DTLS


				 document.getElementById('lov').style.display = "none";
				 document.getElementById('lan').style.display = "none";
				 document.getElementById('operation1').style.display = "none";

			 }
		$("#n").click(function(){

			 document.getElementById("sl").innerHTML = "";

			 $("#textarea_feedback").show();
			$("#APP_DTLS").attr('disabled',false);
					//	$('#allTextBox').find('input, textarea').attr('disabled',false);
					
					 $("#tbl_Id").attr('disabled',false); 
			  $("#description").attr('disabled',false);
				 $("#operation").attr('disabled',false);
				 $("#file_Name").attr('disabled',false);
				 
				 $("#lang_Code").attr('disabled',false);
				 $("#Sms_Message").attr('disabled',false);
				 $("#SHOW_BALANCE").attr('disabled',false); 
					
					
					
					  document.getElementById('qy').style.display ="none";
					   document.getElementById('back').style.display ="block";
					//   document.getElementById('modify').style.display ="none";
					 //  document.getElementById('authorize').style.display ="none";
					   document.getElementById('q').style.display ="none";
						document.getElementById('n').style.display ="none";
						 document.getElementById('copy').style.display ="none";
						 document.getElementById('gridd').style.display ="none";
						// document.getElementById('okd').style.display = "none";
						 //  document.getElementById('okdelete').style.display = "none";
						   document.getElementById('S').style.display ="block";
							$("#record_Stat").attr('disabled',true);
							$("#Customer_Category").attr('disabled',false);
							 document.getElementById('lov').style.display = "block";
							 document.getElementById('lan').style.display = "block";
							 document.getElementById('operation1').style.display = "none";
								$("#Sms_Message").attr('disabled',false);
								$("#APP_Message").attr('disabled',false);
								  /* document.getElementById("Sms_Message").required = true;
								  document.getElementById("APP_Message").required = true; */
								  $("#email_Message").attr('disabled',false);
								  /* document.getElementById("email_Message").required = true; */




				 });
		document.getElementById("APP_DTLS").checked=false;
		$("#APP_DTLS").click(function(){

		if(document.getElementById("APP_DTLS").checked){
			document.getElementById('APP_Message').value=document.getElementById('Sms_Message').value;
			document.getElementById('app_subject').value=document.getElementById('sms_subject').value;
		}else{
			document.getElementById('APP_Message').value="";
			document.getElementById('app_subject').value="";
		}
	 });

				  $("#q").click(function(){

					  document.getElementById("sl").innerHTML = "";

					  document.getElementById('ajaxdiff').value = "ajax";

						//$('#allTextBox').find('input, textarea').attr('disabled',false);
						
						 $("#tbl_Id").attr('disabled',false); 
			              $("#description").attr('disabled',false);
				          $("#operation").attr('disabled',false);
				
				            $("#lang_Code").attr('disabled',false);
				            $("#SHOW_BALANCE").attr('disabled',false); 
						
						
						  document.getElementById('qy').style.display ="block";
						   document.getElementById('back').style.display ="block";
						  // document.getElementById('modify').style.display ="none";
						//   document.getElementById('authorize').style.display ="none";
						$("#Customer_Category").attr('disabled',false);
						   document.getElementById('q').style.display ="none";
							document.getElementById('n').style.display ="none";
							 document.getElementById('copy').style.display ="none";
							 document.getElementById('gridd').style.display ="none";
							// document.getElementById('okd').style.display = "none";
							//   document.getElementById('okdelete').style.display = "none";
							   document.getElementById('S').style.display ="none";
								$("#record_Stat").attr('disabled',true);
								 document.getElementById('lov').style.display = "block";
								 document.getElementById('lan').style.display = "block";
								 document.getElementById('operation1').style.display = "block";
									$("#Sms_Message").attr('disabled',true);
									$("#APP_Message").attr('disabled',true);
									$("#APP_DTLS").attr('disabled',true);
									 $("#email_Message").attr('disabled',true);
							/* 		 $("#sms_subject").attr('disabled',true);
										$("#app_subject").attr('disabled',true);
										 $("#email_subject").attr('disabled',true); */
									$("#file_Name").attr('disabled',true);



					 });
				  $("#lan").click(function(){

						 /* var num=document.getElementById('tbl_Id').value;
						  var num1=document.getElementById('operation').value; */
						  var fetch=document.getElementById('ajaxdiff').value;
						 $.get('langdetails', {
		    			  fetch:fetch

			    	       }, function(response) {
			    	    	   var select = $('#nethu3');
			    	    	   select.find('td').remove();

			    	    	   if(response=="")
			    	    	   {

			    	    		   document.getElementById('mapped11').value ="No Data Available";

			    		    	   document.getElementById('ajax11').style.display ="none";
			    		    	   document.getElementById('ajaxerror11').style.display ="block";
			    	    	   }

			    		       response.forEach(function(data) {
			    		    	   document.getElementById('ajax11').style.display ="block";
			    		    	   document.getElementById('ajaxerror11').style.display ="none";
			    		    	  // alert(data.LANG_CODE);
			    				   var new_row=
			    					"<table><tr><td ><input class='language'  name='' type='text'  value='"+data.LANG_CODE+"' style='padding-left:5px;width:100%;' readonly></td><td ><input class='language1'  name='' type='text'  value='"+data.LANG_NAME+"' style='padding-left:5px;width:100%;' readonly></td></td></tr></table>";

			    					$("#nethu3").append(new_row);


			    		    	   });
			    		       });

					 });
                  $("#lov").click(function(){
						document.getElementById("operation").value="";
						document.getElementById("lang_Code").value="";
						/* document.getElementById('lan').style.display = "none"; */

				  		  $.get('Messagegroupdetails', {

			    	       }, function(response) {
			    	    	   var select = $('#nethu2');
			    	    	   select.find('td').remove();

			    		       response.forEach(function(data) {

			    		    	   document.getElementById('delay').style.display = "none";
			    		    	   document.getElementById('load').style.display = "block";

			    				   var new_row=
			    					"<table><tr><td ><input class='table_id'  name='' type='text'  value='"+data.MESSAGE_GROUP+"' style='padding-left:5px;width:100%;' readonly></td><td ><input class='event'  name='' type='text'  value='"+data.EVENT+"' style='padding-left:5px;width:100%;' readonly></td><td><input class='des'  name='' type='text'  value='"+data.DESCRIPTION+"' style='padding-left:5px;width:100%;' readonly></td></tr></table>";
			    					$("#nethu2").append(new_row);


			    		    	   });
			    		       });

				  	  });

					   $('#nethu2').on( 'click', '.table_id', function ( user ) {


							var val = $(this).closest('tr').find('.table_id').val();
							var val1 = $(this).closest('tr').find('.des').val();
							var val2 = $(this).closest('tr').find('.event').val();


							 document.getElementById("tbl_Id").value=val;
							 document.getElementById("description").value=val1;
							 document.getElementById("operation").value=val2;

							$("#backhidden").fadeOut(200);
							document.getElementById('abcdefghi').style.display = "none";
							$("html").removeClass("htmlcss");
							});


						  $('#nethu2').on( 'click', '.des', function ( user ) {
							  var val = $(this).closest('tr').find('.table_id').val();
								var val1 = $(this).closest('tr').find('.des').val();
								var val2 = $(this).closest('tr').find('.event').val();


								 document.getElementById("tbl_Id").value=val;
								 document.getElementById("description").value=val1;
								 document.getElementById("operation").value=val2;


							 /* document.getElementById('operation1').style.display = "block"; */

							$("#backhidden").fadeOut(200);
							document.getElementById('abcdefghi').style.display = "none";
							$("html").removeClass("htmlcss");
							});
						  $('#nethu2').on( 'click', '.event', function ( user ) {
							  var val = $(this).closest('tr').find('.table_id').val();
								var val1 = $(this).closest('tr').find('.des').val();
								var val2 = $(this).closest('tr').find('.event').val();


								 document.getElementById("tbl_Id").value=val;
								 document.getElementById("description").value=val1;
								 document.getElementById("operation").value=val2;


							 /* document.getElementById('operation1').style.display = "block"; */

							$("#backhidden").fadeOut(200);
							document.getElementById('abcdefghi').style.display = "none";
							$("html").removeClass("htmlcss");
							});

										  $('#nethu3').on( 'click', '.language', function ( user ) {


											var val = $(this).closest('tr').find('.language').val();


											 document.getElementById("lang_Code").value=val;


											$("#backhidden2").fadeOut(200);
											document.getElementById('abcdefghi1').style.display = "none";
											$("html").removeClass("htmlcss");
											});

										  $('#nethu3').on( 'click', '.language1', function ( user ) {
											var val = $(this).closest('tr').find('.language').val();


											 document.getElementById("lang_Code").value=val;


											$("#backhidden2").fadeOut(200);
											document.getElementById('abcdefghi1').style.display = "none";
											$("html").removeClass("htmlcss");
											});



					  var copy_DB=$('#copy_DB').val();
					  var a2 = document.getElementById("cr").value;

					  if(copy_DB=='copy'){

									// $('#allTextBox').find('input, textarea').attr('disabled',false);
									
									$("#tbl_Id").attr('disabled',false); 
				  $("#description").attr('disabled',false);
				  $("#operation").attr('disabled',false);
				  $("#lang_Code").attr('disabled',false);
					 $("#SHOW_BALANCE").attr('disabled',false);
					 $("#email_Message").attr('disabled',false);
					 $("#APP_Message").attr('disabled',false);
					 $("#APP_DTLS").attr('disabled',false);
					 $("#file_Name").attr('disabled',false);
									
									
									 $("#record_Stat").attr('disabled',true);
									 document.getElementById('lov').style.display = "block";
									 document.getElementById('lan').style.display = "block";
									 document.getElementById('operation1').style.display = "block";
									 $("#email_Message").attr('disabled',false);
									 $("#APP_Message").attr('disabled',false);
									 $("#APP_DTLS").attr('disabled',false);
									 $("#Customer_Category").attr('disabled',false);
									 $("#Sms_Message").attr('disabled',false);
									 $("#textarea_feedback").show();
									 document.getElementById("Sms_Message").required = true;
									 document.getElementById("APP_Message").required = true;
									 document.getElementById("email_Message").required = true;
						 if(a2=='CR'){
								 $("#S").show();
							 $("#back").show();
							 }
							 $("#n").hide();
							 $("#q").hide();
						}

					  if(document.getElementById("S_BALANCE").value=="Y")
					   {

					$("input[name='SHOW_BALANCE']").prop('checked', true);

			       }
	});




	 function MakerEither()
	 {
	  document.getElementById('error').innerHTML ="";
	  var tbl_Id=document.getElementById("tbl_Id").value ;
	  var operation=document.getElementById("operation").value ;
	  var lang_Code=document.getElementById("lang_Code").value ;
	  var Customer_Category=document.getElementById("Customer_Category").value ;
	  var showbal = "";
	  if($('input[name="SHOW_BALANCE"]').prop("checked") == true){
		  showbal = 'Y';
	  }
	  else{
		  showbal = 'N';
	  }
	  //alert(userids);
	  if(tbl_Id == '' ){
		  alert("Field Message group is mandatory");
		  return false;
	  }
	  if(operation == '' ){
		  alert("Field Event is mandatory");
		  return false;
	  }
	  if(lang_Code == '' ){
		  alert("Field Language is mandatory");
		  return false;
	  }
	  if(Customer_Category =='' ){
		  alert("Field Customer category is mandatory");
		  return false;
	  }
	    if (tbl_Id!='' ) {
	    	
	 		    $.post('messagedetails.web', {
	 		    	tbl_Id : tbl_Id,
	 		    	operation : operation,
	 		    	lang_Code : lang_Code,
	 		    	Customer_Category:Customer_Category,
	 		    	showbal:showbal
						}, function(response) {
	 		    	if(response!=0){
	 		 	window.location="messagesummaryfetch?id="+response;
	 		 	
	    		   return true;
	 		    	}else{
	 		    		
	  	 		 document.getElementById('error').innerHTML = "No data available";
		    		return false;
	 		    	}
	});
	 }
	}
	function div_show() {

		$("#backhidden").fadeTo(200, 1);
		document.getElementById('abcdefghi').style.display = "block";
		$("html").addClass("htmlcss");
		return true;

		}
	function div_show1()
	{


		$("#backhidden2").fadeTo(200, 1);
		document.getElementById('abcdefghi1').style.display = "block";
		$("html").addClass("htmlcss");
		return true;
	}

	function div_show3()
	{

		$("#backhidden3").fadeTo(200, 1);
		document.getElementById('abcdefghi2').style.display = "block";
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

	function div_close2()
	{
		$("#backhidden2").fadeOut(200);
		document.getElementById('abcdefghi1').style.display = "none";
		$("html").removeClass("htmlcss");
		return true;
	}
	function div_close3()
	{
		$("#backhidden3").fadeOut(200);
		document.getElementById('abcdefghi2').style.display = "none";
		$("html").removeClass("htmlcss");
		return true;
	}

	function myFunction() {
	    var x = document.getElementById("tbl_Id");
	    x.value ="";
	}
	function myFunction1() {
	    var x = document.getElementById("operation");
	    x.value ="";
	}
	function myFunction2() {
	    var x = document.getElementById("lang_Code");
	    x.value ="";
	}
	function myFunction3() {
	    var x = document.getElementById("description");
	    x.value ="";
	}
	function mysave()
	{
		var Sms_Message = document.getElementById("Sms_Message").value;
		var email_Message = document.getElementById("email_Message").value;
		var APP_Message = document.getElementById("APP_Message").value;
		var filename = document.getElementById("file_Name").value;
		if(Sms_Message == '' && email_Message =='' && APP_Message == '' && filename == '')
			{
			alert("Field SMS message or Email message or Push message or File name  is mandatory");
			return false;
			}
		else{
			return true;
		}
	}
</script>
	
	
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
							<li class="sidebar-item active"><a class="sidebar-link" href="messagemaintenance">Details</a></li>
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
							Message Details
						</h1>
						<nav aria-label="breadcrumb">
							<ol class="breadcrumb">
								<li class="breadcrumb-item"><a href="#">Message</a></li>
								<li class="breadcrumb-item active" aria-current="page">Message Details</li>
							</ol>
						</nav>
					</div>
					<div class="row">
						<div class="col-12 col-xl-12">
							<div class="card">
								<div class="card-header">
									<h5 class="card-title">Message Details</h5>
									
								</div>
								
								<div class="card-body">
								
								<form  method="POST" action="messagemaintenanceSave" onsubmit="return validation();">	
								
								 <div class="row">
					
								<button type="button"  id="back"  onclick="location.href='back'"    name="back" class="btn btn-primary"  style="margin-left:10px;">Cancel</button>

<button type="button"  id="n"  name="action"  class="btn btn-primary" style="margin-left:10px;">New</button>
<button type="button"  id="q"  name="action" class="btn btn-primary" style="margin-left:10px;" >Enter Query</button>
<input type="submit"  id="S"  onclick="return mysave();"  name="action" class="btn btn-primary" value="Save" style="margin-left:10px;" />
<input type="button"  id="qy"    name="action" class="btn btn-primary" value="Execute Query" onclick="return MakerEither();" style="margin-left:10px;" />
<button type="button"  id="copy"   name="action" class="btn btn-primary"  style="margin-left:10px;" >Copy</button>
  <label style="color:green;padding-top:7px;" class="control-label" id="sl">&nbsp;${save}</label>
  <label style="color:red;padding-top:7px;" class="control-label" id = "error">&nbsp;${error}</label>

 </div>
						
									 		<br>
									<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Message group</label><label style="color: red;padding-left:10px;">*</label>
											
											<input type="text" class="form-control"  name="tbl_Id"  id="tbl_Id"  value="${tab_id}"  required onkeyup="myFunction()">
											
				                     	</div>				
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
                                       <img onclick="div_show()" src="images/LOV.png" width="22px;" class="img-rounded" alt="Cinque Terre"  id="lov" style="padding-top:30px;margin-left:-20px;">
                                       </div>
										
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Description</label>
											
											<input type="text" class="form-control"  name="description"  id="description" value="${des}" required onkeyup="myFunction3()">
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
										 </div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Event</label><label style="color: red;padding-left:10px;">*</label>
											
											<input type="text" class="form-control"  name="operation"  id="operation"  value="${operation}" required onkeyup="myFunction1()">
											
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
                                         
                                         </div>
										
																				
										</div>
										
										<div class="row">
										
										 <div class="col-sm-3 col-xs-12">
										<div class="form-group">
										<label class="form-label">File Name</label>
											<input type="text" class="form-control"  name="file_Name"  id="file_Name" value="${file}">
										</div>
										</div>
										
										  <div class="col-sm-1 col-xs-2 LoVicon" style="">
										 </div>
										
										
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Language</label><label style="color: red;padding-left:10px;">*</label>
											
											  <input type="text" class="form-control"  name="lang_Code"  id="lang_Code" value="${lang}" required onkeyup="myFunction2()">
											  
											
										</div>
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
                                        <img onclick="div_show1()" src="images/LOV.png" width="22px" class="img-rounded" alt="Cinque Terre"  id="lan" style="padding-top:30px;margin-left:-20px;">
                                         </div>
										
										
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
										<c:choose>
                                        <c:when test="${status=='C'}">
                                        <label class="form-label">Record Status </label>
                                        <select class="form-control" name="record_Stat" id="record_Stat">
                                       <option value="O" >Open</option>
                                        <option value="C" selected>Close</option>

                                         </select>
                                         </c:when>
                                         <c:when test="${status=='O'}">
                                          <label class="form-label">Record Status </label>
                                          <select class="form-control" name="record_Stat" id="record_Stat">
                                          <option value="O" selected >Open</option>
                                          <option value="C" >Close</option>
                                           </select>
                                           </c:when>
                                           
                                            <c:otherwise>
                                            <label class="form-label">Record Status</label>
                                            <select class="form-control" name="record_Stat" id="record_Stat">
                                            <option value="O" selected >Open</option>
                                            <option value="C" >Close</option>
                                             </select>
											 </c:otherwise>
                                             </c:choose>
										</div>
										</div>
										
										</div>
										
										<div class="row">
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">SMS Message</label><label style="color: red;padding-left:10px;">*</label>
											
											 <textarea   type="text" class="form-control"  id="Sms_Message" name="Sms_Message">${message}</textarea>
											  
											
										</div>
										</div>
										<div class="col-sm-1">
                                         <label id="Sms_Message_textarea_feedback" class="form-label" style="margin-top:30px;margin-left:-20px;"></label>
                                         </div>
                                         
                                         <div class="col-sm-3 col-xs-12">
										<div class="form-group">
										
											<label class="form-label" style="margin-top:30px;">Show Balance</label>
											
											 <input type="checkbox" class="col-sm-1 checkbox-inline" id="SHOW_BALANCE" name="SHOW_BALANCE" >
											  
											
										</div>
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
										</div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Email Message</label><label style="color: red;padding-left:10px;">*</label>
											
											  <textarea   type="text" class="form-control"  id="email_Message" name="email_Message" maxlength="4000" >${email_Message}</textarea>
											  
											
										</div>
										</div>
										 <div class="col-sm-1">
                                           <label id="textarea_feedback" class="form-label" style="margin-top:30px;margin-left:-20px;"></label>
                                           </div>
										
										
										</div>
										
										<div class="row">
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Customer Category</label>
											
											 <select class="form-control" name="CUSTOMER_CATEGORY" id="Customer_Category" required>
                                             </select>
											  
											
										</div>
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
										</div>
                                         
                                         <div class="col-sm-3 col-xs-12">
										<div class="form-group">
											 <c:choose>
                                 <c:when test="${message==message1 }">
					 <label class="form-label" style="margin-top:30px;" > <input style="margin-right:10px;" type="checkbox" id="APP_DTLS" name="APP_DTLS" checked >Push Message Same As SMS</label>
								</c:when>
								 <c:when test="${message==''}">
					 <label class="form-label" style="margin-top:30px;" > <input style="margin-right:10px;" type="checkbox" id="APP_DTLS" name="APP_DTLS">Push Message Same As SMS</label>
			                     </c:when>
								<c:otherwise>
							 <label class="form-label" style="margin-top:30px;"><input style="margin-right:10px;" type="checkbox" id="APP_DTLS" name="APP_DTLS"   >Push Message Same As SMS</label>
								</c:otherwise>
								 </c:choose>
											  
											
										</div>
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
										</div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Push Message</label><label style="color: red;padding-left:10px;">*</label>
											
											 <textarea   type="text" class="form-control"  id="APP_Message" name="APP_Message"  >${message1}</textarea>
											  
											
										</div>
										</div>
										 <div class="col-sm-3">
                                       <label id="APP_Message_textarea_feedback" class="form-label" style="margin-top:30px;margin-left:-20px;"></label>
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
						  <th  style="padding:5px;"><font color='white'>Message Group</font></th>
						  <th  style="padding:5px;"><font color='white'>Event</font></th>
						  <th  style="padding:5px;"><font color='white'>Description</font></th>
						    </tr>
						    </thead>

					</table>
        <div class="inner_table" style="background-color:white;">

        <div id="load">
            	 <table  id="nethu2">



						 <%-- <c:forEach var="screen" items="${Message}">

						    <tr>
						   <td >
        <input type='text' class='table_id' value="${screen.tbl_Id}" id="tbl_Id"  style="padding-left:5px;width:100%;"  readonly/>

          </td>

						  			   <td >
          <input type='text' class='des' value="${screen.description}" id="description" style="padding-left:5px;width:100%;" readonly/>

          </td>

          <input type='hidden' class='type1' value="${screen.type}" id="description" style="padding-left:5px;width:100%;" readonly/>
				</tr>

					</c:forEach> --%>

				 </table>




				 </div>
				 <div id="delay">
				 <table id="nethu2">
			     </table>

				 </div>
			</div>


			 </div>
  </div>
  </div>

  </div>
     
    <div id = "backhidden2">
  <div id="abcdefghi1">

 <div style="background-color:#3177b4;"> <button type="button"  id="close" onclick="div_close2()"  name="action" class="btn btn-primary"  value="close" style="background-color:#3177b4;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button> </div>

 <div style="background-color:white;">
<div class="wrap">


						 <table id="language" class="head"  width="100%" class="table  table-bordered table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">

					   	<thead>
					  <tr style="background-color: #3177b4; color: #ffffff;text-align: center;">
						  <th style="padding:5px;"><font color='white'>Lang Code</font></th>
						  <th   style="padding:5px;"><font color='white'>Lang Description</font></th>
						    </tr>
						    </thead>
					 	</table>
					 		 <div id="ajax11" style="background-color:white;">
					  <div class="inner_table"  id="nethu3">


				 <table >

			</table>

				 </div>
    </div>
    <div id="ajaxerror11" style="background-color:white;">
			<div class="inner_table">
	       <table>
	       <tr>
	       <td>
	       <input type="text"  id="mapped11" name="mapped11" style="text-align:center;width:100%;color:red;" readonly>
	       </td>
	       </tr>
	       </table>
			</div>
			</div>
    </div>
 </div>
  </div>


  </div>    
    
    
   <div id = "backhidden3">
  <div id="abcdefghi2">
  	<div style="background-color:white;">
	 <div class="row" style="padding-left:10px;">
	 <div class="col-xs-12">
 <div style="background-color:#3177b4;"> <button type="button"  id="close" onclick="div_close3()"  name="action" class="btn btn-primary"  value="close" style="background-color:#3177b4;float:right;"><i class="fa fa-times" ></i></button> </div>
  	<div class="col-xs-6">
    <div class="form-group" style="text-align:left;margin-bottom: 2px;" >
<label class="col-xs-12">Event</label>
</div>
<div class="form-group" style="margin-bottom: 2px;" >
<div class="col-xs-12">
<input type="text" id="code5" name="code5"  class="form-control" />
</div>
</div>
</div>
</div>
</div>
<div class="row" style="padding-left:10px;">
<div class="col-xs-12">
<div class="col-xs-6">

<div class="form-group" style="text-align:left;margin-bottom: 2px;">
<label class="col-xs-12">Description </label>
</div>
<div class="form-group" style="margin-bottom: 2px;" >
<div class="col-xs-12">
	 <input type="text" id="description5" name="description5" class="form-control"   />
	</div>
	</div>
	</div>
	<div class="col-xs-6">
	<div class="form-group" style="margin-bottom: 2px;">
     <div class="col-xs-12" style="padding-top:25px;text-align:center;">
	<input type="button" class="btn btn-primary" value="Search" id="Search5"  name="Search5" class="form-control" >
	</div>
	</div>
	</div>
	</div>
	</div>
<div class="wrap">
   <table  class="head"  width="100%" class="table  table-bordered table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">
		<thead>
					  <tr style="background-color: #3177b4; color: #ffffff;text-align: center;">
						  <th width="25%" style="padding:5px;"><font color='white'>Event</font></th>
						  <th  width="75%" style="padding:5px;"><font color='white'> Description</font></th>
						    </tr>
						    </thead>
	</table>

	 <div id="ajax" style="background-color:white;">

	<div class="inner_table" >
	<table id="operations">

			</table>
    </div>
    </div>

    <div id="ajaxerror" style="background-color:white;">
			<div class="inner_table">
	       <table>
	       <tr>
	       <td>
	       <input type="text"  id="mapped5" name="mapped5" style="text-align:center;width:100%;color:red;" readonly>
	       </td>
	       </tr>
	       </table>
			</div>
			</div>


    </div>

  </div>
  </div>
  </div>
  
  
  
 <div id="backhidden4">
  <div id="abcdefg">
 <div style="background-color:#3177b4;"> <button type="button"  id="close" onclick="div_close4()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;"><i class="fa fa-times" ></i></button> </div>
     <br>
     <div class="row" style="padding-left:50px;padding-right:50px;">
    <div class="col-sm-12" >
      <div class="form-group" style = "text-align:center;" >

       <label class="" for="pwd" style="color:white;">Version Mod</label>

        </div>
         <div class="form-group" >
      <div class="">
          <select class="form-control" id="multi_del" name="multi_del" >
          <option></option>
      </select>
      </div>
    </div>

<div class="form-group">
    <div class="" style = "text-align:center;" >
    <br>
    <button type = "submit"  name="action" value="Ok"  class = "btn btn-primary" style="padding-left:29px;padding-right:29px;">Ok</button>
      </div>
      </div>

      </div>

      </div>
      </div>
  </div>
    
    <div class="table-responsive col-md-12" id="gridd">


			</div>
    
  <input type="hidden" value="${copy_DB}" name="copy_DB" id="copy_DB" />
<input type="hidden" id="autoclick" name="autoclick"  value="${LOV}">
<input type="hidden" class="form-control"  name="fetch"  id="fetch"  value="${fetch}">
<input type="hidden" class="form-control"  name="map"  id="map"  value="${map}">
<input type="hidden" class="form-control"  name="size"  id="size"  value="${size}">
<input type="hidden" class="form-control"  name="modify1"  id="modify1">
<input type="hidden" id="mod" name="mod"  value="${mode}">
<input type="hidden" id="version" name="version" value="${version}">
<input type="hidden" id="once_auth" name="once_auth"  value="${once_auth}">
<input type="hidden" id="auth_stat" name="auth_stat" value="${auth_stat}" >
<input type="hidden" class="form-control" id="create" value="${create}" name="create">
<input type="hidden" id="type" name="type">
<input type="hidden" id="chk11" name="chk11" />
<input type="hidden" id="chk12" name="chk12" />
<input type="hidden" id="description1" name="description1"  value="${des}">
<input type="hidden" id="ajaxdiff" name="ajaxdiff">
<input type="hidden" id="lang_Code1" name="lang_Code1"  value="${lang}">
<input type="hidden" id="tbl_Id1" name="tbl_Id1"  value="${tab_id}">
<input type="hidden" id="operation1" name="operation1"  value="${operation}">
<input type="hidden" id="message_status" name="message_status"  value="1">
<input type="hidden" id="a" name="a"  value="${AT}">
<input type="hidden" id="c" name="c"  value="${CP1}">
<input type="hidden" id="cr" name="cr"  value="${CR}">
<input type="hidden" id="up" name="up"  value="${UP}">
<input type="hidden" id="de" name="de"  value="${DE}">
<input type="hidden" id="vi" name="vi"  value="${VI}">
<input type="hidden" id="S_BALANCE" name="S_BALANCE"  value="${SHOW_BALANCE}">
<input type="hidden" id="custcategory" name="custcategory"  value="${custcategory}">

   										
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

$(document).ready(function() {
    var text_max = 4000;
    $('#textarea_feedback').html(text_max + ' characters remaining');
    var text_length = $('#email_Message').val().length;
    var text_remaining = text_max - text_length;

    $('#textarea_feedback').html(text_remaining + ' characters remaining');
    $('#email_Message').keyup(function() {
        var text_length = $('#email_Message').val().length;
        var text_remaining = text_max - text_length;

        $('#textarea_feedback').html(text_remaining + ' characters remaining');
    });
    $('#Sms_Message').keyup(function() {
        var Sms_Message_text_length = $('#Sms_Message').val().length;
        $('#Sms_Message_textarea_feedback').html(Sms_Message_text_length + ' characters used');
    });
    $('#APP_Message').keyup(function() {
        var APP_Message_text_length = $('#APP_Message').val().length;
        var Sms_Message_text_length = $('#Sms_Message').val().length;
        if(APP_Message_text_length != Sms_Message_text_length )
        	{
        	 $('#APP_DTLS').attr('checked', false);
        	}
        $('#APP_Message_textarea_feedback').html(APP_Message_text_length + ' characters used');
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