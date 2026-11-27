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
	min-width:100%;
	height: 205px;
	 overflow-y: auto;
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
	$(document).ready(function(){
		 $("#textarea_feedback").hide();
		 $("#modify").hide();
		 $("#copy").hide();
		   $("#authorize").hide();
		   $("#okd").hide();
		   $("#back1").hide();
		   /* $("#back").hide(); */

                  $("#tbl_Id").attr('disabled',true); 
				  $("#description").attr('disabled',true);
				  $("#operation").attr('disabled',true);
				  $("#lang_Code").attr('disabled',true);
					 $("#SHOW_BALANCE").attr('disabled',true);
					 $("#email_Message").attr('disabled',true);
					 $("#APP_Message").attr('disabled',true);
					 $("#APP_DTLS").attr('disabled',true);

		 var val=document.getElementById("fetch").value;
	  	   var p=document.getElementById("copy_val").value;
	  	   var p1=document.getElementById("auth_val").value;
	  	   var p2=document.getElementById("del").value;
	  	 // alert(p2);
	  	   var p3=document.getElementById("update").value;
 	   if(val=="fetch"){

  	   	if(p==1){
  	   				// alert("p loop");
  	   				 $("#back").show();
  	   				 $("#copy").show();
  	   			    			 }
  	  else{
   			$("#copy").hide();
   		  }
  	   		  if(p1==1){
  	   		 $("#back").show();
  	   			  // alert("p1 loop");
  	   			  $("#authorize").show();
  	   		   }
  	   		  else{
  	   			$("#authorize").hide();
  	   		  }
  	  	  //alert(p2);
  	   	if(p2==1){
  	   // alert(p2);
  	   $("#back").show();
  	   	// alert("p2loop");
  	   		 $("#okd").show();
  	   		   }else{
  	   			// alert("p2-loop");
  	  	   		 $("#okd").hide();
  	   		   }
  	   	if(p3==1){
  	   		//alert("p3 loop");
  	   		 $("#back").show();
  	   		 $("#modify").show();
  	   	}
  	  else{
 			$("#modify").hide();
 		  }


  	   }

	   var q1=document.getElementById("nback").value;

		if(q1=="backvalue")
			{
			$("#back1").show();
			$("#back").hide();

			}
 	  $('#previous').click(function(){
 		 if(q1=="backvalue")
 			 {
 			window.location="messagesummaryfetch?id="+p5+"~0";
 			 }
 		 else
 			 {
 	  		window.location="messagesummaryfetch?id="+p5;
 			 }

 	  	 });
 	  	 $('#next').click(function(){
 	  		 if(q1=="backvalue")
 	  			 		window.location="messagesummaryfetch?id="+p6+"~0";
 	  		 else
 	  			window.location="messagesummaryfetch?id="+p6;

 	   	 });
 	  	 $('#latest').click(function(){
 	  		if(q1=="backvalue")
 	   		window.location="messagesummaryfetch?id="+p7+"~0";
 	  		else
 	  			window.location="messagesummaryfetch?id="+p7;

 	   	 });
 	   	 $('#initail').click(function(){
 	   		if(q1=="backvalue")
 	    		window.location="messagesummaryfetch?id="+p8+"~0";
 	   		else
 	   		window.location="messagesummaryfetch?id="+p8;

 	    	 });
   	$('#okd').click(function(){

   		document.getElementById("multi_del").required=true;
   		var bankname1=document.getElementById("tbl_Id").value;
   		var bankname2=document.getElementById("operation").value;
   		var lang1=document.getElementById("lang_Code").value;
   		var Customer_Category=document.getElementById("Customer_Category").value ;
   	 var showbal = document.getElementById("S_BALANCE").value;

   	       $.get('ver-modMessage', {
   	    	tbl_Id:bankname1,
   	    	operation:bankname2,
   	    	  lang:lang1,
   	    	custcategory:Customer_Category,
   	    	showbal:showbal
   	       }, function(response) {

   	       var select = $('#multi_del');
   	       select.find('option').remove();
   	       $('<option>').val("").text("Select The Version Mod").appendTo(select);

   	         $.each(response, function(index, value) {
   	          $('<option>').val(value.ids).text(value.version).appendTo(select);
   	     });
   	       });
   	  });
   	$("#OK").click(function(){
	   	var id_delete=$("#multi_del").val();
	 // alert(id_delete);
	    if(id_delete!=''){

	   		window.location="messagemaintenence_Edit_delete?user_details_id="+id_delete;
	    }else{
	    	alert("Select the Version and Mod for deletion");
	    	return false;
	    }

	});
		$('#allTextBox').find('input, textarea').attr('disabled',true);
		document.getElementById('S').style.display ="none";

		   document.getElementById('lan').style.display = "none";
			$("#record_Stat").attr('disabled',true);
			$("#Sms_Message").attr('disabled',true);
			$("#file_Name").attr('disabled',true);
			$("#Customer_Category").attr('disabled',true);
			 document.getElementById('lov').style.display = "none";

			 document.getElementById('operation1').style.display = "none";

		 var p5=document.getElementById("previous_c").value;
		   var p6=document.getElementById("next_c").value;
		   var p7=document.getElementById("latest_c").value;
		   var p8=document.getElementById("initial_c").value;

		   var p9=document.getElementById("searched_id").value;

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

		/* $('#Search5').click(function(){


		var num=document.getElementById('code5').value;
		var num1=document.getElementById('type').value;

		   $.get('Searcht1', {
			   searcht:num,
			   searcht1:num1

	       }, function(response) {
	    	   var select = $('#operations');
	    	   select.find('td').remove();
	    	  if(response=="")
	    	   {

	    		   document.getElementById('mapped5').value ="No data available";

		    	   document.getElementById('ajax').style.display ="none";
		    	   document.getElementById('ajaxerror').style.display ="block";
	    	   }


		       response.forEach(function(data) {

		    	   document.getElementById('ajaxerror').style.display ="none";
		    	   document.getElementById('ajax').style.display ="block";

		    	   var new_row=
					   "<table><tr><td width='25%;'><input class='operation_id'  name='' style='width:100%;' type='text'  value='"+data.oper_Id+"' id='OPER_ID' readonly></td><td width='75%;'><input name='' type='text' value='"+data.descr+"' id='DESCR' readonly class='description' style='width:100%;'/></td></tr></table>";

					$("#operations").append(new_row);

		    	   });
		       });

		 }); */
		//alert("a");



				 /*  $('.table_id').click(function(e){

						var val = $(this).closest('tr').find('.table_id').val();
						var val1 = $(this).closest('tr').find('.des').val();
						var val2 = $(this).closest('tr').find('.type1').val();


						 document.getElementById("tbl_Id").value=val;
						 document.getElementById("description").value=val1;
						 document.getElementById("type").value=val2;

						 document.getElementById('operation1').style.display = "block";

						$("#backhidden").fadeOut(200);
						document.getElementById('abcdefghi').style.display = "none";
						$("html").removeClass("htmlcss");
						});

				  $('.des').click(function(e){

						var val = $(this).closest('tr').find('.table_id').val();
						var val1 = $(this).closest('tr').find('.des').val();
						var val2 = $(this).closest('tr').find('.type1').val();


						 document.getElementById("tbl_Id").value=val;
						 document.getElementById("description").value=val1;
						 document.getElementById("type").value=val2;

						 document.getElementById('operation1').style.display = "block";

						$("#backhidden").fadeOut(200);
						document.getElementById('abcdefghi').style.display = "none";
						$("html").removeClass("htmlcss");
						});
				  $("#operation1").click(function(){

					  document.getElementById('code5').value="";
					  document.getElementById('description5').value="";

					  var num=document.getElementById('type').value;
					  var num1=document.getElementById('ajaxdiff').value;


		    		   $.get('operation', {
		    			   id:num,
		    			   id1:num1

		    	       }, function(response) {

		    	    	   var select = $('#operations');
		    	    	   select.find('td').remove();
		    	    	   if(response=="")
		    	    	   {

		    	    		   document.getElementById('mapped5').value ="No data available";

		    		    	   document.getElementById('ajax').style.display ="none";
		    		    	   document.getElementById('ajaxerror').style.display ="block";
		    	    	   }

		    		       response.forEach(function(data) {

		    		    	   document.getElementById('ajaxerror').style.display ="none";
		    		    	   document.getElementById('ajax').style.display ="block";

		    				   var new_row=
		    					   "<table><tr><td style='width:25%;'><input class='operation_id'  name='' style='width:100%;' type='text'  value='"+data.OPER_ID+"' id='OPER_ID' readonly></td><td style='width:75%;'><input name='' type='text' value='"+data.DESCR+"' id='DESCR' readonly class='description' style='width:100%;'/></td></tr></table>";

		    					$("#operations").append(new_row);


		    		    	   });
		    		       });
		    		$("#backhidden3").fadeTo(200, 1);
		    		document.getElementById('abcdefghi2').style.display = "block";
		    		$("html").addClass("htmlcss");

				  });


				  $('.language').click(function(e){

						var val = $(this).closest('tr').find('.language').val();


						 document.getElementById("lang_Code").value=val;


						$("#backhidden2").fadeOut(200);
						document.getElementById('abcdefghi1').style.display = "none";
						$("html").removeClass("htmlcss");
						});
				  $('.language1').click(function(e){

						var val = $(this).closest('tr').find('.language').val();


						 document.getElementById("lang_Code").value=val;


						$("#backhidden2").fadeOut(200);
						document.getElementById('abcdefghi1').style.display = "none";
						$("html").removeClass("htmlcss");
						});




					  $('#operations').on( 'click', '.operation_id', function ( user ) {


						var val = $(this).closest('tr').find('.operation_id').val();


						 document.getElementById("operation").value=val;


						$("#backhidden3").fadeOut(200);
						document.getElementById('abcdefghi2').style.display = "none";
						$("html").removeClass("htmlcss");
						});

					  $('#operations').on( 'click', '.description', function ( user ) {

						var val = $(this).closest('tr').find('.operation_id').val();


						 document.getElementById("operation").value=val;


						$("#backhidden3").fadeOut(200);
						document.getElementById('abcdefghi2').style.display = "none";
						$("html").removeClass("htmlcss");
						}); */


					  $("#modify").click(function(){
						  //to clear label values
						  document.getElementById("sl").innerHTML = "";

						  document.getElementById('back1').style.display ="none";
							 $("#previous").attr('disabled','disabled');
							 $("#latest").attr('disabled','disabled');
							 $("#next").attr('disabled','disabled');
							 $("#initail").attr('disabled','disabled');
							$('#allTextBox').find('input, textarea').attr('disabled',true);
							 $("#textarea_feedback").show();
							//  document.getElementById('qy').style.display ="none";
							   document.getElementById('back').style.display ="block";
							   document.getElementById('modify').style.display ="none";
							   document.getElementById('authorize').style.display ="none";
							 //  document.getElementById('q').style.display ="none";
							//	document.getElementById('n').style.display ="none";
								 document.getElementById('copy').style.display ="none";
							//	 document.getElementById('gridd').style.display ="none";
								 document.getElementById('okd').style.display = "none";
								//   document.getElementById('okdelete').style.display = "none";
								   document.getElementById('S').style.display ="block";
									$("#record_Stat").attr('disabled',false);
									$("#Customer_Category").attr('disabled',true);
									 document.getElementById('lov').style.display = "none";
									 document.getElementById('lan').style.display = "none";
									 document.getElementById('operation1').style.display = "none";
									 $("#Sms_Message").attr('disabled',false);
									 $("#APP_Message").attr('disabled',false);
									 $("#email_Message").attr('disabled',false);
									 $("#APP_DTLS").attr('disabled',false);
									 $("#file_Name").attr('disabled',false);

									 $("#email_subject").attr('disabled',false);
									 $("#sms_subject").attr('disabled',false);
									 $("#app_subject").attr('disabled',false);
									 $("#SHOW_BALANCE").attr('disabled',true);
									// document.getElementById("modify1").value = "Modify";
					  });
						$("#APP_DTLS").click(function(){

							if(document.getElementById("APP_DTLS").checked){
								document.getElementById('APP_Message').value=document.getElementById('Sms_Message').value;
								document.getElementById('app_subject').value=document.getElementById('sms_subject').value;
							}else{
								document.getElementById('APP_Message').value="";
								document.getElementById('app_subject').value="";
							}
						 });
						   if(document.getElementById("S_BALANCE").value=="Y")
						   {

						$("input[name='SHOW_BALANCE']").prop('checked', true);

				       }

    });


	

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
	function div_show4() {
		$("#backhidden4").fadeTo(200, 1);
		document.getElementById('abcdefg').style.display = "block";
		$("html").addClass("htmlcss");
		return true;

		}
	function div_close4()
	{

		$("#backhidden4").fadeOut(200);
		document.getElementById('abcdefg').style.display = "none";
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
								
								<form  method="POST" action="message_maint_modifying" onsubmit="return validation();">	
								
								 <div class="row">
					
								<button type="button"  id="back"  onclick="location.href='back'"    name="back" class="btn btn-primary"  style="margin-left:10px;">Cancel</button>

  <button type="button"  id="back1"  onclick="location.href='message_summary'"    name="back1" class="btn btn-primary"  style="margin-left:10px;">Back</button>

 <input type="submit"  id="S"  onsubmit="greeter()"  name="action" class="btn btn-primary" value="Save" style="margin-left:10px;"  />


   <button type="submit"  id="copy"  value="copy" name="action" class="btn btn-primary"  style="margin-left:10px;" >Copy</button>

  <button type="button"  id="modify"   name="action" class="btn btn-primary"  style="margin-left:10px;" >Modify</button>
  <input type="submit"  id="authorize"   name="action" class="btn btn-primary" value="Authorize" style="margin-left:10px;"  />

 <button type="button"  id="okd"  onclick="div_show4()"  name="action" class="btn btn-primary" value="Delete" style="margin-left:10px;" >Delete</button>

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
											
											  <textarea   type="text" class="form-control"  id="Sms_Message" name="Sms_Message" >${message}</textarea>
											  
											
										</div>
										</div>
										<div class="col-sm-1">
                                         <label id="Sms_Message_textarea_feedback" class="form-label" style="margin-top:30px;margin-left:-20px;"></label>
                                         </div>
                                         
                                         <div class="col-sm-3 col-xs-12">
										<div class="form-group">
										
											<label class="form-label" style="margin-top:30px;">Show Balance</label>
											
											<input type="checkbox" class="form-label" id="SHOW_BALANCE" name="SHOW_BALANCE" >
											  
											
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
											
											 <c:choose>
    <c:when test="${cust_cat=='OTHER'}">
 <select class="form-control" name="CUSTOMER_CATEGORY" id="Customer_Category" >
 <option  value="OTHER" selected>OTHER</option>
 <option  value="HNC">HNC</option>
</select>
</c:when>
    <c:when test="${cust_cat=='HNC'}">
 <select class="form-control" name="CUSTOMER_CATEGORY" id="Customer_Category" >
 <option  value="HNC" selected>HNC</option>
  <option  value="OTHER" >OTHER</option>
</select>
</c:when>
<c:otherwise>
 <select class="form-control" name="CUSTOMER_CATEGORY" id="Customer_Category">
</select>
</c:otherwise>
</c:choose>
											  
											
										</div>
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
										</div>
                                         
                                         <div class="col-sm-3 col-xs-12">
										<div class="form-group">
											 
											  <c:choose>
                                     <c:when test="${message==message1 }">
					 <label class="form-label"  style="margin-top:30px;"  > <input style="margin-right:10px;" type="checkbox" id="APP_DTLS" name="APP_DTLS" checked >Push Message Same As SMS</label>
			                          </c:when>

                                 <c:when test="${message==''}">
					 <label class="form-label"  style="margin-top:30px;" > <input style="margin-right:10px;" type="checkbox" id="APP_DTLS" name="APP_DTLS">Push Message Same As SMS</label>
			                      </c:when>
								<c:otherwise>
							 <label class="form-label"  style="margin-top:30px;" ><input style="margin-right:10px;" type="checkbox" id="APP_DTLS" name="APP_DTLS"   >Push Message Same As SMS</label>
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
						  <th width="25%" style="padding:5px;"><font color='white'>Message Group</font></th>
						  <th  width="75%" style="padding:5px;"><font color='white'>Description</font></th>
						    </tr>
						    </thead>

					</table>
        <div class="inner_table" style="background-color:white;">

        <div id="load">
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
					  <tr style="background-color: #3177b4; color: #ffffff; text-align: center;">
						  <th width="25%" style="padding:5px;"><font color='white'>Lang Code</font></th>
						  <th  width="75%" style="padding:5px;"><font color='white'>Lang Description</font></th>
						    </tr>
						    </thead>
					 	</table>
					 		 <div id="ajax11" style="background-color:white;">
					  <div class="inner_table"  id="nethu3">


            	 <table>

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
 <button type="button"  id="close" onclick="div_close4()"  name="action" class="btn btn-primary"  value="close" style="background-color:#3177b4;float:right;"><i class="fa fa-times" ></i></button> 
     <br><br>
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
    <button type = "button"  name="action" value="Ok" id="OK" class = "btn btn-primary" style="padding-left:29px;padding-right:29px;">Ok</button>
      </div>
      </div>

      </div>

      </div>
      </div>
  </div>
    
    <div class="table-responsive " id="gridd">
<table class=" table table-bordered col-md-12" cellspacing="0" border=1	width="100%" style="overflow-x: auto;">
				<thead>
					<tr
						style="overflow-x: auto; background-color: #3177b4; color: #ffffff;">

						<th>Auth Status</th>
						<th>Version</th>
                         <th>Maker</th>
                         <th>Maker Date Stamp</th>
                          <th>Checker</th>
                           <th>Checker Date Stamp</th>

					</tr>
				</thead>
				<tbody>
				 <tr>
			<td>${auth_status}</td>
			<td>${version_mod}</td>
			<td>${maker_ids}</td>
				<td>${maker_date_stamp}</td>
					<td>${authorizer}</td>
					<td>${authorizer_date_stamp}</td>
			 </tr>  <tr></tr>
			</tbody>
			</table>
			<tr>

   <td colspan="4" align="left">
  
   <button type="button"  id="initail"  name="action" class="btn btn-primary"    value="First" style="margin-left:5px;"><<</button>
   <button type="button"  id="previous"  name="previous" class="btn btn-primary"    value="previous" ><</button>
   <button type="button"  id="next"  name="next" class="btn btn-primary" value="next" >></button>
   <button type="button"  id="latest"  name="action" class="btn btn-primary"    value="Last" >>></button>


                    </td>


</tr>

			</div>
			
			<input type="hidden" id="autoclick" name="autoclick"  value="${LOV}">
 <input type="hidden" class="form-control"  name="fetch"  id="fetch"  value="${fetch}">
  <input type="hidden" class="form-control"  name="map"  id="map"  value="${map}">
    <input type="hidden" class="form-control"  name="size"  id="size"  value="${size}">
     <input type="hidden" class="form-control"  name="modify1"  id="modify1">



       <input type="hidden" name="summary" id="summary" value="${summary}">

            <input type="hidden" id="All" name="All"  value="${All}">
             <input type="hidden" class="form-control"  name="delete"  id="delete" value="${delete}">
             <input type="hidden" id="type" name="type">
               <input type="hidden" id="chk11" name="chk11" />
               <input type="hidden" id="chk12" name="chk12" />



                    <input type="hidden" class="form-control" id="previous_c" value="${previous}" name="previous_c">
	  <input type="hidden" class="form-control" id="next_c" value="${next}" name="next_c">
	   <input type="hidden" class="form-control" id="latest_c" value="${latest_id}" name="previous_c">
	  <input type="hidden" class="form-control" id="initial_c" value="${initial_id}" name="next_c">
	  <input type="hidden" class="form-control" id="searched_id" value="${searched_id}" name="searched_id">
               <input type="hidden" id="searched_id" name="id" value="${id}">
               <input type="hidden" class="form-control" id="query" value="${query}" name="query">
	  <input type="hidden" class="form-control" id="copy_val" value="${copy}" name="copy_val">
	   <input type="hidden" class="form-control" id="del" value="${del}" name="del">
	    <input type="hidden" class="form-control" id="auth_val" value="${auth1}" name="auth_val">
	    <input type="hidden" class="form-control" id="view" value="${view}" name="view">
	     <input type="hidden" class="form-control" id="create" value="${create}" name="create">
	  <input type="hidden" class="form-control" id="update" value="${update}" name="update">
	  <input type="hidden" class="form-control" id="role" value="${role_id}" name="role">
	  <input type="hidden" class="form-control" id="msggrp1" value="${tab_id}" name="msggrp1">
	   <input type="hidden" class="form-control" id="operation1" value="${operation}" name="operation1">
	   <input type="hidden" class="form-control" id="lang1" value="${lang}" name="lang1">
	  <input type="hidden" class="form-control" id="nback" value="${bshow}" name="nback">
	  <input type="hidden" id="S_BALANCE" name="S_BALANCE"  value="${SHOW_BALANCE}">
	  <input type="hidden" id="Customer_Category1" name="Customer_Category1"  value="${cust_cat}">
	   <input type="hidden" id="description1" name="description1"  value="${des}">
	   <input type="hidden" id="authstat" name="authstat"  value="${auth_status}">
	   <input type="hidden" id="vermod" name="vermod"  value="${version_mod}">

	   <input type="hidden" id="message1" name="message1"  value="${message}">
		<input type="hidden" id="email_message1" name="email_message1"  value="${email_Message}">
		<input type="hidden" id="push_message1" name="push_message1"  value="${message1}">
		<input type="hidden" id="filename1" name="filename1"  value="${file}">
			
    
  
   										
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