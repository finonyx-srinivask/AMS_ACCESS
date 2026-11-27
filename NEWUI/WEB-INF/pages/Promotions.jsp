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
/* table tr th {
padding: 15px;
font-size: 0.85em;
    color: #ffffff;
    text-align:center;
    line-height: 1.42857143;
}
 */
table{
    width:100%;
    border-collapse: collapse;
}


  .wrap {
	min-width: 100%;
	padding-bottom:50px;
}

.wrap table {
		min-width: 100%;
	table-layout: fixed;
}

/*  table tr td {
	padding: 1px;
	border: 1px solid #eee;
	width: 100px;
	word-wrap: break-word;
	align : left;
} */
.inner_table table tr td {
    padding-left: 2px;
	border: 1px solid black;
	word-wrap: break-word;
	text-align : left;
}
.inner_table {
	min-width: 100%;
	height:140px;
	overflow-y:auto;
	 overflow-x:scroll;
}

.wrap1 {
	min-width:100% ;
}

.wrap1 table {
	min-width:100% ;
	table-layout: fixed;
}
	.inner_table1 {
	min-width:100% ;
	height: 192px;
	overflow-x: scroll;
	overflow-y:auto;
}

.inner_table1 table tr td {
    padding-left: 2px;
	border: 1px solid black;
	word-wrap: break-word;
	text-align : center;
}
</style>
	
<script type="text/javascript">

	$(document).ready(function(){

		 $(window).keydown(function(event){
			    if(event.keyCode == 13) {
			      event.preventDefault();
			      return false;
			    }
			  });



			 var a2 = document.getElementById("cr").value;
			 var a5 = document.getElementById("vi").value;

		$('#allTextBox').find('input, textarea').attr('disabled',true);
		
		
		$('#inputgroupid').attr('disabled',true);
		 $('#subject').attr('disabled',true);
		 $('#group_Name').attr('disabled',true);
		 $('#msg_Descp').attr('disabled',true);
		 $('#sms_Descp').attr('disabled',true);
		 $('#app__sms_Alert').attr('disabled',true);
		 $('#app_Descp').attr('disabled',true);
		 
		 
		 
		   document.getElementById('qy').style.display ="none";
		   document.getElementById('back').style.display ="none";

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

			   document.getElementById('S').style.display ="none";

				 document.getElementById('lov').style.display = "none";
				 $("#lo").hide();

		 $('.type').click(function(e){

		  		//alert("Tt");

				var val = $(this).closest('tr').find('.group_Name2').val();

				var val1 = $(this).closest('tr').find('.type').val();


				 document.getElementById("acctype").value=val1;


				 document.getElementById("group_Name").value=val;

				$("#backhidden").fadeOut(200);
				document.getElementById('abc2').style.display = "none";
				 $("html").removeClass("htmlcss");
				});
		 $('.group_Name2').click(function(e){
				var val = $(this).closest('tr').find('.group_Name2').val();
				 document.getElementById("group_Name").value=val;

				$("#backhidden").fadeOut(200);
				document.getElementById('abc2').style.display = "none";
				 $("html").removeClass("htmlcss");

				});
				  $("#n").click(function(){

					//to clear label values

					  document.getElementById("sl").innerHTML = "";
					  document.getElementById("erro").innerHTML = "";
						//$('#allTextBox').find('input, textarea').attr('disabled',false);
						
						$('#inputgroupid').attr('disabled',false);
		 $('#subject').attr('disabled',false);
		 $('#group_Name').attr('disabled',false);
		 $('#msg_Descp').attr('disabled',false);
		 $('#sms_Descp').attr('disabled',false);
	     $('#app_Descp').attr('disabled',false);
						
					  document.getElementById('qy').style.display ="none";
					   document.getElementById('back').style.display ="block";


					   document.getElementById('q').style.display ="none";
						document.getElementById('n').style.display ="none";
						   document.getElementById('S').style.display ="block";

							 document.getElementById('lov').style.display = "none";
							   document.getElementById('fetching').style.display = "block";
		    		    	   document.getElementById('nethu3').style.display = "none";
		    		    	   $("#lo").show();
		    		    	   var val="";
		    		    	   $('.GroupName1').click(function(e){


		    		    		   $("#lov").show();
		    						 val = $(this).closest('tr').find('.GroupName1').val();
		    						 document.getElementById("inputgroupid").value=val;
		    						 $.post('promot',{
		    							 val : val
		    		 		        },function(response) {


		    		 		        	 var select = $('#newgroup');
		    			    	    	   select.find('td').remove();
		    			    	    	   if(response=="")
		    			    	    		   {
		    			    	    		   document.getElementById('newgroup').style.display = "none";
		    			    	    		   document.getElementById('error1').style.display = "block";
		    			    	    		   document.getElementById('mapped91').value ="No data available";

		    			    	    		   }

		    			    		       response.forEach(function(data) {

		    			    		    	   document.getElementById('newgroup').style.display = "block";

		    			    				   var new_row=


		    			    					"<table><tr><td style='width:50%;'><input class='group_Na' id='group_Name1' name='' type='text'  value='"+data.group_Name+"' style='padding-left:5px;width:100%;' readonly></td></tr></table>";

		    			    					$("#newgroup").append(new_row);


		    			    		    	   });
		    			    		       });
		    						$("#backhidden1").fadeOut(200);
		    						document.getElementById('abc1').style.display = "none";
		    						$("html").removeClass("htmlcss");
		    						});
			    		    	   $('#newgroup').on( 'click', '.group_Na', function ( user ) {
			    		    		   var va = $(this).closest('tr').find('.group_Na').val();
			    		    		   document.getElementById('group_Name').value = va;

			    		    		   $('#backhidden').fadeOut(200);
			    		    		   document.getElementById('abc2').style.display = "none";
			    		    		   $("html").addClass("htmlcss");
			    		    	   });

			    		    	    $('#Search_button').click(function(){



			    		       		var num1=document.getElementById('Src_Cust_Name').value;

			    		       		   $.post('SearchName', {
			    		       			  val:val,
			    		       			searchName:num1
			    		       	       }, function(response) {
			    		 		        	 var select = $('#newgroup');
			    			    	    	   select.find('td').remove();
			    			    	    	   if(response=="")
			    			    	    		   {

			    			    	    		   document.getElementById('newgroup').style.display = "none";
			    			    	               document.getElementById('error1').style.display = "block";
			    			    	    		   document.getElementById('mapped91').value ="No data available";

			    			    	    		   }

			    			    		       response.forEach(function(data) {

			    			    		    	   document.getElementById('newgroup').style.display = "block";

			    			    				   var new_row=


			    			    					"<table><tr><td style='width:50%;'><input class='group_Na' id='group_Name1' name='' type='text'  value='"+data.group_Name+"' style='padding-left:5px;width:100%;' readonly></td></tr></table>";

			    			    					$("#newgroup").append(new_row);


			    			    		    	   });
			    		       		       });

			    		   		 });
							  	$('#sms_Descp').attr('readonly', false);
							  	$('#msg_Descp').attr('readonly', false);
							  	$('#app_Descp').attr('readonly', false);
							  	 $("#app__sms_Alert").attr('disabled',false);


				  });
				  $("#q").click(function(){

						//to clear label values
						  document.getElementById("sl").innerHTML = "";
						  document.getElementById("erro").innerHTML = "";


							$('#allTextBox').find('input, textarea').attr('disabled',false);
							
							$('#inputgroupid').attr('disabled',false);
							 $('#subject').attr('disabled',false);
							 $('#group_Name').attr('disabled',false);
							
							  document.getElementById('qy').style.display ="block";
							   document.getElementById('back').style.display ="block";

							   document.getElementById('q').style.display ="none";
								document.getElementById('n').style.display ="none";


								   document.getElementById('S').style.display ="none";






									// document.getElementById('lov').style.display = "none";
									 $("#lo").show();
									 $("#app__sms_Alert").attr('disabled',true);
									 var eq_name="";
									 $('.GroupName1').click(function(e){
										 $("#lov").show();
										 eq_name = $(this).closest('tr').find('.GroupName1').val();
			    						 document.getElementById("inputgroupid").value=eq_name;

			    						 $("#backhidden1").fadeOut(200);
			    						 document.getElementById('abc1').style.display = "none";
			    						 $("html").removeClass("htmlcss");
									 });
									 $('#sms_Descp').attr('readonly', true);
									  	$('#msg_Descp').attr('readonly', true);
									  	$('#app_Descp').attr('readonly', true);

								  		 $("#lov").click(function(){
								  			//alert("Hello");

								  			 document.getElementById('fetching').style.display = "none";
											 document.getElementById('nethu3').style.display = "block";
									  		  $.get('delete5', {
								    			eq_name:eq_name
								    	       }, function(response) {

								    	    	   var select = $('#nethu2');
								    	    	   select.find('td').remove();
								    	    	   if(response=="")
								    	    		   {

								    	    		   document.getElementById('nethu2').style.display = "none";
								    	    		   document.getElementById('error').style.display="block";
								    	    		   document.getElementById('mapped9').value ="No data available";

								    	    		   }

								    		       response.forEach(function(data) {

								    		    	   /* document.getElementById('error').style.display="none";
								    		    	   document.getElementById('fetching').style.display = "none";
								    		    	   document.getElementById('nethu3').style.display = "block"; */
								    		    	   document.getElementById('nethu2').style.display = "block";

								    				   var new_row=
								    					"<table><tr><td style='width:50%;'><input class='group_Name2'  name='' type='text'  value='"+data.group_Name+"' style='padding-left:5px;width:100%;' readonly></td><td style='width:50%;'><input class='SUB1'  name='' type='text'  value='"+data.subject+"' style='padding-left:5px;width:100%;' readonly><input class='id'  name='' type='hidden'  value='"+data.original_Id+"' style='padding-left:5px;width:100%;' readonly></td></tr></table>";
								    					$("#nethu2").append(new_row);


								    		    	   });
								    		       });

									  	  });

									  		 $('#nethu2').on( 'click', '.group_Name2', function ( user ) {

												var val = $(this).closest('tr').find('.group_Name2').val();


												var val1 = $(this).closest('tr').find('.type').val();

												var val2 = $(this).closest('tr').find('.SUB1').val();
												var val3 = $(this).closest('tr').find('.id').val();



												 document.getElementById("group_Name").value=val;
												 document.getElementById("acctype").value=val1;
												 document.getElementById("subject").value=val2;
												 document.getElementById("originalid").value=val3;



												$("#backhidden").fadeOut(200);
												document.getElementById('abc2').style.display = "none";
												 $("html").removeClass("htmlcss");
									  		});

									  		 $('#nethu2').on( 'click', '.type', function ( user ) {

												var val = $(this).closest('tr').find('.group_Name2').val();


												var val1 = $(this).closest('tr').find('.type').val();

												var val2 = $(this).closest('tr').find('.SUB1').val();
												var val3 = $(this).closest('tr').find('.id').val();



												 document.getElementById("group_Name").value=val;
												 document.getElementById("acctype").value=val1;
												 document.getElementById("subject").value=val2;
												 document.getElementById("originalid").value=val3;



												$("#backhidden").fadeOut(200);
												document.getElementById('abc2').style.display = "none";
												 $("html").removeClass("htmlcss");
												});

									  		 $('#nethu2').on( 'click', '.SUB1', function ( user ) {
												var val = $(this).closest('tr').find('.group_Name2').val();


												var val1 = $(this).closest('tr').find('.type').val();

												var val2 = $(this).closest('tr').find('.SUB1').val();
												var val3 = $(this).closest('tr').find('.id').val();



												 document.getElementById("group_Name").value=val;
												 document.getElementById("acctype").value=val1;
												 document.getElementById("subject").value=val2;
												 document.getElementById("originalid").value=val3;



												$("#backhidden").fadeOut(200);
												document.getElementById('abc2').style.display = "none";
												 $("html").removeClass("htmlcss");
												});
									  		$('#Search_button').click(function(){
								                    var num1=document.getElementById('Src_Cust_Name').value;

							    		       		   $.post('Searchexcute', {
							    		       			eq_name:eq_name,
							    		       			searchName:num1
							    		       	       }, function(response) {

							    		 		        	 var select = $('#nethu2');
							    			    	    	   select.find('td').remove();

							    			    	    	   if(response=="")
							    			    	    		   {

							    			    	    		   document.getElementById('nethu2').style.display = "none";
							    			    	    		   document.getElementById('error').style.display = "block";
							    			    	    		   document.getElementById('mapped9').value ="No data available";
							    			    	    		   }
							    			    	    	   else
							    			    	    		   {

							    			    		       response.forEach(function(data) {

							    			    		    	   document.getElementById('nethu2').style.display = "block";

							    			    				   var new_row=


							    			    					"<table><tr><td style='width:50%;'><input class='group_Name2'  name='' type='text'  value='"+data.group_Name+"' style='padding-left:5px;width:100%;' readonly></td><td style='width:50%;'><input class='SUB1'  name='' type='text'  value='"+data.subject+"' style='padding-left:5px;width:100%;' readonly><input class='id'  name='' type='hidden'  value='"+data.original_Id+"' style='padding-left:5px;width:100%;' readonly></td></tr></table>";
							    			    					$("#nethu2").append(new_row);


							    			    		    	   });
							    			    	    		   }


							    		       		       });

							    		   		 });

					  });



				    $("#nethu1").click(function(){

			        	  $('.subject1').click(function(e){

								var val = $(this).closest('tr').find('.subject1').val();

								 document.getElementById("subject").value=val;

								$("#backhidden2").fadeOut(200);
								document.getElementById('abc3').style.display = "none";
								 $("html").removeClass("htmlcss");


								});
			        });
             $('.language').click(function(e){

						var val = $(this).closest('tr').find('.language').val();


						 document.getElementById("branch_Code").value=val;


						$("#backhidden1").fadeOut(200);
						document.getElementById('abc2').style.display = "none";
						 $("html").removeClass("htmlcss");
						});

    });

	 $(function() {

		 $('form').submit(function(e) {

			 var sms_Descp = document.getElementById('sms_Descp').value;
			 var msg_Descp = document.getElementById('msg_Descp').value;
			 var app_Descp = document.getElementById('app_Descp').value;
		/* 	 alert(sms_Descp+"...");
			 alert(msg_Descp+"...");
			 alert(app_Descp+"...");  */
			 if(sms_Descp != "" || msg_Descp != "" || app_Descp != "")
				 {
				 $("#loaderHidden").fadeTo(200, 1);
		    		document.getElementById('loader').style.display = "block";

				 }
			 else{

		    		 alert("Field SMS message or Email message or App message is mandatory");
					 return false;
			 }

		 });
	 });


 function enableTextBox3() {

    if (document.getElementById("app__sms_Alert").checked == true)
    	{

    	document.getElementById('app_Descp').value =document.getElementById("sms_Descp").value;

    	}
    else
	       {

		 document.getElementById('app_Descp').value = "";

	       }


}


function div_show() {
	document.getElementById("Src_Cust_Name").value =  "";
	var inpugid = document.getElementById("inputgroupid").value;
	/* alert(inpugid); */
	if(inpugid != ""){
		if(inpugid=='Account Class')
		{
			document.getElementById("GroupNameLov").style.display = 'none';
			document.getElementById("AccountClassLov").style.display = 'block';
		}
		else
		{
			document.getElementById("AccountClassLov").style.display = 'none';
			document.getElementById("GroupNameLov").style.display = 'block';
		}
	}
	else{

		document.getElementById('inputgroupid').value = "";
		document.getElementById('group_Name').value = "";
	}

	$("#backhidden").fadeTo(200, 1);
	document.getElementById('abc2').style.display = "block";
	document.getElementById('fetching').style.display = "block";
	   document.getElementById('nethu3').style.display = "none";
	   $("html").addClass("htmlcss");

	   var tb = document.getElementById("PromValueHead");
	   var tb1 = document.getElementById("EQPromValHead");
	   if(inpugid=='Account Class')
		{
		   tb.getElementsByTagName("th")[1].style.display = "none";
		   tb.getElementsByTagName("th")[0].style.display = "block";

		   tb1.getElementsByTagName("th")[1].style.display = "none";
		   tb1.getElementsByTagName("th")[0].style.display = "block";
		}
		else
		{
			tb.getElementsByTagName("th")[0].style.display = "none";
			tb.getElementsByTagName("th")[1].style.display = "block";

			tb1.getElementsByTagName("th")[0].style.display = "none";
			tb1.getElementsByTagName("th")[1].style.display = "block";
		}



	return true;

	}
function div_close()
{
	$("#backhidden").fadeOut(200);
	document.getElementById('abc2').style.display = "none";
	 $("html").removeClass("htmlcss");
	return true;
}

function groupName()
{

	document.getElementById("group_Name").value ="";
	document.getElementById("subject").value ="";
	$("#backhidden1").fadeTo(200, 1);
	document.getElementById('abc1').style.display = "block";
	$("html").addClass("htmlcss");
	return true;
}
function div_close1()
{
	$("#backhidden1").fadeOut(200);
	document.getElementById('abc1').style.display = "none";
	$("html").removeClass("htmlcss");
	return true;
}

function div_show2() {

	$("#backhidden2").fadeTo(200, 1);
	document.getElementById('abc3').style.display = "block";
	 $("html").addClass("htmlcss");
	return true;

	}

function div_close2()
{
	$("#backhidden2").fadeOut(200);
	document.getElementById('abc3').style.display = "none";
	 $("html").removeClass("htmlcss");
	return true;
}

function myFunction(){
    var x = document.getElementById("group_Name");

    x.value ="";
}
function myFunc(){
	var check = document.getElementById("inputgroupid");
	check.value="";
}

function MakerEither()
{

 var originalid=document.getElementById("originalid").value ;

 var p_type=document.getElementById("inputgroupid").value ;
 var p_value=document.getElementById("group_Name").value ;
 var p_sub=document.getElementById("subject").value ;


   if (originalid!='' && p_type!='' && p_value!='' && p_sub!='') {


	$.post('originalid.web', {
		originalid:originalid
					}, function(response) {
 		    	if(response!=0){
 		    		window.location="promotion_fetch?id="+response;
 		    		$("#loaderHidden").fadeTo(200, 1);
		    		document.getElementById('loader').style.display = "block";
 		    	return true;
 		    	}
 		    	else{
 		    		alert("No data available");
 		    		return false;
 		    	}



					});
   }
   else{
		 alert("Field promotion type and value is mandatory");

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
					<li class="sidebar-item ">
						<a href="#Message" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Message</span>
              </a>
						<ul id="Message" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item "><a class="sidebar-link" href="messagemaintenance">Details</a></li>
							<li class="sidebar-item"><a class="sidebar-link" href="message_summary">Summary</a></li>
						</ul>
					</li>
					</c:if>
					<c:if test="${screen.SCREEN_ID == 'PMT' && screen.has_Read_Permission == true}">
					<li class="sidebar-item active">
						<a href="#Promotions" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Promotions</span>
              </a>
						<ul id="Promotions" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item active"><a class="sidebar-link" href="promotions">Details</a></li>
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
							Promotion Details
						</h1>
						<nav aria-label="breadcrumb">
							<ol class="breadcrumb">
								<li class="breadcrumb-item"><a href="#">Promotions</a></li>
								<li class="breadcrumb-item active" aria-current="page">Promotion Details</li>
							</ol>
						</nav>
					</div>
					<div class="row">
						<div class="col-12 col-xl-12">
							<div class="card">
								<div class="card-header">
									<h5 class="card-title">Promotion Details</h5>
									
								</div>
								
								<div class="card-body">
								
								<form  method="POST" action="promotionsSave" onsubmit="return validation();">	
								
								 <div class="row">
					
								<button type="button"  id="back"   name="back"   onclick="location.href='backPromo'"  class="btn btn-primary" style="margin-left:10px;" >Cancel</button>

 <button type="button"  id="n"  name="action"  class="btn btn-primary" style="margin-left:10px;" >New</button>


 <button type="button"  id="q"  name="action" class="btn btn-primary"  style="margin-left:10px;">Enter Query</button>

 <input type="submit"  id="S"  onsubmit="greeter()"  name="action" class="btn btn-primary" value="Save" style="margin-left:10px;"/>


   <input type="button"  id="qy"    name="action" class="btn btn-primary" value="Execute Query" onclick="return MakerEither();" style="margin-left:10px;" />
 <label style="color:green;padding-top:7px;" class="control-label" id="sl">&nbsp;${save}</label>
 <label style="color:red;padding-top:7px;" class="control-label" id="erro">&nbsp;${error}</label>

 </div>
						
									 		<br>
									<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Promotion Type</label><label style="color: red;padding-left:10px;">*</label>
											
											 <input type="text" class="form-control" id="inputgroupid" name="groupid"  value="${groupid}" required onkeyup="myFunc()" >
												
											
											
				                     	</div>				
										</div>
										 <div class="col-sm-1 col-xs-2  LoVicon" style="" >
                                         <a style="display:inline-block;padding-top:30px;margin-left:-20px;" id="lo" class="lov_Data1" ><img src="images/Lov.gif" width="22px" onclick="groupName()" ></img></a>
                                         </div>
										
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Subject</label><label style="color: red;padding-left:10px;">*</label>
											
											<textarea   type="text"  class="form-control"  id="subject" name="subject" required >${subject}</textarea>
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
										 </div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Promotion Value</label><label style="color: red;padding-left:10px;">*</label>
											
											<input type="text" class="form-control"  name="group_Name"  id="group_Name"  value="${group1}"  required onkeyup="myFunction()" >
											
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
                                         <img onclick="div_show()" src="images/Lov.gif" class="img-rounded" width="22px" alt="Cinque Terre"  id="lov"  style="display:inline-block;padding-top:30px;margin-left:-20px;">
                                         </div>
										
																				
										</div>
										
										<div class="row">
										
										 <div class="col-sm-3 col-xs-12">
										<div class="form-group">
										<label class="form-label">Email Message</label>
											 <textarea   type="text"   class="form-control"  id="msg_Descp" name="msg_Descp" >${email}</textarea>
										</div>
										</div>
										
										  <div class="col-sm-1 col-xs-2 LoVicon" style="">
										 </div>
										
										
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">SMS Message</label>
											
											  <textarea    class="form-control" id="sms_Descp" name="sms_Descp"   >${sms}</textarea>
											  
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
										 </div>
										
										
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
										<label class="form-label" style="padding-bottom:35px;"></label>
											<label class="control-label  checkbox-inline " for="maturity_date"  >
                                           <input type="checkbox" name="app__sms_Alert" id="app__sms_Alert" OnClick="enableTextBox3();" style="margin-right:5px;" />Push Message Same As SMS</label>
											
										</div>
										</div>
										
										</div>
										
										<div class="row">
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Push Message</label>
											
											 <textarea   type="text"  class="form-control" id="app_Descp" name="app_Descp"  ></textarea>
											  
											
										</div>
										</div>
										
										
										</div>
										
										
										
									
								
												
										<div id = "backhidden">
<div id="abc2">
 <div style="background:white;">
<button type="button"  id="close" onclick="div_close()"  name="action" class="btn btn-primary"  value="close" style="background-color:#3177b4;float:right;"><i class="fa fa-times" ></i></button> 
<div class="row" style="padding-left:30px;">
<div class="col-xs-12">
<div class="col-xs-6">
<div class="form-group" style="text-align:left;margin-bottom: 2px;">
<label id ="AccountClassLov" class="col-xs-12">Account Class</label>
<label id ="GroupNameLov" class="col-xs-12">Group Name</label>
</div>
<div class="form-group" style="margin-bottom: 2px;" >
<div class="col-xs-12">
<input type="text" id="Src_Cust_Name" name="Src_Cust_Name" onkeyup="this.value = this.value.toUpperCase();" class="form-control" />
	</div>
	</div>
	</div>
	<div class="col-xs-4">
   <div class="form-group" style="margin-bottom: 15px;">
     <div class="col-xs-12" style="padding-top:15px;text-align:center;">
	<input type="button" value="Search" id="Search_button"  name="Search_button" class="btn btn-primary" class="form-control">
	 </div>
	</div>
	 </div>
	</div>
	</div>
	</div>
<div class="wrap">
   <div id="fetching">
					  <table class="head" id="PromValueHead"  width="100%" class="table  table-bordered table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">

						<thead>
					  <tr style="background-color: #3177b4; color: #ffffff;text-align: center;">

						<th width="100%" style="text-align:center;background-color:#3177b4;color:#ffffff;padding:5px;"><font color='white'>Account Class</font></th>
						  <th width="100%" style="text-align:center;background-color:#3177b4;color:#ffffff;padding:5px;"><font color='white'>Group Names</font></th>

						    </tr>
						    </thead>
					</table>

        <div class="inner_table" style="background-color:white;" id="newgroup" >
            	 <table>
						 <c:forEach var="screen" items="${group}">
						    <tr>
						   <td style="width:75%;">
        <input type='text' class='group_Name2' value="${screen.group_Name}" id="group_Name2"  style="padding-left:5px;width:100%;"   readonly/>

          </td>
				</tr>

					</c:forEach>

				 </table>
				 </div>

				 <div class="inner_table" style="background-color:white;" id="error1"  >
				 <table>
				 <input type="text"  id="mapped91" name="mapped91" style="text-align:center;width:100%;color:red;" readonly>
				 </table>
				 </div>

			 </div>
			 <div id="nethu3">


			  <table class="head"  id="EQPromValHead"  width="100%" class="table  table-bordered table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">

						<thead>
					  <tr style="background-color: #3177b4; color: #ffffff;text-align: center;">
						  <th width="100%" style="padding:5px;"><font color='white'>Account Class</font></th>
						  <th width="100%" style="padding:5px;"><font color='white'>Group Names</font></th>
						  <th  width="50%" style="padding:5px;"><font color='white'>Subject</font></th>
						    </tr>
						    </thead>
					</table>
					<div class="inner_table" style="background-color:white;" id="nethu2"  >
				  <table >

				  </table>
				 </div>
				 <div class="inner_table" style="background-color:white;" id="error"  >
				 <table>
				 <input type="text"  id="mapped9" name="mapped9" style="text-align:center;width:100%;color:red;" readonly>
				 </table>
				 </div>
			 </div>
			 </div>
  </div>
  </div> 
     
    <div id = "backhidden1">
  <div id="abc1" >
  <div style="background-color:white;">
  <button type="button"  id="close1" onclick="div_close1()"  name="action" class="btn btn-primary"  value="close" style="background-color:#3177b4;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button>
<div class="wrap1">
    <table class="head1" class=" table table-bordered table-responsive" cellspacing="0" border=2>


					  <tr>
						  <th style="text-align:center;background-color:#3177b4;color:#ffffff;padding:5px;">Promotion Type</th>

						    </tr>
					</table>
        <div class="inner_table1">

 <table>
   <c:choose>
 <c:when test="${not empty Group}">
					 	 <c:forEach var="screen" items="${Group}">

						    <tr >
						   <td style="text-align:center;">
        <input type='text' class='GroupName1' value="${screen}" id="GroupName1" style="padding-left:5px;width:100%;" readonly/>

          </td>
				</tr>

					</c:forEach>
			</c:when>
			</c:choose>
			 </table>
			 </div>

			 </div>
			 </div>
  </div>
  </div>    
    
    
   <div id = "backhidden2">
  <div id="abc3">

 <button type="button"  id="close" onclick="div_close2()"  name="action" class="btn btn-primary"  value="close" style="background-color:#3177b4;float:right;margin-bottom:2px;"><i class="fa fa-times" ></i></button>
   <div style="background-color:white;">
<div class="wrap">
    		  <table class="head"    width="100%" class="table  table-bordered table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">

						    	<thead>
					  <tr style="background-color: #3177b4; color: #ffffff;font-size: 12px; text-align: center;">
						  <th width="100%"><font color='white'>Subject</font></th>

						    </tr>
						    </thead>

			</table>

					 <div class="inner_table" style="background-color:white;">
         <div id="mappingval">
            	 <table class="messages"  id="nethu1" >


				 </table>
    </div>

				 <div id="mappingval1" style="text-align:center;color: red;" >
					<input type="text" id="mapped" name="mapped"  readonly>
    </div>

  </div>
  </div>
  </div>
  </div>
  </div>
  
 <div id="backhidden4">
  <div id="abcdefg">
  <button type="button"  id="close" onclick="div_close4()"  name="action" class="btn btn-primary"  value="close" style="background-color:#3177b4;float:right;"><i class="fa fa-times" ></i></button> 
    <br>
     <div class="row " style="padding-left:50px;padding-right:50px;">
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
    
    
   <input type="hidden" id="autoclick" name="autoclick"  value="${LOV}">
 <input type="hidden" class="form-control"  name="fetch"  id="fetch"  value="${fetch}">
  <input type="hidden" class="form-control"  name="map"  id="map"  value="${map}">
    <input type="hidden" class="form-control"  name="size"  id="size"  value="${size}">
     <input type="hidden" class="form-control"  name="modify1"  id="modify1">
        <input type="hidden" id="mod" name="mod"  value="${mode}">
      <input type="hidden" id="version" name="version" value="${version}">
       <input type="hidden" id="once_auth" name="once_auth"  value="${once_auth}">
        <input type="hidden" id="auth_stat" name="auth_stat" value="${auth_stat}" >
<input type="hidden" class="form-control"  name="authorize1"  id="authorize1" value="${authorize1}">
    <input type="hidden" id="Blur" name="Blur"  value="${Blur}">
     <input type="hidden" id="BlurPreviour" name="BlurPreviour"  value="${BlurPreviour}">
       <input type="hidden" name="summary" id="summary" value="${summary}">
         <input type="hidden" id="okdelete11" name="okdelete11"  value="${okdelete}">
            <input type="hidden" id="All" name="All"  value="${All}">
             <input type="hidden" class="form-control"  name="delete"  id="delete" value="${delete}">



               <input type="hidden" id="chk11" name="chk11" />
               <input type="hidden" id="chk12" name="chk12" />
              <input type="hidden" id="promoid" name="promoid"  value="${promoid}" />
                  <input type="hidden" id="originalid" name="originalid"  value="${originalid}" />
                    <input type="hidden" id="auth_stat2" name="auth_stat2"  value="${auth_stat2}" />

            <input type="hidden" id="acctype" name="acctype"  value="${accountclass}"/>

               <input type="hidden" id="grou" name="grou"   value="${group1}"/>
 <input type="hidden" id="a" name="a"  value="${AT}">
   <input type="hidden" id="c" name="c"  value="${CP1}">
   <input type="hidden" id="cr" name="cr"  value="${CR}">
   <input type="hidden" id="up" name="up"  value="${UP}">
   <input type="hidden" id="de" name="de"  value="${DE}">
   <input type="hidden" id="vi" name="vi"  value="${VI}">
   										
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