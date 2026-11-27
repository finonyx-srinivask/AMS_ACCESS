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
	table#dynamic .form-group
{
margin-bottom:0px;
}

table tr th {
    text-align:center;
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
	padding: 15px
}


</style>
	<script type="text/javascript">

	$(document).ready(function(){



		 $('#back').click(function(){


		  		window.location="customermaintenanceadd";
		  	 });
		 var f=$('#custcategory1').val();
		 $.get('Customer_Categoryadd.web', {

		        }, function(response) {

		        	//var data1=response[0];

		        var select = $('#Customer_Category');
		        //select.find('option').remove();
		          $('<option>').val("").text("Select").appendTo(select);


		      $.each(response, function(index, value) {

		    	  $('<option>').val(value).text(value).appendTo(select);

		      });
		      setTimeout(function(){document.getElementById("Customer_Category").value =f;}, 600);
			});
		/*  $('#selectAll').click(function(e) {
				//alert("hello");
				  var table = $(e.target).closest('table');
				  $('td:first-child input:checkbox', table).prop('checked', this.checked);
				}); */
		/* $("#Ok").click(function(){
    	   	var id_delete=$("#multi_del").val();

    	    if(id_delete!=''){

    	   		window.location="customer_screen_Edit_deleteadd?grplist="+id_delete;

    	    }

    	}); */


		/* document.getElementById('chgcls').style.display = "none"; */
		 var return_back=document.getElementById("fetch").value;

		 var comp_val="fetch";

		 if(return_back==comp_val){



			   document.getElementById('back').style.display ="block";



			   document.getElementById('gridd').style.display ="block";
			 	 var p5=document.getElementById("previous_c").value;
				   var p6=document.getElementById("next_c").value;
				   var p7=document.getElementById("latest_c").value;
				   var p8=document.getElementById("initial_c").value;
				   var p9=document.getElementById("id").value;
				   var vermod = document.getElementById("vermod").value;
				   var previous_cvermod=document.getElementById("previous_cvermod").value;
				   var next_cvermod=document.getElementById("next_cvermod").value;
				   var latest_cvermod=document.getElementById("latest_cvermod").value;
				   var initial_cvermod=document.getElementById("initial_cvermod").value;

				   var p=document.getElementById("copy_val").value;
			  	   var p1=document.getElementById("auth_val").value;
			  	   var p2=document.getElementById("del").value;
			  	   var p3=document.getElementById("update").value;


				   $("#previous").hide();
				   $("#next").hide();
				   $("#latest").hide();
				   $("#initail").hide();

				   if(previous_cvermod!=''){

					   $("#previous").show();
					    $("#initail").show();

				   }else{
					   $("#previous").show();
					   $("#previous").attr('disabled','disabled');
					   $("#initail").show();
					    $("#initail").attr('disabled','disabled');
				   }
			if(next_cvermod!=''){
				   $("#next").show();
				   }else{
					   $("#next").show();
					   $("#next").attr('disabled','disabled');
				   }
			if(latest_cvermod!=''){
				if(latest_cvermod==vermod){
					 $("#latest").show();
					   $("#latest").attr('disabled','disabled');

				}else{
				   $("#latest").show();
				}
				   }else{
					   $("#latest").show();
					   $("#latest").attr('disabled','disabled');
				   }


 	   		  if(p1==1){

 	   			  $("#authorize").show();
 	   		   }
 	   		  else
 	   			  {
 	   			 $("#authorize").hide();
 	   			  }
 	   	if(p2==1){

 	   		 $("#okd").show();
 	   		   }
 	   	else
 	   		{
 	   		$("#okd").hide();

 	   		}
 	   	if(p3==1){

 	   		 $("#modify").show();
 	   	}
 	   	else
 	   		{
 	   	 $("#modify").hide();
 	   		}
 		/* var accno = document.getElementById("Account_Number").value; */
 	/* 	var email = document.getElementById("email_id_1").value;
 		var mobno = document.getElementById("Mobile_no_1").value; */
			 $('#previous').click(function(){
			  		window.location="customer_screen_Edit_deleteadd?id="+p5+"&vermod="+previous_cvermod;

			  	 });
			  	 $('#next').click(function(){
			   		window.location="customer_screen_Edit_deleteadd?id="+p6+"&vermod="+next_cvermod;

			   	 });
			  	 $('#latest').click(function(){
			   		window.location="customer_screen_Edit_deleteadd?id="+p7+"&vermod="+latest_cvermod;

			   	 });
			   	 $('#initail').click(function(){
			    		window.location="customer_screen_Edit_deleteadd?id="+p8+"&vermod="+initial_cvermod;

			    	 });





			     if(document.getElementById("alert").value=="Y")
				   {

				$("input[name='alert_enabled']").prop('checked', true);

		       }
			     if(document.getElementById("bdy").value=="Y")
				   {

				$("input[name='birthday']").prop('checked', true);

		       }
				   if(document.getElementById("drmcy").value=="Y")
				   {

				$("input[name='dormancy']").prop('checked', true);

		       }
				   if(document.getElementById("loan").value=="Y")
				   {

				$("input[name='loans']").prop('checked', true);

		       }
				   if(document.getElementById("td").value=="Y")
				   {

				$("input[name='deposit']").prop('checked', true);

		       }
				   if(document.getElementById("checqe").value=="Y")
				   {

				$("input[name='cheque']").prop('checked', true);

		       }
				   if(document.getElementById("dly").value=="Y")
				   {

				$("input[name='daily_statement']").prop('checked', true);

		       }
				   if(document.getElementById("mty").value=="Y")
				   {

				$("input[name='monthly_statement']").prop('checked', true);

		       }
				   if(document.getElementById("si").value=="Y")
				   {

				$("input[name='standing_inst']").prop('checked', true);

		       }

			   if(document.getElementById("s_enabled").value=="Y")
			   {

			$("input[name='sms_enabled']").prop('checked', true);
	       }
			   if(document.getElementById("e_enabled").value=="Y")
			   {

			$("input[name='email_enabled']").prop('checked', true);
	       }
			   /* if(document.getElementById("p_enabled").value=="Y")
			   {

			$("input[name='push_enabled']").prop('checked', true);
	       } */
			   if(document.getElementById("S_CR").value=="Y")
			   {

			$("input[name='sms_cr']").prop('checked', true);


	       }

			   if(document.getElementById("S_DR").value=="Y")
			   {

			$("input[name='sms_dr']").prop('checked', true);


	       }

			   if(document.getElementById("S_OTHER").value=="Y")
			   {

			$("input[name='sms_other']").prop('checked', true);

	       }

			   if(document.getElementById("S_ACC_MASK").value=="Y")
			   {

			$("input[name='sms_acc_mask']").prop('checked', true);

	       }
			   if(document.getElementById("E_CR").value=="Y")
			   {

			$("input[name='email_cr']").prop('checked', true);


	       }

			   if(document.getElementById("E_DR").value=="Y")
			   {

			$("input[name='email_dr']").prop('checked', true);


	       }

			   if(document.getElementById("E_OTHER").value=="Y")
			   {

			$("input[name='email_other']").prop('checked', true);

	       }
			   if(document.getElementById("E_ACC_MASK").value=="Y")
			   {

			$("input[name='email_acc_mask']").prop('checked', true);

	       }

			  /*  if(document.getElementById("P_CR").value=="Y")
			   {

			$("input[name='push_cr']").prop('checked', true);


	       }

			   if(document.getElementById("P_DR").value=="Y")
			   {

			$("input[name='push_dr']").prop('checked', true);


	       }

			   if(document.getElementById("P_OTHER").value=="Y")
			   {

			$("input[name='push_other']").prop('checked', true);

	       }
			   if(document.getElementById("P_ACC_MASK").value=="Y")
			   {

			$("input[name='push_acc_mask']").prop('checked', true);

	       } */



			   if(document.getElementById("S_SHOW_BALANCE").value=="Y")
			   {

			$("input[name='sms_show_balance']").prop('checked', true);

	       }
			   if(document.getElementById("E_SHOW_BALANCE").value=="Y")
			   {

			$("input[name='email_show_balance']").prop('checked', true);

	       }
			  /*  if(document.getElementById("P_SHOW_BALANCE").value=="Y")
			   {

			$("input[name='push_show_balance']").prop('checked', true);

	       } */
			   if(document.getElementById("SMS_Monthly_SHOW_BALANCE1").value=="Y")
			   {

			$("input[name='show_monthly_balance_sms']").prop('checked', true);

	       }
			   if(document.getElementById("SMS_Weekly_SHOW_BALANCE1").value=="Y")
			   {

			$("input[name='show_weekly_balance_sms']").prop('checked', true);

	       }

			   if(document.getElementById("EMAIL_Monthly_SHOW_BALANCE1").value=="Y")
			   {

			$("input[name='show_monthly_balance_email']").prop('checked', true);

	       }
			   if(document.getElementById("EMAIL_Weekly_SHOW_BALANCE1").value=="Y")
			   {

			$("input[name='show_weekly_balance_email']").prop('checked', true);

	       }


			  /*  if(document.getElementById("PUSH_Monthly_SHOW_BALANCE1").value=="Y")
			   {

			$("input[name='show_monthly_balance_push']").prop('checked', true);

	       }
			   if(document.getElementById("PUSH_Weekly_SHOW_BALANCE1").value=="Y")
			   {

			$("input[name='show_weekly_balance_push']").prop('checked', true);

	       }   */




		 $('#allTextBox').find('input, textarea').attr('disabled',true);


				   document.getElementById('lan').style.display = "none";
				   document.getElementById('Accountnumber').style.display = "none";
				   //document.getElementById("newrow").disabled=true;

				   $('#Alert').attr('disabled',true);
				   $("#Customer_Category").attr('disabled',true);
				   document.getElementById("lang_code").disabled=true;
					//document.getElementById("deleterow").disabled=true;
					 document.getElementById("Mobile_no_1").disabled=true;
					  document.getElementById("email_id_1").disabled=true;
					  /* document.getElementById("charge_class").disabled=true;  */
					  
	
					   document.getElementById("Acc_cls").disabled=true;
					   document.getElementById("Customer_Number").disabled=true;
					   document.getElementById("Account_Number").disabled=true;
					   
					   $('#DORMANCY_checkBox').attr('disabled',true);
			   		    $("#BRD_checkBox").attr('disabled',true);
			   		    $('#LOAN_DTLS_checkBox').attr('disabled',true);
			   		    $('#TD_DTLS_checkBox').attr('disabled',true);
			   		    $('#CHQ_DTLS_checkBox').attr('disabled',true);
			   		    $('#SI_DTLS_checkBox').attr('disabled',true);
			   		    $('#DLY_TXN_DTLS_checkBox').attr('disabled',true);
			   		    $('#MTY_TXN_DTLS_checkBox').attr('disabled',true);
					  
					  $("#sms_enabled").attr('disabled',true);
						$("#sms_CR").attr('disabled',true);
						$("#SMS_CR_LIMIT").attr('disabled',true);
						$("#sms_DR").attr('disabled',true);
						$("#SMS_DR_LIMIT").attr('disabled',true);
						$("#SMS_OTHER").attr('disabled',true);
						$("#SMS_ACC_MASK").attr('disabled',true);
						$("#SMS_SHOW_BALANCE").attr('disabled',true);
						$("#show_weekly_balance_sms").attr('disabled',true);
						$("#show_monthly_balance_sms").attr('disabled',true);
						
						$("#email_enabled").attr('disabled',true);
						$("#EMAIL_CR").attr('disabled',true);
						$("#EMAIL_CR_LIMIT").attr('disabled',true);
						$("#EMAIL_DR").attr('disabled',true);
						$("#EMAIL_DR_LIMIT").attr('disabled',true);
						$("#EMAIL_OTHER").attr('disabled',true);
						$("#EMAIL_ACC_MASK").attr('disabled',true);
						$("#EMAIL_SHOW_BALANCE").attr('disabled',true);
						$("#show_weekly_balance_email").attr('disabled',true);
						$("#show_monthly_balance_email").attr('disabled',true);
					  
					  
				   document.getElementById('lov').style.display = "none";
					$("#RECORD_STAT").attr('disabled',true);
				   var size=document.getElementById("size").value;
				   var map=document.getElementById("map").value;

				   if(map=="")
					   {

					   }
				   else
					   {

					   }

		 }


		   	 $('#delete').click(function(){
		   		 var vermod = document.getElementById("vermod").value;
		   		 var maker_id = document.getElementById("makerid").value;
		  		  alert("Are You Sure to Delete this record");
		 	  	window.location="customerdelete_idadd?searched_id="+$("#searched_id").val()+"&vermod="+vermod+"&makerid="+maker_id;
		 	  	

		   	 });

    });

	function div_show() {

		$("#backhidden").fadeTo(200, 1);
		document.getElementById('abcdefgh').style.display = "block";
		$("html").addClass("htmlcss");
		return true;

		}
	function div_show1()
	{

		$("#backhidden2").fadeTo(200, 1);
		document.getElementById('abcde').style.display = "block";
		$("html").addClass("htmlcss");
		return true;
	}
	function myFunction() {
	    var x = document.getElementById("Customer_Number");
	    x.value ="";
	}
	function myFunction1() {
	    var x = document.getElementById("Account_Number");
	    x.value ="";
	}
	function myFunction2() {
	    var x = document.getElementById("lang_code");
	    x.value ="";
	}


	function div_close()
	{
		$("#backhidden").fadeOut(200);
		document.getElementById('abcdefgh').style.display = "none";
		$("html").removeClass("htmlcss");
		return true;
	}
	function div_close1()
	{
		$("#backhidden1").fadeOut(200);
		document.getElementById('abcd').style.display = "none";
		$("html").removeClass("htmlcss");
		return true;
	}
	function div_close2()
	{
		$("#backhidden2").fadeOut(200);
		document.getElementById('abcde').style.display = "none";
		$("html").removeClass("htmlcss");
		return true;
	}



	function passwordChange() {

		 var str1= '';
		 var str2= '';

		  $("table tbody").find('input[name="CREDIT"]').each(function(){

          	if($(this).is(":checked")){


          		str1 += "Y"+ " ";

          	}
          	else
          		{

          		str1 += "N"+ " ";
          		}
          	document.getElementById("chk11").value=str1;


   	 });
		  $("table tbody").find('input[name="DEBIT"]').each(function(){

	          	if($(this).is(":checked")){

	          		str2 += "Y"+ " ";

	          	}
	          	else
	          		{

	          		str2 += "N"+ " ";
	          		}

	        	document.getElementById("chk12").value=str2;

	   	 });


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
					<li class="sidebar-item active">
						<a href="#Customeradd" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Additional Profile</span>
              </a>
						<ul id="Customeradd" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item active"><a class="sidebar-link" href="customermaintenanceadd">Details</a></li>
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
							Additional Customer Profile
						</h1>
						<nav aria-label="breadcrumb">
							<ol class="breadcrumb">
								<li class="breadcrumb-item"><a href="#">Additional Profile</a></li>
								<li class="breadcrumb-item active" aria-current="page">Additional Customer Profile</li>
							</ol>
						</nav>
					</div>
					<div class="row">
						<div class="col-12 col-xl-12">
							<div class="card">
								<div class="card-header">
									<h5 class="card-title">Additional Customer Profile</h5>
									
								</div>
								
								<div class="card-body">
								
								<form  method="get"  name="validatiom" action="customerdelete_idadd" onsubmit="return passwordChange();">
								
								 <div class="row">
					
								<button type="button"  id="back"   name="back"  class="btn btn-primary"  style="margin-left:10px;">Cancel</button>
<button type="submit"  id="delete"    name="action" class="btn btn-primary" value="Delete"  style="margin-left:10px;">Delete</button>
<label style="color:green;padding-top:7px;" class="control-label" id="sl">&nbsp;${save}</label>
<label style="color:red;padding-top:7px;" class="control-label" id = "error">&nbsp;${error}</label>

 </div>
						
									 		<br>
									<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Customer Number</label><label style="color: red;padding-left:10px;">*</label>
											
											<input type="number" class="form-control"  name="customer_number"  id="Customer_Number"  value="${cust_num}"  required  onkeyup="myFunction()" onkeypress="return event.charCode >= 48 && event.charCode <= 57">
											
				                     	</div>				
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" >
                                 <img onclick="div_show()" src="images/Lov.gif" class="img-rounded" alt="Cinque Terre" width="22px" id="lov" style="display:inline-block;padding-top:30px;margin-left:-20px;" >
                                        </div>
										
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Name</label>
											
										<input type="text" class="form-control"  name="customer_full_name"  id="Customer_Name" value="${name}" readonly>
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
										 </div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											
											  <c:choose>
    <c:when test="${status=='C'}">

  <label class="form-label">Record Status </label>

   
  <select class="form-control" name="record_stat" id="RECORD_STAT">
  <option value="O" >Open</option>
<option value="C" selected>Close</option>

</select>
 


    </c:when>
      <c:when test="${status=='O'}">

  <label class="form-label">Record Status </label>

   
  <select class="form-control" name="record_stat" id="RECORD_STAT">
  <option value="O" selected >Open</option>
<option value="C" >Close</option>

</select>
  
<div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;">
</div>

    </c:when>
    <c:otherwise>

  <label class="form-label">Record Status </label>

    
  <select class="form-control" name="record_stat" id="RECORD_STAT">
  <option value="O" selected >Open</option>
<option value="C" >Close</option>

</select>



    </c:otherwise>
</c:choose>
                                            
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
                                         
                                         </div>
										
																				
										</div>
										
										<div class="row">
										
										 <div class="col-sm-3 col-xs-12">
										<div class="form-group">
										<label class="form-label">Account Number</label><label style="color: red;padding-left:10px;">*</label>
											<input type="number" class="form-control"  name="account_number"  id="Account_Number"  value="${account_num}" required  onkeyup="myFunction1()" onkeypress="return event.charCode >= 48 && event.charCode <= 57">
										</div>
										</div>
										
										  <div class="col-sm-1 col-xs-2 LoVicon" >
                                        <img name="action" src="images/Lov.gif" class="img-rounded" alt="Cinque Terre" name="Accountnumber" width="22px"  id="Accountnumber" style="padding-top:30px;margin-left:-20px;">

                                           </div>
										
										
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Currency</label>
											
											<input type="text" class="form-control"  name="account_currency"  id="Account_Currency" value="${currency}" readonly>
											  
											
										</div>
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
                                       
                                         </div>
										
										
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
										<label class="form-label">Customer Category </label>
										<select class="form-control" name=Customer_Category id="Customer_Category">
                                        </select>                                        
                                           
										</div>
										</div>
										
										</div>
										
										<div class="row">
										
										<%-- <div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Charge Class</label>
											
											<input type="text"   class="form-control"  name="charge_class"  id="charge_class" value="${chrgclss}" readonly>
											  
											
										</div>
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
                                        <img  src="images/Lov.gif" class="chgcls" alt="Cinque Terre" name="chgcls" width="22px"  id="chgcls" style="padding-top:30px;margin-left:-20px;">
                                       </div> --%>
                                         
                                         <div class="col-sm-3 col-xs-12">
										<div class="form-group">
										
											<label class="form-label">Preferred Language</label>
											
											<input type="text" class="form-control"  name="lang_code"  id="lang_code" value="${lang}" onkeyup="myFunction2()" required>
											  
											
										</div>
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
										<img onclick="div_show1()" src="images/Lov.gif" class="img-rounded" width="22px" alt="Cinque Terre" id="lan" style="padding-top:30px;margin-left:-20px;">
										</div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Email Id</label>
											
											<input type="text" class="form-control"  name="email_id"  id="email_id_1" value="${email1}" onkeyup="this.value = this.value.toLowerCase();" onblur="emailvalidation()" readonly>
											  
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
										</div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Mobile No</label>
											
											<input type="text" class="form-control"  onkeypress="return event.charCode >= 48 && event.charCode <= 57" name="mobile_no"  id="Mobile_no_1"  value="${mobile_num1}" readonly>
											  
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
										</div>
										
										
										</div>
										
										<div class="row">
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
										<label class="form-label">Account Class</label>
											<input type="text" class="form-control"  name="account_class"  id="Acc_cls"  value="${Acc_cls}">
										</div>
										</div>
										
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
										</div>
										
                                         <div class="col-sm-3 col-xs-12">
										<div class="form-group">
											
											<label class="form-label">Branch</label>
											<input type="text" class="form-control"  name="Branch_Code"  id="Branch_Code" value="${branch}" readonly>
											  
											
										</div>
										</div>
										
										
										</div>
										
										<div class="row">
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
										
											  <label  class="control-label checkbox-inline"> <input  type="checkbox" id="Alert" name="alert_enabled" style="margin-right:5px;" >Enable Alerts</label>
											  
											
										</div>
										</div>
										
										</div>
										
									 <div class="row form-group"  style="margin-left:0px;" >
									 			
									
								<label class="control-label checkbox-inline"><input type="checkbox" id="BRD_checkBox" name="birthday" style="margin-right:5px;" >Birthday</label>
								
								<label style="margin-left:15px;" class="control-label checkbox-inline"><input type="checkbox" id="DORMANCY_checkBox" name="dormancy" style="margin-right:5px;" >Dormancy</label>
								
								<label style="margin-left:15px;" class="control-label checkbox-inline"><input type="checkbox" id="LOAN_DTLS_checkBox" name="loans" style="margin-right:5px;" >Loan</label>
								
								<label style="margin-left:15px;" class="control-label checkbox-inline"><input type="checkbox" id="TD_DTLS_checkBox" name="deposit" style="margin-right:5px;" >Term Deposit</label>
								
								<label style="margin-left:15px;" class="control-label checkbox-inline"><input type="checkbox" id="CHQ_DTLS_checkBox" name="cheque"  style="margin-right:5px;">Cheque Returns</label>
								
								<label style="margin-left:15px;" class="control-label checkbox-inline"><input type="checkbox" id="SI_DTLS_checkBox" name="standing_inst" style="margin-right:5px;" >Standing Instruction</label>
                              
                                <label style="margin-left:15px;" class="control-label checkbox-inline"><input type="checkbox" id="DLY_TXN_DTLS_checkBox" name="daily_statement" style="margin-right:5px;" >Daily Statement</label>
                               
                                <label style="margin-left:15px;" class="control-label checkbox-inline"><input type="checkbox" id="MTY_TXN_DTLS_checkBox" name="monthly_statement" style="margin-right:5px;">Monthly Statement</label>
						
									
									</div>
									
								<div class="row form-group" >
  <div class= "col-sm-6">
 <div class="panel panel-default">
  <div class="panel-heading">SMS</div>
   <div class="panel-body">
     <div class="row form-group" >
         <label class="control-label col-sm-4" >SMS Enabled</label>
<input type="checkbox" class="col-sm-1 checkbox-inline" id="sms_enabled" name="sms_enabled" style ="margin-left:5px;margin-top:10px;">
        </div>
        <div class="row form-group" >
         <label class="control-label col-sm-4" >Credit</label>

    <input type="checkbox" class="col-sm-1 checkbox-inline" id="sms_CR" name="sms_cr" style ="margin-left:5px;margin-top:10px;">

  </div>
   <div class="row form-group">
   <label class=" control-label col-sm-4 col-xs-12" >Credit Limit</label>
<div class="col-sm-6 col-xs-12">
<input type="number" class="form-control" step="any"  id="SMS_CR_LIMIT" name="sms_cr_limit"   onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46' value=${SMS_CR_LIMIT}>
    </div>
   </div>
    <div class="row form-group"  >
         <label class="control-label col-sm-4" >Debit</label>

    <input type="checkbox" class="col-sm-1 checkbox-inline" id="sms_DR" name="sms_dr" style ="margin-left:5px;margin-top:10px;">
        </div>

        <div class="row form-group">
   <label class=" control-label col-sm-4 col-xs-12" >Debit Limit</label>
<div class="col-sm-6 col-xs-12">
<input type="number" class="form-control" step="any" id="SMS_DR_LIMIT" name="sms_dr_limit"  onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46' value=${SMS_DR_LIMIT}>
    </div>
   </div>
    <div class="row form-group" >
         <label class=" control-label col-sm-4" >Others</label>
<input type="checkbox" class="col-sm-1 checkbox-inline" id="SMS_OTHER" name="sms_other" style ="margin-left:5px;margin-top:10px;">
        </div>
         <div class="row form-group" >
         <label class="control-label col-sm-4" >Masking</label>
<input type="checkbox" class="col-sm-1 checkbox-inline" id="SMS_ACC_MASK" name="sms_acc_mask" style ="margin-left:5px;margin-top:10px;">
        </div>

          <div class="row form-group" >
         <label class="control-label col-sm-4 col-xs-12" >Show Balance</label>
<input type="checkbox" class="col-sm-1 checkbox-inline" id="SMS_SHOW_BALANCE" name="sms_show_balance" style ="margin-left:5px;margin-top:10px;">
        </div>
        <div class="row form-group" >
         <label class="control-label col-sm-4 col-xs-12" >Weekly Show Balance</label>
<input type="checkbox" class="col-sm-1 checkbox-inline" id="show_weekly_balance_sms" name="show_weekly_balance_sms" style ="margin-left:5px;margin-top:10px;">
        </div>
<div class="row form-group" >
         <label class="control-label col-sm-4 col-xs-12" >Monthly Show Balance</label>
<input type="checkbox" class="col-sm-1 checkbox-inline" id="show_monthly_balance_sms" name="show_monthly_balance_sms" style ="margin-left:5px;margin-top:10px;">
        </div>

        </div>
        </div>
        </div>
 <div class= "col-sm-6">
 <div class="panel panel-default">
  <div class="panel-heading">EMAIL</div>
   <div class="panel-body">
     <div class="row form-group" >
         <label class="control-label col-sm-4" >Email Enabled</label>
<input type="checkbox" class="col-sm-1 checkbox-inline" id="email_enabled" name="email_enabled" style ="margin-left:5px;margin-top:10px;">
        </div>
        <div class="row form-group" >
         <label class="control-label col-sm-4" >Credit</label>

    <input type="checkbox" class="col-sm-1 checkbox-inline" id="EMAIL_CR" name="email_cr" style ="margin-left:5px;margin-top:10px;">

  </div>
   <div class="row form-group">
   <label class=" control-label col-sm-4 col-xs-12" >Credit Limit</label>
<div class="col-sm-6 col-xs-12">
<input type="number" class="form-control" step="any"  id="EMAIL_CR_LIMIT" name="email_cr_limit"  onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46' value=${EMAIL_CR_LIMIT}>
    </div>
   </div>
    <div class="row form-group"  >
         <label class="control-label col-sm-4" >Debit</label>

    <input type="checkbox" class="col-sm-1 checkbox-inline" id="EMAIL_DR" name="email_dr" style ="margin-left:5px;margin-top:10px;">
        </div>

        <div class="row form-group">
   <label class=" control-label col-sm-4 col-xs-12" >Debit Limit</label>
<div class="col-sm-6 col-xs-12">
<input type="number" class="form-control" step="any"  id="EMAIL_DR_LIMIT" name="email_dr_limit"  onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode <= 46' value=${EMAIL_DR_LIMIT}>
    </div>
   </div>
    <div class="row form-group" >
         <label class=" control-label col-sm-4" >Others</label>
<input type="checkbox" class="col-sm-1 checkbox-inline" id="EMAIL_OTHER" name="email_other" style ="margin-left:5px;margin-top:10px;">
        </div>
         <div class="row form-group" >
         <label class="control-label col-sm-4" >Masking</label>
<input type="checkbox" class="col-sm-1 checkbox-inline" id="EMAIL_ACC_MASK" name="email_acc_mask" style ="margin-left:5px;margin-top:10px;">
        </div>
          <div class="row form-group" >
         <label class="control-label col-sm-4" >Show Balance</label>
<input type="checkbox" class="col-sm-1 checkbox-inline" id="EMAIL_SHOW_BALANCE" name="email_show_balance" style ="margin-left:5px;margin-top:10px;">
        </div>

        <div class="row form-group" >
         <label class="control-label col-sm-4 col-xs-12" >Weekly Show Balance</label>
<input type="checkbox" class="col-sm-1 checkbox-inline" id="show_weekly_balance_email" name="show_weekly_balance_email" style ="margin-left:5px;margin-top:10px;">
        </div>
         <div class="row form-group" >
         <label class="control-label col-sm-4 col-xs-12" >Monthly Show Balance</label>
<input type="checkbox" class="col-sm-1 checkbox-inline" id="show_monthly_balance_email" name="show_monthly_balance_email" style ="margin-left:5px;margin-top:10px;">
        </div>
        </div>
        </div>
        </div>

        </div>
								
												
										<div id = "backhidden">
  <div id="abcdefgh">
  <div style="background:white;">
  <div class="row" style="padding-left:10px;">
   <div class="col-xs-12">
 <div style="background-color:#3177b4;"> <button type="button"  id="close" onclick="div_close()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;"><i class="fa fa-times" ></i></button> </div>
  <div class="col-xs-6">
    <div class="form-group" style="text-align:left;margin-bottom: 2px;" >
<label class="col-xs-12">Customer NO</label>
</div>
<div class="form-group" style="margin-bottom: 2px;" >
<div class="col-xs-12">
<input type="number" id="Src_Cust_Num" name="Src_Cust_Num" class="form-control" onkeypress="return event.charCode >= 48 && event.charCode <= 57"/>
</div>
</div>
</div>
</div>
</div>
<div class="row" style="padding-left:10px;">
<div class="col-xs-12">
<div class="col-xs-6">
<div class="form-group" style="text-align:left;margin-bottom: 2px;">
<label class="col-xs-12">Customer Name</label>
</div>
<div class="form-group" style="margin-bottom: 2px;" >
<div class="col-xs-12">
<input type="text" id="Src_Cust_Name" name="Src_Cust_Name"  class="form-control" />
	</div>
	</div>
	</div>
	<div class="col-xs-6">
   <div class="form-group"  style="margin-bottom: 2px;">
     <div class="col-xs-12" style="padding-top:25px;text-align:center;">
	<input type="button" value="Search" id="Search_button"  name="Search_button" class="btn btn-primary" class="form-control">
	 </div>
	</div>
	</div>
	</div>
	</div>
	</div>

<div class="wrap">

    <table class="head"  width="100%" class=" table table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">
				<thead>
					  <tr style="background-color: #3177b4; color: #ffffff; text-align: center;">
						  <th width="25%" style="padding:5px;"><font color='white'>Customer NO</font></th>
						  <th  width="75%" style="padding:5px;"><font color='white'>Customer Name</font></th>
						    </tr>
						    </thead>
						    </table>




			 <div id="ajax1" style="background-color:white;">
			<div class="inner_table"  id="mapping6">
	       <table>
	       </table>
			</div>
			</div>
				 <div id="ajaxerror1" style="background-color:white;">
			<div class="inner_table">
	       <table>
	       <tr>
	       <td>
	       <input type="text"  id="mapped9" name="mapped9" style="text-align:center;width:100%;color:red;" readonly>
	       </td>
	       </tr>
	       </table>
			</div>
			</div>

    </div>
  </div>
  </div>
       
    <div id = "backhidden1">
  <div id="abcd">
 <div style="background-color:#3177b4;"> <button type="button"  id="close" onclick="div_close1()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button> </div>
<div style="background-color:white;">
<div class="wrap">
  <div id="mappingval">
    <table class="messages" class="head" width="100%"  class=" table table-bordered table-responsive" cellspacing="0" border=2>

						<thead>
					  <tr style="background-color: #3177b4; color: #ffffff;text-align: center;">
						  <th style="padding:5px;"><font color='white'>Account NO</font></th>
						  <th style="padding:5px;"><font color='white'>Account Currency</font></th>
						  <th style="padding:5px;"><font color='white'>Branch Code</font></th>
						    </tr>
	</thead>

			</table>
			<div class="inner_table">
			  <table id="nethu1">

			  </table>
			</div>
    </div>
    	<div id="mappingval1">

    	<table class="messages" class="head" width="100%"  class=" table table-bordered table-responsive" cellspacing="0" border=2>

						<thead>
					  <tr style="background-color: #3177b4; color: #ffffff;font-size: 12px;text-align: center;">
						  <th style="padding:5px;"><font color='white'>Account NO</font></th>
						  <th style="padding:5px;"><font color='white'>Account Currency</font></th>
						  <th style="padding:5px;"><font color='white'>Branch Code</font></th>
						    </tr>
	</thead>

			</table>
			<div class="inner_table">
			<table>
	       <tr>
	       <td>
	        <input type="text"  id="mapped" name="mapped" style="text-align:center;width:100%;color:red;" readonly>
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
   <div class="row " style="padding-left:50px;padding-right:50px;">
    <div class="col-sm-12" >
    <div class="form-group" style = "text-align:center;" >

       <label class="" for="pwd" style="color:white;">Version Mod</label>
       <br>
        </div>
        <div class="form-group" >
      <div class="">
          <select class="form-control" id="multi_del" name="multi_del">
      </select>
      </div>
   </div>
     <div class="form-group">
    <div class="" style = "text-align:center;" >
    <br>
    <button type = "button"  name="action" value="Ok"  id="Ok" class = "btn btn-primary" style="padding-left:29px;padding-right:29px;">Ok</button>
      </div>
      </div>
      </div>
   </div>
  </div>
  </div>
  
  
  
 <div id = "backhidden2">
  <div id="abcde">

 <div style="background-color:#3177b4;"> <button type="button"  id="close" onclick="div_close2()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button> </div>
 <div style="background-color:white;">
<div class="wrap">
    <table class="head"  id="language" class=" table table-bordered table-responsive" cellspacing="0" border=2>


					  <tr style="background-color: #3177b4; color: #ffffff;font-size: 12px;text-align: center;">
						  <th style="padding:5px;"><font color='white'>Lang Code</font></th>
						  <th style="padding:5px;"><font color='white'>Lang Description</font></th>

						    </tr>
	</table>
	<div class="inner_table">
	<table>
					<c:forEach var="screen" items="${Language}">

						    <tr>
						   <td>
        <input type='text' class='language' value="${screen.lang_Code}" id="code"  style="padding-left:5px;width:100%" readonly/>

          </td>

						  			   <td>
          <input type='text' class='language1' value="${screen.lang_Name}" id="name" style="padding-left:5px;width:100%" readonly/>

          </td>

				</tr>

					</c:forEach>
			</table>
    </div>
    </div>
    </div>
  </div>
  </div>
  
  <div class="table-responsive " id="gridd">
			<table class="table table-bordered col-md-12" cellspacing="0" border=2>
				<thead>
					<tr	style="overflow-x:hidden;background-color:#3177b4;color:white;">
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
				<td>${auth_stat}</td>
				<td>${version_mod}</td>
				<td>${maker}</td>
				<td>${maker_date_stamp}</td>
				<td>${checker}</td>
				<td>${authorizer_date_stamp}</td>
			</tr>
			<tr></tr>

				</tbody>
			</table>
			<tr>
                   <td colspan="4" style="align:right;">
            
             <button type="button"  id="initail"  name="action" class="btn btn-primary"    value="First" style="margin-left:5px;"><<</button>
   <button type="button"  id="previous"  name="previous" class="btn btn-primary"    value="previous" ><</button>
   <button type="button"  id="next"  name="next" class="btn btn-primary" value="next"   style="margin-left:5px;">></button>
   <button type="button"  id="latest"  name="action" class="btn btn-primary"    value="Last" >>></button>

                   </td>

</tr>
			</div>
    
    
 <input type="hidden" id="autoclick" name="autoclick"  value="${LOV}">
    <input type="hidden" id="Customer5" name="Customer5"  value="${Customer5}">

 <input type="hidden" class="form-control"  name="fetch"  id="fetch"  value="${fetch}">
  <input type="hidden" class="form-control"  name="map"  id="map"  value="${map}">
    <input type="hidden" class="form-control"  name="size"  id="size"  value="${size}">

        <input type="hidden" id="mod" name="mod"  value="${mode}">
      <input type="hidden" id="version" name="version" value="${version}">
       <input type="hidden" id="once_auth" name="once_auth"  value="${once_auth}">
        <input type="hidden" id="auth_stat" name="auth_stat" value="${auth_stat}" >
<input type="hidden" class="form-control"  name="authorize1"  id="authorize1" value="${authorize1}">




     <input type="hidden" id="id" name="id" value="${id}">
     <input type="hidden" id="vermod" name="vermod" value="${vermod}">
     <input type="hidden" class="form-control" id="previous_c" value="${previous}" name="previous_c">
	  <input type="hidden" class="form-control" id="next_c" value="${next}" name="next_c">
     <input type="hidden" class="form-control" id="latest_c" value="${latest_id}" name="previous_c">
	  <input type="hidden" class="form-control" id="initial_c" value="${initial_id}" name="next_c">

	  <input type="hidden" class="form-control" id="previous_cvermod" value="${previousvermod}" name="previous_cvermod">
	  <input type="hidden" class="form-control" id="next_cvermod" value="${nextvermod}" name="next_cvermod">
     	   <input type="hidden" class="form-control" id="latest_cvermod" value="${latest_idvermod}" name="latest_cvermod">
	  <input type="hidden" class="form-control" id="initial_cvermod" value="${initial_idvermod}" name="initial_cvermod">
	   <input type="hidden" class="form-control" id="copy_val" value="${copy}" name="copy_val">
	   <input type="hidden" class="form-control" id="del" value="${del}" name="del">
	    <input type="hidden" class="form-control" id="auth_val" value="${auth1}" name="auth_val">
	    <input type="hidden" class="form-control" id="view" value="${view}" name="view">
	     <input type="hidden" class="form-control" id="create" value="${create}" name="create">
	  <input type="hidden" class="form-control" id="update" value="${update}" name="update">

	   	  <input type="hidden" class="form-control" id="searched_id" value="${searched_id}" name="searched_id">
	 <input type="hidden" class="form-control" id="makerid" value="${maker}" name="makerid">




       <input type="hidden" name="summary" id="summary" value="${summary}">
         <input type="hidden" id="okdelete11" name="okdelete11"  value="${okdelete}">
            <input type="hidden" id="All" name="All"  value="${All}">
             <input type="hidden" class="form-control"  name="delete"  id="delete" value="${delete}">

               <input type="hidden" id="chk11" name="chk11" />
               <input type="hidden" id="chk12" name="chk12" />


               <input type="hidden" id="FromSearch" name="FromSearch" />

                    <input type="hidden" id="search" name="search" />
                      <input type="hidden" id="query" name="query" value="${query}" />

               <input type="hidden" id="alert" name="alert"  value="${alert}">
                <input type="hidden" id="bdy" name="bdy"  value="${bdy}">
               <input type="hidden" id="drmcy" name="drmcy"  value="${drmcy}">
               <input type="hidden" id="loan" name="loan"  value="${loan}">
               <input type="hidden" id="td" name="td"  value="${td}">
               <input type="hidden" id="checqe" name="checqe"  value="${checqe}">
               <input type="hidden" id="dly" name="dly"  value="${dly}">
                <input type="hidden" id="mty" name="mty"  value="${mty}">
                 <input type="hidden" id="si" name="si"  value="${si}">
                   <input type="hidden" id="s_enabled" name="s_enabled"  value="${sms_enabled}">
                  <input type="hidden" id="S_CR" name="S_CR"  value="${sms_CR}">
               <input type="hidden" id="S_DR" name="S_DR"  value="${sms_DR}">
                <input type="hidden" id="S_OTHER" name="S_OTHER"  value="${SMS_OTHER}">
                 <input type="hidden" id="S_ACC_MASK" name="S_ACC_MASK"  value="${SMS_ACC_MASK}">
                       <input type="hidden" id="e_enabled" name="e_enabled"  value="${email_enabled}">
                  <input type="hidden" id="E_CR" name="E_CR"  value="${EMAIL_CR}">
                   <input type="hidden" id="E_DR" name="E_DR"  value="${EMAIL_DR}">
                    <input type="hidden" id="E_OTHER" name="E_OTHER"  value="${EMAIL_OTHER}">
                     <input type="hidden" id="E_ACC_MASK" name="E_ACC_MASK"  value="${EMAIL_ACC_MASK}">
                      <%-- <input type="hidden" id="p_enabled" name="p_enabled"  value="${push_enabled}">
                      <input type="hidden" id="P_CR" name="P_CR"  value="${PUSH_CR}">
                       <input type="hidden" id="P_DR" name="P_DR"  value="${PUSH_DR}">
                        <input type="hidden" id="P_OTHER" name="P_OTHER"  value="${PUSH_OTHER}">
                         <input type="hidden" id="P_ACC_MASK" name="P_ACC_MASK"  value="${PUSH_ACC_MASK}">
                          <input type="hidden" id="EX_CR" name="EX_CR"  value="${EXTERNAL_CR}">
                           <input type="hidden" id="EX_DR" name="EX_DR"  value="${EXTERNAL_DR}">
                            <input type="hidden" id="EX_OTHER" name="EX_OTHER"  value="${EXTERNAL_OTHER}">
                             <input type="hidden" id="EX_ACC_MASK" name="EX_ACC_MASK"  value="${EXTERNAL_ACC_MASK}"> --%>
                               <input type="hidden" id="S_SHOW_BALANCE" name="S_SHOW_BALANCE"  value="${SMS_SHOW_BALANCE}">
                                 <input type="hidden" id="E_SHOW_BALANCE" name="E_SHOW_BALANCE"  value="${EMAIL_SHOW_BALANCE}">
                                   <%-- <input type="hidden" id="P_SHOW_BALANCE" name="P_SHOW_BALANCE"  value="${PUSH_SHOW_BALANCE}">
                                     <input type="hidden" id="EX_SHOW_BALANCE" name="EX_SHOW_BALANCE"  value="${EXTERNAL_SHOW_BALANCE}"> --%>
                 <input type="hidden" id="SMS_Monthly_SHOW_BALANCE1" name="SMS_Monthly_SHOW_BALANCE1"  value="${SMS_Monthly_SHOW_BALANCE}">
                                     <input type="hidden" id="SMS_Weekly_SHOW_BALANCE1" name="SMS_Weekly_SHOW_BALANCE1"  value="${SMS_Weekly_SHOW_BALANCE}">
                                     <input type="hidden" id="EMAIL_Monthly_SHOW_BALANCE1" name="EMAIL_Monthly_SHOW_BALANCE1"  value="${EMAIL_Monthly_SHOW_BALANCE}">
                                     <input type="hidden" id="EMAIL_Weekly_SHOW_BALANCE1" name="EMAIL_Weekly_SHOW_BALANCE1"  value="${EMAIL_Weekly_SHOW_BALANCE}">
                                    <%--  <input type="hidden" id="PUSH_Monthly_SHOW_BALANCE1" name="PUSH_Monthly_SHOW_BALANCE1"  value="${PUSH_Monthly_SHOW_BALANCE}">
                                     <input type="hidden" id="PUSH_Weekly_SHOW_BALANCE1" name="PUSH_Weekly_SHOW_BALANCE1"  value="${PUSH_Weekly_SHOW_BALANCE}"> --%>
                 <input type="hidden" id="accounttype" name="accounttype" value="${accounttype}"  >
                 <input type="hidden" id="custcategory1" name="custcategory1" value="${cust_cat}"  >
                <input type="hidden" id="Customer_Number" name="Customer_Number"  value="${cust_num}">
                 <input type="hidden" id="Account_Number" name="Account_Number"  value="${account_num}">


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