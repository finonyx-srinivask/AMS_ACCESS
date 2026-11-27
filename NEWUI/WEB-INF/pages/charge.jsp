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
 
 <!--Charge validation js  -->
 
 <script src="js/chagevalidations.js"></script>
 
 
	
	<!-- END SETTINGS -->
	
<script type="text/javascript">

$(document).ready(function(){
	/* $("#range1").keyup(function(){
		var value = $("#chargetype option:selected").text();
		  alert(value);
	}); */
	 $("#lov").hide();

	 $("#lov1").hide();
	 /* $("#save").hide(); */
	 $("#S").hide();
	 $("#email").hide();
	 $("#app").hide();
	 $("#sms").hide();
	 $("#back").hide();
	 $("#qy").hide();
	 $('input[type="text"]').attr("readonly", true);
	 $('input[type="number"]').attr("readonly", true);
	 document.getElementById("Tier").disabled = true;
	 document.getElementById("Slab").disabled = true;
	 document.getElementById("F").disabled = true;
	 document.getElementById("P").disabled = true;
	 document.getElementById("sms_Alert").disabled = true;
	 document.getElementById("email_Alert").disabled = true;
	 document.getElementById("app_Alert").disabled = true;
	 document.getElementById("separatecharges").disabled = true;
	 $('select').attr("disabled", true);
	 var p4=document.getElementById("view").value;
		var p5=document.getElementById("create").value;
		   if(p4==1){

				$("#q").show();

		   }
		   else{
			   $("#q").hide();
		   }
		   if(p5==1){
			   $("#n").show();
		   }
		   else{
			   $("#n").hide();
		   }

		   $("select#chargetype").change(function(){
		        var chargetype = $(this).children("option:selected").val();
			  //alert("hello");
			  if(chargetype == "T")
				  {
			  document.getElementById("range1").value ="";
				 document.getElementById("range2").value ="";
				 document.getElementById("range3").value="";
				document.getElementById("range4").value="";
			    document.getElementById("range5").value="";
				  document.getElementById("a_range1").value ="";
					 document.getElementById("a_range2").value ="";
					 document.getElementById("a_range3").value="";
					document.getElementById("a_range4").value="";
				    document.getElementById("a_range5").value="";
					  document.getElementById("s_range1").value ="";
						 document.getElementById("s_range2").value ="";
						 document.getElementById("s_range3").value="";
						document.getElementById("s_range4").value="";
					    document.getElementById("s_range5").value="";
						  document.getElementById("e_range1").value ="";
							 document.getElementById("e_range2").value ="";
							 document.getElementById("e_range3").value="";
							document.getElementById("e_range4").value="";
						    document.getElementById("e_range5").value="";
				  }

		   });
 $('#n').click(function(){

		 document.getElementById("success").innerHTML = "";
		 document.getElementById("error").innerHTML = "";
		 var chargeclass = document.getElementById('chargeclass').value;

		$("#lov").show();
		$("#save").hide();
		$("#S").show();
		$("#back").show();
		$("#n").hide();
		$("#q").hide();
		 $("#email").hide();
		 $("#app").hide();
		$("#lov1").hide();
		/* $("#all").show(); */
/* 		 $('input[type="text"]').attr("readonly", false); */
		 $('input[type="number"]').attr("readonly", false);
		 document.getElementById("Tier").disabled = false;
		 document.getElementById("Slab").disabled = false;
		 document.getElementById("F").disabled = false;
		 document.getElementById("P").disabled = false;
	 	 document.getElementById("sms_Alert").disabled = false;
		 document.getElementById("email_Alert").disabled = false;
		 document.getElementById("app_Alert").disabled = false;
		 document.getElementById("separatecharges").disabled = false;
		 document.getElementById("currency").readOnly = true;
	     document.getElementById("chargeclass").readOnly = false;




	     $("#lov").click(function(){


		 document.getElementById('mapping1').style.display = "block";
  		  $.get('currencyunit', {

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

				   var new_row=

					"<table><tr><td style='width:20%;'><input class='group_Name2'  name='' type='text'  value='"+data.CCY_CODE+"' style='padding-left:5px;width:100%;' readonly></td><td style='width:50%;'><input class='SUB1'  name='' type='text'  value='"+data.CCY_NAME+"' style='padding-left:5px;width:100%;' readonly></td></tr></table>";

					$("#nethu2").append(new_row);


		    	   });
		       });
	 });
	 $('#nethu2').on( 'click', '.group_Name2', function (e) {

			var val = $(this).closest('tr').find('.group_Name2').val();
			/* alert(val); */
			 document.getElementById("currency").value=val;
			$("#backhidden1").fadeOut(200);
			document.getElementById('abc1').style.display = "none";
			 $("html").removeClass("htmlcss");

			});
	 $('#nethu2').on( 'click', '.SUB1', function (e) {

			var val = $(this).closest('tr').find('.group_Name2').val();
			/* alert(val); */
			 document.getElementById("currency").value=val;
			$("#backhidden1").fadeOut(200);
			document.getElementById('abc1').style.display = "none";
			 $("html").removeClass("htmlcss");

			});
		 $('select').attr("disabled", false);
		 /* document.getElementById('ajaxerror').style.display ="none"; */



 });

	$('#q').click(function(){

		document.getElementById("success").innerHTML = "";
		 document.getElementById("error").innerHTML = "";
		 document.getElementById("Tier").checked = false;
		 $("#lov").hide();
		 $("#lov1").show();
		$("#save").hide();
		$("#back").show();
		$("#qy").show();
		$("#n").hide();
		$("#q").hide();

		 $("#lov1").click(function(){


			 document.getElementById('mapped9').style.display = "block";
	  		  $.get('ChargeQueryFetch', {

		       }, function(response) {
		    	   var select = $('#chargequery');
		    	   select.find('td').remove();
		    	   if(response=="")
		    		   {
		    		   document.getElementById('mapped9').value ="No data available";

		    		   document.getElementById('error').style.display="block";
		    		   document.getElementById('chargequery').style.display = "none";
		    		   }

			       response.forEach(function(data) {
                  /*  alert(data.charge_class); */
			    	   document.getElementById('error').style.display="none";
			    	   document.getElementById('chargequery').style.display = "block";

					   var new_row=

						"<table><tr><td style='width:20%;'><input class='chargeclass2'  name='' type='text'  value='"+data+"' style='padding-left:5px;width:100%;' readonly></td></tr></table>";

						$("#chargequery").append(new_row);


			    	   });
			       });
		 });
		 
		 $('#chargequery').on( 'click', '.chargeclass2', function (e) {

				var val = $(this).closest('tr').find('.chargeclass2').val();
				 document.getElementById("chargeclass").value=val;
				$("#backhidden2").fadeOut(200);
				document.getElementById('abc5').style.display = "none";
				 $("html").removeClass("htmlcss");

				});
		
		});

	 $('#back').click(function(){
  		 window.location="Charge";
	  	 });


});






function chargeCurrency()
{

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
function chargeClass()
{

	$("#backhidden2").fadeTo(200, 1);
	document.getElementById('abc5').style.display = "block";
      $("html").addClass("htmlcss");

	return true;
	}
function div_close2()
{
	$("#backhidden2").fadeOut(200);
	document.getElementById('abc5').style.display = "none";
	 $("html").removeClass("htmlcss");
	return true;
}

function myFunction()
{
	document.getElementById('error').innerHTML ="";
	var chargeclass = document.getElementById("chargeclass").value;
	var currency = document.getElementById("currency").value;
    if ((chargeclass != "")) {
    	
 $.post('chargeclass.web', {
	 chargeclass : chargeclass
					}, function(response) {
 		    	if(response != 0){
 		   	window.location="ChargeDetailsFecth?id="+response;
 		   
 		   return true;
 		    	}else{
 		    		
 	 		   	$("html").removeClass("htmlcss");
 		    		document.getElementById('error').innerHTML = "No data available";
 		    		return false;
 		    	}
});
 }
    else
    	{

    	if(chargeclass == "")
    		{
    		alert("Field Charge class is mandatory");
        	return false;
    		}
    /* 	else if(currency =="")
    		{
    		alert("Currency is mandatory");
        	return false;
    		} */

    	}
	}
function AvoidSpace(event) {
    var k = event ? event.which : window.event.keyCode;
    if (k == 32) return false;
}
/* function validate(ele) {
	alert("ele.val"+ele.val());
	return false;
	} */
	function mySave()
	{
		var chgcls = document.getElementById('availchargecls').value;
		/* alert(chgcls+"....."); */
		if(chgcls == '')
			{
			document.getElementById('availchargecls').value = "";
			$('#chargeclass').focus(); 
	return false;
			}
		else{
			return mySaveChargevalidation();
		}

	}
$(function () {
		   $('#chargeclass').bind('keypress', function (e) {
			    if ($('#chargeclass').val().length == 0) {
			        if (e.which == 0) { //space bar
			            e.preventDefault();
			        }
			        var valid = (e.which >= 48 && e.which <= 57) || (e.which >= 65 && e.which <= 90) || (e.which >= 97 && e.which <= 122);
			        if (!valid) {
			            e.preventDefault();
			        }
			    } else {
			        var valid = (e.which >= 48 && e.which <= 57) || (e.which >= 65 && e.which <= 90) || (e.which >= 97 && e.which <= 122 || e.which == 32 || e.which == 95 || e.which == 8);
			        if (!valid) {
			            e.preventDefault();
			        }
			    }
			});
		    $('.chargeclass1').click(function(e){

				var val = $(this).closest('tr').find('.chargeclass1').val();

				 document.getElementById("chargeclass").value=val;

				$("#backhidden2").fadeOut(200);
				document.getElementById('abc5').style.display = "none";
				 $("html").removeClass("htmlcss");
				});
		    $('.currency1').click(function(e){
				var val = $(this).closest('tr').find('.currency1').val();
				 document.getElementById("currency").value=val;

				$("#backhidden1").fadeOut(200);
				document.getElementById('abc1').style.display = "none";
				 $("html").removeClass("htmlcss");
				var cls = document.getElementById('chargeclass').value;

		 		var curr = document.getElementById('currency').value;


				});

		});














</script>
<!-- Below code for fetching currency description distinctly. -->
<script>
function myFunc() {

	var chargeclass = document.getElementById('chargeclass').value;

	$.get('currencyunit', {
		chargeclass:chargeclass
    }, function(response) {
    	if(response=="Charge class already exists please check Enter Query"){
    		document.getElementById('availchargecls').value ="Exists";
    		alert("Charge class already exists");
    		 document.getElementById('chargeclass').value = '';

    		 $("#backhidden1").fadeOut(200);
 			document.getElementById('abc1').style.display = "none";
 			 $("html").removeClass("htmlcss");


 			/* $('#chargeclass').focus();  */

    	}
    	else{
    		document.getElementById('availchargecls').value ="NotExists";
    	}
    	
    });


}
</script>
<!-- Above code for fetching currency description distinctly. -->

<!-- Below code for fetching Media dynamically. -->
<script>
function enable1() {
    $(document).ready(function(){

     	 var checked = $('input[name="separatecharges"]:checked');
         var checked1 = $('input[type="checkbox"]:checked');
         if((checked.length == 1) && (checked1.length == 1)){

         	 $("#all").show();
         }

            if($('input[name="separatecharges"]').prop("checked") == true){
            	 document.getElementById("sms_Alert").disabled = false;
            	 document.getElementById("email_Alert").disabled = false;
            	 document.getElementById("app_Alert").disabled = false;

            	 if($('input[name="sms_Alert"]').prop("checked") == true){
                     $("#sms").show();
                     $("#all").hide();
                 }
                 else if($('input[name="sms_Alert"]').prop("checked") == false){

                     $("#sms").hide();
                 }


                 if($('input[name="email_Alert"]').prop("checked") == true){

                     $("#email").show();
                     $("#all").hide();
                 }
                 else if($('input[name="email_Alert"]').prop("checked") == false){

                     $("#email").hide();
                 }


                 if($('input[name="app_Alert"]').prop("checked") == true){

                     $("#app").show();
                     $("#all").hide();
                 }
                 else if($('input[name="app_Alert"]').prop("checked") == false){

                     $("#app").hide();
                 }

           }
            else if($('input[name="separatecharges"]').prop("checked") == false){


            	$("#all").show(); // Is used for Common chargers not for Separate Charges
            	 $("#app").hide();
            	 $("#email").hide();
            	 $("#sms").hide();
            }



    });
}

</script>
<!-- Above code for fetching Media dynamically. -->

<style>
 table#all_Media{
    max-width:300px;
    border-collapse: collapse;
    float: left;
    margin-right: 5%;
  /*  width:45%; */
}
 table#all_Media tbody tr td {
	padding-top: 4px !important;
	padding-bottom: 4px !important;
	width: 100px;
	word-wrap: break-word;
	 text-align:center;
}
 table#rAmt{
    max-width:300px;
    border-collapse: collapse;
    float: left;
    margin-right: 5%;
  /*  width:45%; */
}
 table#rAmt>thead>tr>th {
 padding :7px !important;
 }
  table#all_Media>thead>tr>th {
 padding :7px !important;
 }
 table#rAmt
 {
 margin-bottom:5px !important;
 }
  table#all_Media
 {
 margin-bottom:5px !important;
 }
 table#rAmt tbody tr td {
	padding-top: 4px !important;
	padding-bottom: 4px !important;
	width: 100px;
	word-wrap: break-word;
	 text-align:center;
}
 table tr th {
    text-align:center;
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

.wrap {
	min-width:100% ;
}

.wrap table {
	min-width:100% ;
	table-layout: fixed;
}
	.inner_table{
	min-width:100% ;
	height: 192px;
	overflow-x: scroll;
	overflow-y:auto;
}

.panel {
	margin-bottom: 20px;
	background-color: #fff;
	border: 1px solid black;
	border-radius: 4px;
	-webkit-box-shadow: 0 1px 1px rgba(0, 0, 0, .05);
	box-shadow: 0 1px 1px rgba(0, 0, 0, .05)
}

.panel .panel-heading {
/*   padding: 20px;
  overflow: hidden;
  border-top-left-radius: 0;
  border-top-right-radius: 0;
  border: 0!important;
  height: 55px;
  font-size: 14px;
  font-weight: 600; */
  padding: 5px;
    overflow: hidden;
    border-top-left-radius: 0;
    border-top-right-radius: 0;
    border: 0!important;
    height: 30px;
    font-size: 14px;
    font-weight: 600;
    text-align: center;
    background-color: #3177b4;
    color: white;
}
.panel .panel-heading .panel-title {
  font-size: 14px;
  float: left;
  margin: 0;
  padding: 0;
  font-weight: 600;
}
.panel-heading {
  padding:32px 15px 0px;
  border-top-left-radius:0 !important;
  border-top-right-radius: 0 !important;
}
.panel-body {
	padding: 15px;
	height:350px;
	
	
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
					<li class="sidebar-item active">
						<a href="#Charg" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Charge</span>
              </a>
						<ul id="Charg" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item active"><a class="sidebar-link" href="Charge">Details</a></li>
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
							Charge Details
						</h1>
						<nav aria-label="breadcrumb">
							<ol class="breadcrumb">
								<li class="breadcrumb-item"><a href="#">Charge </a></li>
								<li class="breadcrumb-item active" aria-current="page">Charge Details</li>
							</ol>
						</nav>
					</div>
					<div class="row">
						<div class="col-12 col-xl-12">
							<div class="card">
								<div class="card-header">
									<h5 class="card-title">Charge Details</h5>
									
								</div>
								
								<div class="card-body">
								
								<form  method="post" action="ChargeCreation" >
								
								<input type="hidden" class="form-control" id="view" value="${view1}" name="view">
	     <input type="hidden" class="form-control" id="create" value="${create}" name="create">
	      <input type="hidden" class="form-control" id="update" value="${update}" name="update">
	        <input type="hidden" class="form-control" id="copy_val" value="${copy}" name="copy_val">
	   <input type="hidden" class="form-control" id="del" value="${del}" name="del">
	   <input type="hidden" class="form-control" id="auth_val" value="${auth}" name="auth_val">
	    <input type="hidden" id="availgroup" value="" name = "availgroup" >
	    <input type="hidden" id="availchargecls" value="" name = "availchargecls" >
	     <input type="hidden" id="rangevali" value="" name = "rangevali" >
	     <input type="hidden" id="seperaterequired" name = "seperaterequired" value="">
								
								 <div class="row">
					
								  <button type="button"  id="back"   name="action" class="btn btn-primary"  value = "Back" style="margin-left:10px;">Cancel</button>
   <button type="button"  id="n"  name="action" value="new" class="btn btn-primary" style="margin-left:10px;">New</button>
 <button type="button"  id="q"  name="action" class="btn btn-primary" value="EnterQuery" style="margin-left:10px;">Enter Query</button>
 <input type="submit"  id="S"   onclick="return mySave()" name="action" class="btn btn-primary" value="Save" style="margin-left:10px;" />
   <input type="button"  id="qy"  onclick="return myFunction();"  name="action" class="btn btn-primary" value="Execute Query" style="margin-left:10px;"/>
<label style="color:green;padding-top:7px;" id="success" class="control-label">&nbsp;${success}</label>
<label style="color:red;padding-top:7px;" class="control-label" id = "error">&nbsp;${error}</label>

 </div>
						
									 		<br>
									<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Charge Class</label><label style="color: red;padding-left:10px;">*</label>
											
											 <input type="text" class="form-control" id="chargeclass" name="chargeclass"  onkeyup="this.value = this.value.toUpperCase();" onfocusout="myFunc()"  onkeypress="return AvoidSpace(event);" required>
											
				                     	</div>				
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" >
                                   <a style="display:inline-block;padding-top:30px;" id="lov1" class="lov_Data1" ><img src="images/Lov.gif" width="22px" onclick="chargeClass()" style="margin-left:-20px;"></img></a>
                                        </div>
										
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											  <label class="form-label">Record Status </label>
      
                                        <select class="form-control" name="record_Stat" id="record_stat" required>
                                        <option value="O"  >Open</option>
                                        </select>
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
										 </div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											
											<label class="form-label">Currency</label><label style="color: red;padding-left:10px;">*</label>
											 <input type="text" class="form-control" id="currency" name="currency"  required >
											
																						
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
                                          <a style="display:inline-block;padding-top:30px;" id="lov" class="lov_Data" ><img src="images/Lov.gif" width="22px" onclick="chargeCurrency()" style="margin-left:-20px;"></img></a>
                                         </div>
										
																				
										</div>
										
										<div class="row">
										
										 <div class="col-sm-3 col-xs-12">
										<div class="form-group">
										<label class="form-label">Frequency</label><label style="color: red;padding-left:10px;">*</label>
											<select class="form-control" name="freq"   id="freq"   >

	               <!--  <option value="">Please select </option>
                    <option value="D">Daily</option> -->
                    <option value="M">Monthly</option>
                   <!--  <option value="Q">Quarterly</option>
                    <option value="H">Half Yearly</option>
                    <option value="Y">Yearly</option> -->
                    </select>
										</div>
										</div>
										
										  
										
										</div>
										
										<div class="row">
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label  class="control-label checkbox-inline"><input  type="checkbox"   name="separatecharges" value="separate" id="separatecharges" OnClick="enable1()"  style="margin-right:5px;"  />Separate Charges </label>
											
										</div>
										</div>
										
                                       
                                       </div>
                                       
                                       <div class="row">
                                         
                                         <div class="col-sm-3 col-xs-12">
										<div class="form-group">
										
											<label class="form-label">Media</label>
											
										<br>
											
											<label  class="control-label checkbox-inline"><input  type="checkbox"   class = "sm_alert" name="sms_Alert" value="S" id="sms_Alert" OnClick="enable1()" style="margin-right:5px;"/>SMS</label>


                                            <label style="margin-left:20px;" class="control-label checkbox-inline"><input type="checkbox" class = "em_alert" name="email_Alert" id="email_Alert" value="E" OnClick="enable1()" style="margin-right:5px;"/>Email</label>


                                            <label style="margin-left:20px;" class="control-label checkbox-inline"><input type="checkbox" class = "ap_alert" name="app_Alert" id="app_Alert" value="A" OnClick="enable1()" style="margin-right:5px;"/>Push</label>
											  
											 
											
										</div>
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
										</div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Charge Basis</label><label style="color: red;padding-left:10px;">*</label>
											
											 <select class="form-control" name="chargebasis"   id="chargebasis"   >

	                                         <option value="">Select</option>
                                         <option name="FP"  value="F" id="F" checked>Fee</option>
                                       <option name="FP"  value="P" id="P" >Count</option>
                                         </select>
											  
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
										</div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Charge Type</label><label style="color: red;padding-left:10px;">*</label>
											
											  <select class="form-control" name="chargetype"   id="chargetype">

	                                             <option value="">Select</option>
                                                 <option name="TS"   value="T" id="Tier"  checked>Tier</option>
                                                  <option name="TS"  value="S" id="Slab" >Slab</option>
                                                 </select>
											  
											
										</div>
										</div>
										
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
										</div>
										
										
										</div>
										
										<div class="row">
										
										
										
										
										<div class="table-responsive  col-md-4" id="sms">
            <div class="panel panel-default">
  <div class="panel-heading">SMS</div>
   <div class="panel-body">
   <div class="form-group">
     <label class="form-label" >Free Count</label>
                       

		                 <input style="width:48%;" type="number" class="form-control" id="s_freecount" name="s_freecount" onkeypress='return event.charCode >= 48 && event.charCode <= 57' >

	              
	               </div>
    	 <table id="rAmt"  width="100%"  class="table table-bordered col-md-12"  cellspacing="0" border=2>
    	 <thead>
    	  <!-- <thead style="background-color: #00ff00; color: #ffffff;text-align: center;">

    	  </thead>
    	 <tr>
            <td colspan="2" style="background-color: #3177b4; color: #ffffff;text-align: center;">SMS</td>
         </tr> -->
      <tr style="background-color: #3177b4; color: #ffffff;text-align: center;" >
                <th >Range</th>
                <th >Amount</th>
            </tr>
            </thead>
            <tbody>
            <tr>

            <td>   <input type="number" class="form-control" id="s_range1" name="s_range1" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>  <input type="number" step="any" class="form-control" id="s_amount1" name="s_amount1"  onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46'  > </td>
            </tr>
             <tr>
            <td>     <input type="number" class="form-control" id="s_range2" name="s_range2"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>     <input type="number" step="any" class="form-control" id="s_amount2" name="s_amount2"  onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46'  > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="s_range3" name="s_range3"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            <td>    <input type="number" step="any" class="form-control" id="s_amount3" name="s_amount3"  onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46'  >  </td>
            </tr>
             <tr>
            <td>   <input type="number" class="form-control" id="s_range4" name="s_range4" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >   </td>
            <td>     <input type="number" step="any" class="form-control" id="s_amount4" name="s_amount4" onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46'  > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="s_range5" name="s_range5" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
            <td>    <input type="number" step="any" class="form-control" id="s_amount5" name="s_amount5" onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46'  >  </td>
            </tr>

            </tbody>
        </table>
        </div>
        </div>
        </div>
       
        
     
        <div class="table-responsive  col-md-4" id="email">
            <div class="panel panel-default">
  <div class="panel-heading">Email</div>
   <div class="panel-body">
        <div class="form-group">
     <label class="form-label" >Free Count</label>
                       

		                 <input style="width:48%;" type="number" class="form-control" id="e_freecount" name="e_freecount" onkeypress='return event.charCode >= 48 && event.charCode <= 57' >

	              
	               </div>
        <table id="rAmt"  width="100%"  class="table table-bordered col-md-12"  cellspacing="50" border=2>
    	  <thead>
    	  <!-- <thead style="background-color: #00ff00; color: #ffffff;text-align: center;">

    	  </thead>
    	 <tr>
            <td colspan="2" style="background-color: #3177b4; color: #ffffff;text-align: center;">EMAIL</td>
         </tr> -->
      <tr style="background-color: #3177b4; color: #ffffff;text-align: center;" >
                <th >Range</th>
                <th >Amount</th>
            </tr>
            </thead>
            <tbody>
            <tr>

            <td>   <input type="number" class="form-control" id="e_range1" name="e_range1" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>  <input type="number" step="any" class="form-control" id="e_amount1" name="e_amount1"  onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46'  > </td>
            </tr>
             <tr>
            <td>     <input type="number" class="form-control" id="e_range2" name="e_range2"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>     <input type="number" step="any" class="form-control" id="e_amount2" name="e_amount2"  onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46'  > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="e_range3" name="e_range3"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            <td>    <input type="number" step="any" class="form-control" id="e_amount3" name="e_amount3"  onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46'  >  </td>
            </tr>
             <tr>
            <td>   <input type="number" class="form-control" id="e_range4" name="e_range4" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >   </td>
            <td>     <input type="number" step="any" class="form-control" id="e_amount4" name="e_amount4" onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46'  > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="e_range5" name="e_range5" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
            <td>    <input type="number" step="any" class="form-control" id="e_amount5" name="e_amount5" onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46'  >  </td>
            </tr>

            </tbody>
        </table>
        </div>
         </div>
          </div>
           
           
          
           <div class="table-responsive  col-md-4" id="app">
         <div class="panel panel-default">
  <div class="panel-heading">PUSH</div>
   <div class="panel-body">
     <div class="form-group">
     <label class="form-label" >Free Count</label>
                        

		                 <input style="width:48%;" type="number" class="form-control" id="a_freecount" name="a_freecount" onkeypress='return event.charCode >= 48 && event.charCode <= 57' >

	              
	               </div>
        <table id="rAmt"  width="100%"  class="table table-bordered col-md-12"  cellspacing="50" border=2>
    	 <thead>
    	  <!-- <thead style="background-color: #00ff00; color: #ffffff;text-align: center;">

    	  </thead>
    	 <tr>
            <td colspan="2" style="background-color: #3177b4; color: #ffffff;text-align: center;">APP</td>
         </tr> -->
      <tr style="background-color: #3177b4; color: #ffffff;text-align: center;" >
                <th >Range</th>
                <th >Amount</th>
            </tr>
            </thead>
            <tbody>
            <tr>

            <td>   <input type="number" class="form-control" id="a_range1" name="a_range1" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>  <input type="number" step="any" class="form-control" id="a_amount1" name="a_amount1"  onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46'  > </td>
            </tr>
             <tr>
            <td>     <input type="number" class="form-control" id="a_range2" name="a_range2"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>     <input type="number" step="any" class="form-control" id="a_amount2" name="a_amount2"  onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46'  > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="a_range3" name="a_range3"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            <td>    <input type="number" step="any" class="form-control" id="a_amount3" name="a_amount3"  onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46'  >  </td>
            </tr>
             <tr>
            <td>   <input type="number" class="form-control" id="a_range4" name="a_range4" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >   </td>
            <td>     <input type="number" step="any" class="form-control" id="a_amount4" name="a_amount4" onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46'  > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="a_range5" name="a_range5" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
            <td>    <input type="number" step="any" class="form-control" id="a_amount5" name="a_amount5" onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46'  >  </td>
            </tr>

            </tbody>
        </table>
        </div>
        </div>
        </div>
       
        
       
        <div class="table-responsive  col-md-4" id="all">
            <div class="panel panel-default">
  <div class="panel-heading">Selected Media</div>
   <div class="panel-body">
         <div class="form-group">
     <label class="form-label">Free Count</label>
                      

		                 <input  style="width:48%;" type="number" class="form-control" id="freecount" name="freecount" onkeypress='return event.charCode >= 48 && event.charCode <= 57' >

	             
	               </div>
        <table id="all_Media"  width="100%"  class="table table-bordered col-md-12"  cellspacing="50" border=2>
    	 <thead>

      <tr style="background-color: #3177b4; color: #ffffff;text-align: center;" >
                <th >Range</th>
                <th >Amount</th>
            </tr>
            </thead>
            <tbody>
            <tr>

            <td>   <input type="number" class="form-control" id="range1" name="range1" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>  <input type="number" step="any" class="form-control" id="amount1" name="amount1"  onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46'  > </td>
            </tr>
             <tr>
            <td>     <input type="number" class="form-control" id="range2" name="range2"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>     <input type="number" step="any" class="form-control" id="amount2" name="amount2"  onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46'  > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="range3" name="range3"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            <td>    <input type="number" step="any" class="form-control" id="amount3" name="amount3"  onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46'  >  </td>
            </tr>
             <tr>
            <td>   <input type="number" class="form-control" id="range4" name="range4" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >   </td>
            <td>     <input type="number" step="any" class="form-control" id="amount4" name="amount4" onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46'  > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="range5" name="range5" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
            <td>    <input type="number" step="any" class="form-control" id="amount5" name="amount5" onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46' >  </td>
            </tr>

            </tbody>
        </table>
        </div>
        </div>
        </div>
      
        
       
										
										</div>
										
									 
									
								
								
												
										<div id = "backhidden1">
  <div id="abc1" >
  <div style="background-color:white;">
  <button type="button"  id="close1" onclick="div_close1()"  name="action" class="btn btn-primary"  value="close" style="background-color:#3177b4;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button>
<div class="wrap1">
<div id="nethu3">
	<div  id="mapping1">
      <table class="head"    width="100%" class="table  table-bordered table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">

						<thead>
					  <tr style="background-color: #3177b4; color: #ffffff;text-align: center;">
						  <th width="18.5%" style="padding:5px;"><font color='white'>CURRENCY</font></th>
						  <th  width="50%" style="padding:5px;"><font color='white'>DESCRIPTION</font></th>
						    </tr>
						    </thead>
					</table>
					<div class="inner_table" style="background-color:white;" id="nethu2"  >
				  <table >

				  </table>
				 </div>
				 <div class="inner_table" style="background-color:white;" id="error"  >
				 <table>
				 <input type="text"  id="mapped9" name="mapped9" style="text-align:center;width:100%;color:red;" readonly />
				 </table>
				 </div>
			 </div>
			 </div>
			 </div>
			 </div>
			 </div>
  </div>
       
    <div id = "backhidden2">
  <div id="abc5" >
  <div style="background-color:white;">
  <button type="button"  id="close2" onclick="div_close2()"  name="action" class="btn btn-primary"  value="close" style="background-color:#3177b4;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button>
   <div class="wrap">
    <table class="head" class=" table table-bordered table-responsive" cellspacing="0" border=2>
     <tr>
     <th style="text-align:center;background-color:#3177b4;color:#ffffff;padding:5px;">Charge Class</th>
     </tr>
	 </table>
        <div class="inner_table" id="chargequery" >
             <table>
			 </table>
			 </div>
             <div class="inner_table" style="background-color:white;" id="error"  >
				 <table>
				 <input type="text"  id="mapped9" name="mapped9" style="text-align:center;width:100%;color:red;" readonly />
				 </table>
				 </div>
			 </div>
			 </div>
  </div>
  </div>  
    
    
    
   
   										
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