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


</style>
	<script type="text/javascript">


	$(document).ready(function(){

		 $('#back').click(function(){
		  		window.location="customermaintenanceexternal";
		  	 });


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


				   var p=document.getElementById("copy_val").value;
			  	   var p1=document.getElementById("auth_val").value;
			  	   var p2=document.getElementById("del").value;
			  	   var p3=document.getElementById("update").value;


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
			var accno = document.getElementById("Account_Number").value;
			 $('#previous').click(function(){
			  		window.location="customer_screen_Edit_deleteexternal?id="+p5;

			  	 });
			  	 $('#next').click(function(){
			   		window.location="customer_screen_Edit_deleteexternal?id="+p6;

			   	 });
			  	 $('#latest').click(function(){
			   		window.location="customer_screen_Edit_deleteexternal?id="+p7;

			   	 });
			   	 $('#initail').click(function(){
			    		window.location="customer_screen_Edit_deleteexternal?id="+p8;

			    	 });



			   	 if(document.getElementById("alert").value=="Y")
				   {

				$("input[name='alert_enabled']").prop('checked', true);

		       }
			   	 if(document.getElementById("TBranch").value=="Y")
				   {

				$("input[name='trn_brn']").prop('checked', true);

			}

			   if(document.getElementById("TDate").value=="Y")
				   {

				$("input[name='trn_date']").prop('checked', true);

			   }

			   if(document.getElementById("TCurrency").value=="Y")
				   {

				$("input[name='trn_ccy']").prop('checked', true);

			   }

			   if(document.getElementById("TTime").value=="Y")
				   {

				$("input[name='flex_time']").prop('checked', true);

			   }

			   if(document.getElementById("CusID").value=="Y")
				   {

				$("input[name='customer_number']").prop('checked', true);

			   }

			   if(document.getElementById("ValDate").value=="Y")
				   {

				$("input[name='value_date']").prop('checked', true);

			   }

			  /*  if(document.getElementById("FName").value=="Y")
				   {

				$("input[name='first_name']").prop('checked', true);

			   } */

			   if(document.getElementById("AccBranch").value=="Y")
				   {

				$("input[name='branch_code']").prop('checked', true);

			   }

			   if(document.getElementById("Amt").value=="Y")
				   {

				$("input[name='trn_amt']").prop('checked', true);

			   }

			   if(document.getElementById("Bal").value=="Y")
				   {

				$("input[name='avail_bal']").prop('checked', true);

			   }

			  /*  if(document.getElementById("MName").value=="Y")
				   {

				$("input[name='middle_name']").prop('checked', true);

			   } */

			   if(document.getElementById("AccCurrrency").value=="Y")
				   {

				$("input[name='account_currency']").prop('checked', true);

			   }

			   if(document.getElementById("InstNo").value=="Y")
				   {

				$("input[name='instrument']").prop('checked', true);

			   }

			   if(document.getElementById("AccName").value=="Y")
				   {

				$("input[name='customer_full_name']").prop('checked', true);

			   }

			  /*  if(document.getElementById("LName").value=="Y")
				   {

				$("input[name='last_name']").prop('checked', true);

			   } */

			   if(document.getElementById("MAccNum").value=="Y")
				   {

				$("input[name='masked_acc_no']").prop('checked', true);

			   }


			   document.getElementById("Account_Number").disabled=true;
				  document.getElementById("URL").disabled=true;

				  $('#Alert').attr('disabled',true);
			   $('#Transaction_Branch').attr('disabled',true);
			   $('#Transaction_Currency').attr('disabled',true);
			   $('#Amount').attr('disabled',true);
			   $('#Instrument_Number').attr('disabled',true);
			   $('#Transaction_Date').attr('disabled',true);
			   $('#Value_Date').attr('disabled',true);
			   $('#Balance').attr('disabled',true);
			   $('#Transaction_Time').attr('disabled',true);
			   $('#Customer_ID').attr('disabled',true);
			   //$('#First_Name').attr('disabled',true);
			   //$('#Middle_Name').attr('disabled',true);
			   //$('#Last_Name').attr('disabled',true);
			   $('#customer_full_name').attr('disabled',true);
			   $('#Account_Branch').attr('disabled',true);
			   $('#Account_Currency').attr('disabled',true);
			   $('#Masked_Account_Number').attr('disabled',true);

		 }


		   	 $('#delete').click(function(){
		   		 var makerid = document.getElementById("makerid").value;
		   		var accno = document.getElementById("Account_Number").value;
		  		  alert("Are You Sure to Delete this record");
		  		window.location="customerdelete_idexternal?searched_id="+$("#searched_id").val()+"&makerid="+makerid+"&accno="+accno;
		 	  	$("#loaderHidden").fadeTo(200, 1);
	    		document.getElementById('loader').style.display = "block";
		   	 });

   });





</script>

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
		<form  method="get"  name="validatiom" action="customerdelete_idexternal" class="form-horizontal" onsubmit="return passwordChange();">
	  <nav class="navbar-static-top screenhead"  >
     <br>
 <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;External Customer Profile</h3>

  <div class="row">
   <div class="btn-group col-sm-12">
  <button type="button"  id="back"   name="back"  class="btn btn-primary"  style="border-radius:5px;">Cancel</button>
<button type="submit"  id="delete"    name="action" class="btn btn-primary" value="Delete"  style="margin-left:5px;border-radius:3px;">Delete</button>
<label style="color:green;padding-top:7px;" class="control-label" id="sl">&nbsp;${save}</label>
<label style="color:red;padding-top:7px;" class="control-label" id = "error">&nbsp;${error}</label>
    </div>

    </div>
</nav>
 <br><br><br>
<br><br><br>
<div class="TopSpace">
<div id ="loaderHidden">
<div id ="loader" class="spinner">
  <div class="bounce1"></div>
  <div class="bounce2"></div>
  <div class="bounce3"></div>
</div>
</div>



  <div id="allTextBox" >

    <div class="row form-group">
  <label class=" control-label col-sm-2 col-xs-12">Account Number<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-3 col-xs-10" >
<input type="number" class="form-control"  name="Account_Number"  id="Account_Number"  value="${AccNo}"  onblur="AccnoAllFiledsPopluate()"  required="required" onkeypress="return event.charCode >= 48 && event.charCode <= 57"/>
</div>
<%-- <div class="col-sm-1 col-xs-2 LoVicon" >
<img name="action" src="images/Lov.gif" class="img-rounded" alt="Cinque Terre" name="Accountnumber" width="22px"  id="lov" style="padding-top:2px;margin-left:-25px;">

    </div>
    <div class="col-sm-3 col-xs-10" >
    </div>
    <label class=" control-label col-sm-2 col-xs-12">Customer Name<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-2 col-xs-10" >
<input type="text" class="form-control"  name="account_name"  id="Account_Name"  value="${account_name}"  required="required"/>
</div> --%>
    </div>

<div class="row form-group">
     <label class=" control-label col-sm-2 col-xs-12">End_Point_URL</label>
      <div class="col-sm-3 col-xs-10" >
       <input type="text" class="form-control" id="URL" name="End_Point_URL" value="${EndPURL}">
     </div>
 </div>

 <div class="row form-group" style="margin-left:0px;" >
   <label  class="control-label checkbox-inline"> <input  type="checkbox" id="Alert" name="alert_enabled" >Enable Alerts</label>
    </div>

                   <div class="row form-group">
                        <div class="col-sm-3">
								<label  class="control-label checkbox-inline"><input type="checkbox" id="Transaction_Branch" name="trn_brn" value="${TBranch}">Transaction Branch</label>
								 </div>
								  <div class="col-sm-3" >
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="Account_Currency" name="account_currency" value="${AccCurrrency}">Account Currency</label>
                                </div>

                                <div class="col-sm-3 " >
								<label  class="control-label checkbox-inline"><input type="checkbox" id="Amount" name="trn_amt"  value="${Amt}">Amount</label>
								</div>
								<div class="col-sm-3 " >
								<label  class="control-label checkbox-inline"><input type="checkbox" id="Instrument_Number" name="instrument"  value="${InstNo}">Instrument Number</label>
								</div>
								<div class="col-sm-3" >
								<label  class="control-label checkbox-inline"><input type="checkbox" id="Transaction_Date" name="trn_date" value="${TDate}">Transaction Date</label>
								 </div>
								  <div class="col-sm-3" >
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="customer_full_name" name="customer_full_name" value="${AccName}">Account Name</label>
                                </div>
								  <div class="col-sm-3" >
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="Balance" name="avail_bal" value="${Bal}">Balance</label>
                                </div>
                                <div class="col-sm-3" >
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="Customer_ID" name="customer_number" value="${CusID}">Customer ID</label>
                                </div>

								<div class="col-sm-3 " >
								<label  class="control-label checkbox-inline"><input type="checkbox" id="Transaction_Currency" name="trn_ccy" value="${TCurrency}">Transaction Currency</label>
								 </div>
								<div class="col-sm-3" >
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="Account_Branch" name="branch_code" value="${AccBranch}">Account Branch</label>
                                </div>

                                <div class="col-sm-3" >
								<label  class="control-label checkbox-inline"><input type="checkbox" id="Value_Date" name="value_date" value="${ValDate}">Value Date</label>
                                </div>

                                <div class="col-sm-3" >
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="Masked_Account_Number" name="masked_acc_no" value="${MAccNum}">Masked Account Number</label>
                                </div>


                               <div class="col-sm-3" >
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="Transaction_Time" name="flex_time" value="${TTime}">Transaction Time</label>
                                </div>

                             <%--    <div class="col-sm-3" >
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="First_Name" name="first_name" value="${FName}">First Name</label>
                                </div>
                                <div class="col-sm-3" >
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="Middle_Name" name="middle_name" value="${MName}">Middle Name</label>
                                </div>
                                <div class="col-sm-3" >
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="Last_Name" name="last_name" value="${LName}">Last Name</label>
                                </div> --%>



 </div>








 	  <br>

    <div class="table-responsive " id="gridd">
			<table class="table table-bordered col-md-12" cellspacing="0" border=2>
				<thead>
					<tr	style="overflow-x:hidden;background-color:#2B5979;color:white;">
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
             <br>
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

	 <%--  <input type="hidden" class="form-control" id="previous_cvermod" value="${previousvermod}" name="previous_cvermod">
	  <input type="hidden" class="form-control" id="next_cvermod" value="${nextvermod}" name="next_cvermod">
     	   <input type="hidden" class="form-control" id="latest_cvermod" value="${latest_idvermod}" name="latest_cvermod">
	  <input type="hidden" class="form-control" id="initial_cvermod" value="${initial_idvermod}" name="initial_cvermod"> --%>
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




    <input type="hidden" id="a" name="a"  value="${AT}">
   <input type="hidden" id="c" name="c"  value="${CP1}">
   <input type="hidden" id="cr" name="cr"  value="${CR}">
   <input type="hidden" id="up" name="up"  value="${UP}">
   <input type="hidden" id="de" name="de"  value="${DE}">
   <input type="hidden" id="vi" name="vi"  value="${VI}">

<%-- <input type="hidden" class="form-control"  name="fetch"  id="fetch"  value="${fetch}"> --%>

 <input type="hidden" id="alert" name="alert"  value="${alert}">
    <input type="hidden" id="TBranch" name="TBranch"  value="${TBranch}">
         <input type="hidden" id="TDate" name="TDate"  value="${TDate}">
            <input type="hidden" id="TCurrency" name="TCurrency"  value="${TCurrency}">
               <input type="hidden" id="TTime" name="TTime"  value="${TTime}">
                  <input type="hidden" id="CusID" name="CusID"  value="${CusID}">
                     <input type="hidden" id="ValDate" name="ValDate"  value="${ValDate}">
                       <%--  <input type="hidden" id="FName" name="FName"  value="${FName}"> --%>
                           <input type="hidden" id="AccBranch" name="AccBranch"  value="${AccBranch}">
                              <input type="hidden" id="Amt" name="Amt"  value="${Amt}">
                                 <input type="hidden" id="Bal" name="Bal"  value="${Bal}">
         <%--  <input type="hidden" id="MName" name="MName"  value="${MName}"> --%>
             <input type="hidden" id="AccCurrrency" name="AccCurrrency"  value="${AccCurrrency}">
                <input type="hidden" id="InstNo" name="InstNo"  value="${InstNo}">
                   <input type="hidden" id="AccName" name="AccName"  value="${AccName}">
                      <%-- <input type="hidden" id="LName" name="LName"  value="${LName}"> --%>
                         <input type="hidden" id="MAccNum" name="MAccNum"  value="${MAccNum}">
                            <input type="hidden" id="EndPURL" name="EndPURL"  value="${EndPURL}">
                             <input type="hidden" id="AccNo" name="AccNo"  value="${AccNo}">



   </div>
 </form>



  </div>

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

	$("a.CustomerExternal").addClass('active');
 	$("a.ExternalDetails").addClass('active');
 	$("a.CustomerDetails").removeClass('active');
 	$("#link2").removeClass('in');
	});
	</script>


</body>
</html>
