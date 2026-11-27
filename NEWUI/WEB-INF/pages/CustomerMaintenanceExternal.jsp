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


	<script type="text/javascript">

	$(document).ready(function() {
		  $(window).keydown(function(event){
		    if(event.keyCode == 13) {
		      event.preventDefault();
		      return false;
		    }
		  });
});
	$(document).ready(function(){

		 $('#back').click(function(){
		  		window.location="customermaintenanceexternal";
		  	 });
		   document.getElementById('S').style.display ="none";
		   document.getElementById('qy').style.display ="none";
		   document.getElementById('back').style.display ="none";
		   document.getElementById('lov').style.display = "none";
		   $('input[type=checkbox]').attr('disabled','true');
		   document.getElementById("Account_Number").disabled=true;
		   document.getElementById("Account_Name").disabled=true;
			  document.getElementById("URL").disabled=true;


				$("#Alert").click(function () {

		    		if (document.getElementById("Alert").checked) {
		   		     $('#Transaction_Branch').attr('disabled',false);
		   		  	 $('#Account_Currency').attr('disabled',false);
		   		     $('#Amount').attr('disabled',false);
		   			 $('#Instrument_Number').attr('disabled',false);
		   			 $('#Transaction_Date').attr('disabled',false);
		   			 $('#customer_full_name').attr('disabled',false);
		   			 $('#Balance').attr('disabled',false);
		   			 $('#Customer_ID').attr('disabled',false);
		   			 $('#Transaction_Currency').attr('disabled',false);
		   			 $('#Account_Branch').attr('disabled',false);
		   			 $('#Value_Date').attr('disabled',false);
		   			 $('#Masked_Account_Number').attr('disabled',false);
		   			 $('#Transaction_Time').attr('disabled',false);
		    		}
		    		else
		    			{
		    			 $("#Transaction_Branch").prop('checked',false);
		    			 $('#Transaction_Branch').attr('disabled',true);
		    			 $("#Account_Currency").prop('checked',false);
			   		  	 $('#Account_Currency').attr('disabled',true);
			   		  	 $("#Amount").prop('checked',false);
			   		     $('#Amount').attr('disabled',true);
			   		  	 $("#Instrument_Number").prop('checked',false);
			   			 $('#Instrument_Number').attr('disabled',true);
			   			 $("#Transaction_Date").prop('checked',false);
			   			 $('#Transaction_Date').attr('disabled',true);
			   			 $("#customer_full_name").prop('checked',false);
			   			 $('#customer_full_name').attr('disabled',true);
			   			 $("#Balance").prop('checked',false);
			   			 $('#Balance').attr('disabled',true);
			   			 $("#Customer_ID").prop('checked',false);
			   			 $('#Customer_ID').attr('disabled',true);
			   			 $("#Transaction_Currency").prop('checked',false);
			   			 $('#Transaction_Currency').attr('disabled',true);
			   			 $("#Account_Branch").prop('checked',false);
			   			 $('#Account_Branch').attr('disabled',true);
			   			 $("#Value_Date").prop('checked',false);
			   			 $('#Value_Date').attr('disabled',true);
			   			 $("#Masked_Account_Number").prop('checked',false);
			   			 $('#Masked_Account_Number').attr('disabled',true);
			   			 $("#Transaction_Time").prop('checked',false);
			   			 $('#Transaction_Time').attr('disabled',true);
		    			}
		    	  });



			  $("#lov").click(function(){
	    		$("#backhidden").fadeTo(200, 1);
	    		document.getElementById('abc2').style.display = "block";
		    	$("html").addClass("htmlcss");
		    	});

		   $('#q').click(function(){
			   document.getElementById("sl").innerHTML = "";
				 document.getElementById("error").innerHTML = "";

			   document.getElementById('back').style.display ="block";
			    document.getElementById('lov').style.display = "block";
		        document.getElementById('qy').style.display ="block";
		        document.getElementById('S').style.display ="none";
		  	    document.getElementById('n').style.display ="none";
			    document.getElementById('q').style.display ="none";

			    $('#Alert').attr('disabled',true);
   				 $('#Transaction_Branch').attr('disabled',true);
	   		  	 $('#Account_Currency').attr('disabled',true);
	   		     $('#Amount').attr('disabled',true);
	   			 $('#Instrument_Number').attr('disabled',true);
	   			 $('#Transaction_Date').attr('disabled',true);
	   			 $('#customer_full_name').attr('disabled',true);
	   			 $('#Balance').attr('disabled',true);
	   			 $('#Customer_ID').attr('disabled',true);
	   			 $('#Transaction_Currency').attr('disabled',true);
	   			 $('#Account_Branch').attr('disabled',true);
	   			 $('#Value_Date').attr('disabled',true);
	   			 $('#Masked_Account_Number').attr('disabled',true);
	   			 $('#Transaction_Time').attr('disabled',true);


			    $("#custName").hide();

			    document.getElementById("Account_Number").disabled=false;
					  document.getElementById("URL").disabled=false;

					  var tb = document.getElementById("wraptable");
					  tb.getElementsByTagName("th")[1].style.display = "none";

		   $('#Search_button').click(function(){
	    		var num=document.getElementById('Src_Acc_No').value;
	    		   $.get('Searchcustexternal', {
	    			   searcht:num,
	    			   from:"query"
	    	       }, function(response) {
	    	    	   var select = $('#mapping6');
	    	    	   select.find('td').remove();
	    	    	   if(response=="")
	    	    	   {
	    	    		   document.getElementById('mapped9').value ="No data available";
	    		    	   document.getElementById('ajax1').style.display ="none";
	    		    	   document.getElementById('ajaxerror1').style.display ="block";
	    	    	   }
	    		       response.forEach(function(data) {
	    		    	   document.getElementById('ajax1').style.display ="block";
	    				 var new_row = "<table><tr><td style='width:25%;'><input class='Acc_Number1'  name='' type='text' style='padding-left:5px;width:100%;' value='"+data.ACCOUNT_NUMBER+"' id='Acc_Number1' readonly></td></tr></table>";
	    					$("#mapping6").append(new_row);

	    		    	   });
	    		       });
			 });
		   });

		   $("#n").click(function(){

			   document.getElementById("sl").innerHTML = "";
				 document.getElementById("error").innerHTML = "";

			   $('input[type=checkbox]').attr('disabled',false);
			   document.getElementById('lov').style.display = "block";
			   document.getElementById('back').style.display ="block";
				document.getElementById('n').style.display ="none";
				document.getElementById('q').style.display ="none";
				  document.getElementById('S').style.display ="block";

				  document.getElementById("Account_Number").disabled=false;
				   document.getElementById("Account_Name").disabled=false;
					  document.getElementById("URL").disabled=false;



					  $('#Alert').attr('disabled',false);
		   				 $('#Transaction_Branch').attr('disabled',true);
			   		  	 $('#Account_Currency').attr('disabled',true);
			   		     $('#Amount').attr('disabled',true);
			   			 $('#Instrument_Number').attr('disabled',true);
			   			 $('#Transaction_Date').attr('disabled',true);
			   			 $('#customer_full_name').attr('disabled',true);
			   			 $('#Balance').attr('disabled',true);
			   			 $('#Customer_ID').attr('disabled',true);
			   			 $('#Transaction_Currency').attr('disabled',true);
			   			 $('#Account_Branch').attr('disabled',true);
			   			 $('#Value_Date').attr('disabled',true);
			   			 $('#Masked_Account_Number').attr('disabled',true);
			   			 $('#Transaction_Time').attr('disabled',true);

			   $('#Search_button').click(function(){
		    		var num=document.getElementById('Src_Acc_No').value;
		    		   $.get('Searchcustexternal', {
		    			   searcht:num,
		    			   from:"new"
		    	       }, function(response) {
		    	    	   var select = $('#mapping6');
		    	    	   select.find('td').remove();
		    	    	   if(response=="")
		    	    	   {
		    	    		   document.getElementById('mapped9').value ="No data available";
		    		    	   document.getElementById('ajax1').style.display ="none";
		    		    	   document.getElementById('ajaxerror1').style.display ="block";
		    	    	   }
		    		       response.forEach(function(data) {
		    		    	   document.getElementById('ajax1').style.display ="block";
		    				 var new_row = "<table><tr><td style='width:25%;'><input class='Acc_Number1'  name='' type='text' style='padding-left:5px;width:100%;' value='"+data.ACCOUNT_NUMBER+"' id='Acc_Number1' readonly></td><td style='width:25%;'><input class='Acc_Name1'  name='' type='text' style='padding-left:5px;width:100%;' value='"+data.CUSTOMER_FULL_NAME+"' id='Acc_Name1' readonly></td></tr></table>";
		    					$("#mapping6").append(new_row);
		    		    	   });
		    		       });

				 });
		   });
			  $('.Acc_Number1').click(function(e){
					var val = $(this).closest('tr').find('.Acc_Number1').val();
					var val1 = $(this).closest('tr').find('.Acc_Name1').val();
					document.getElementById("Account_Name").value=val1;
					document.getElementById("Account_Number").value=val;
					$("#backhidden").fadeOut(200);
					document.getElementById('abc2').style.display = "none";
					  $("html").removeClass("htmlcss");
					});
			  $('#mapping6').on( 'click', '.Acc_Number1', function ( user ) {
				  var val = $(this).closest('tr').find('.Acc_Number1').val();
				  var val1 = $(this).closest('tr').find('.Acc_Name1').val();
					document.getElementById("Account_Name").value=val1;
					 document.getElementById("Account_Number").value=val;
					$("#backhidden").fadeOut(200);
					document.getElementById('abc2').style.display = "none";
					  $("html").removeClass("htmlcss");
					  });
			  $('.Acc_Name1').click(function(e){
					var val = $(this).closest('tr').find('.Acc_Number1').val();
					var val1 = $(this).closest('tr').find('.Acc_Name1').val();
					document.getElementById("Account_Name").value=val1;
					 document.getElementById("Account_Number").value=val;
					$("#backhidden").fadeOut(200);
					document.getElementById('abc2').style.display = "none";
					  $("html").removeClass("htmlcss");
					});
			  $('#mapping6').on( 'click', '.Acc_Name1', function ( user ) {
				  var val = $(this).closest('tr').find('.Acc_Number1').val();
				  var val1 = $(this).closest('tr').find('.Acc_Name1').val();
					document.getElementById("Account_Name").value=val1;
					 document.getElementById("Account_Number").value=val;
					$("#backhidden").fadeOut(200);
					document.getElementById('abc2').style.display = "none";
					  $("html").removeClass("htmlcss");
					  });
	});





	 $(function() {
		 $('form').submit(function(e) {
			 $("#loaderHidden").fadeTo(200, 1);
	    		document.getElementById('loader').style.display = "block";

		 });
	 });

	 function div_close()
		{
			$("#backhidden").fadeOut(200);
			document.getElementById('abc2').style.display = "none";
			 $("html").removeClass("htmlcss");
			return true;
		}


	  function MakerEither()
		 {
			 document.getElementById('error').innerHTML ="";


		  var propertyname1=document.getElementById("Account_Number").value ;
		    if ( propertyname1!='') {

		    	 $("#loaderHidden").fadeTo(200, 1);
		 	 		document.getElementById('loader').style.display = "block";
		 		    $.post('customernameexternal.web', {
		 		    	accname : propertyname1
							}, function(response) {
		 		    	if(response!= 0){

		 		   	window.location="customer_list_Editexternal?"+response;

		 		    	}
		 		   	else{
		 		   	 $("#loaderHidden").fadeOut(200);
			 	 		document.getElementById('loader').style.display = "none";
		 		   	$("html").removeClass("htmlcss");
		 		   document.getElementById('error').innerHTML = "No data available";
	 		    	}
		});
		 }

		    else
	    	{
	    	alert("Field Account number is mandatory");
	    	}
		}
</script>
<style>

	table#dynamic .form-group
{
margin-bottom:0px;
}

	#box {
  height: 0px;
  text-align: center;
  padding-top: 5px;
  padding-bottom: 5px;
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
</head>
<body>
<div id="wrapper">
     <!-- Navigation -->
           <jsp:include page="/WEB-INF/pages/head.jsp"/>
             <!-- Navigation -->
        <div id="page-wrapper">

        <div class="graphs">
   <!--main page code starts here -->

  <div class="container-fluid">
		<form  method="POST"  name="validatiom" action="customermaintenanceSaveExternal" class="form-horizontal">
		  <nav class="navbar-static-top screenhead"  >
     <br>
 <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;External Customer Profile</h3>
<!--  <br> -->

 <div class="row">
   <div class="btn-group col-sm-12">
  <button type="button"  id="back"   name="back"  class="btn btn-primary"  style="border-radius:5px;">Cancel</button>

  <button type="button"  id="n"  name="action"  class="btn btn-primary" style="border-radius:5px;">New</button>

 <button type="button"  id="q"  name="action" class="btn btn-primary" style="margin-left:5px;border-radius:5px;" >Enter Query</button>

 <input type="submit"  id="S"    name="action" class="btn btn-primary" value="Save" onclick="return Profilesave();" style="margin-left:5px;border-radius:5px;" />

   <input type="button"  id="qy"  onclick="return MakerEither();"   name="action" class="btn btn-primary" value="Execute Query"  style="margin-left:5px;border-radius:5px;"/>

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
<input type="number" class="form-control"  name="Account_Number"  id="Account_Number"  value="${account_num}"  onblur="AccnoAllFiledsPopluate()"  required="required" onkeypress="return event.charCode >= 48 && event.charCode <= 57" readonly/>
</div>
<div class="col-sm-1 col-xs-2 LoVicon" >
<img name="action" src="images/Lov.gif" class="img-rounded" alt="Cinque Terre" name="Accountnumber" width="22px"  id="lov" style="padding-top:2px;margin-left:-25px;">

    </div>
    <div class="col-sm-1 col-xs-10" >
    </div>
    <div id="custName">
    <label class=" control-label col-sm-2 col-xs-12">Account Name<label style="color: red;padding-left:10px;"></label></label>
<div class="col-sm-3 col-xs-10" >
<input type="text" class="form-control"  name="account_name"  id="Account_Name"  value="${account_name}"  />
</div>
</div>
    </div>

<div class="row form-group">
     <label class=" control-label col-sm-2 col-xs-12">End_Point_URL</label>
      <div class="col-sm-3 col-xs-10" >
       <input type="text" class="form-control" id="URL" name="End_Point_URL" value="${URL}">
     </div>
 </div>

 <div class="row form-group" style="margin-left:0px;" >
   <label  class="control-label checkbox-inline"> <input  type="checkbox" id="Alert" name="alert_enabled" >Enable Alerts</label>
    </div>

 <div class="row form-group">

 <div class="col-sm-3">
								<label  class="control-label checkbox-inline"><input type="checkbox" id="Transaction_Branch" name="trn_brn" >Transaction Branch</label>
								 </div>
								 <div class="col-sm-3" >
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="Account_Currency" name="account_currency" >Account Currency</label>
                                </div>

								<div class="col-sm-3 " >
								<label  class="control-label checkbox-inline"><input type="checkbox" id="Amount" name="trn_amt"  >Amount</label>
								</div>
								<div class="col-sm-3 " >
								<label  class="control-label checkbox-inline"><input type="checkbox" id="Instrument_Number" name="instrument"  >Instrument Number</label>
								</div>
								<div class="col-sm-3" >
								<label  class="control-label checkbox-inline"><input type="checkbox" id="Transaction_Date" name="trn_date" >Transaction Date</label>
								 </div>
								<div class="col-sm-3" >
                               <label  class="control-label checkbox-inline"><input type="checkbox" id="customer_full_name" name="customer_full_name" >Account Name</label>
                                </div>
                               <div class="col-sm-3" >
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="Balance" name="avail_bal" >Balance</label>
                                </div>

                               <div class="col-sm-3 " >
								<label  class="control-label checkbox-inline"><input type="checkbox" id="Customer_ID" name="customer_number">Customer ID</label>
								 </div>
                                <div class="col-sm-3" >
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="Transaction_Currency" name="trn_ccy" >Transaction Currency</label>
                                </div>
                                <!-- <div class="col-sm-3" >
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="First_Name" name="first_name" >First Name</label>
                                </div>
                                <div class="col-sm-3" >
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="Middle_Name" name="middle_name" >Middle Name</label>
                                </div>
                                <div class="col-sm-3" >
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="Last_Name" name="last_name" >Last Name</label>
                                </div> -->

                                <div class="col-sm-3" >
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="Account_Branch" name="branch_code" >Account Branch</label>
                                </div>
                                 <div class="col-sm-3" >
								<label  class="control-label checkbox-inline"><input type="checkbox" id="Value_Date" name="value_date" >Value Date</label>
                                </div>



                                <div class="col-sm-3" >
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="Masked_Account_Number" name="masked_acc_no" >Masked Account Number</label>
                                </div>
                                <!-- <div class="col-sm-3" >
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="End_Point_URL" name="URL" >End Point URL</label>
                                </div> -->
                                <div class="col-sm-3" >
                                 <label  class="control-label checkbox-inline"><input type="checkbox" id="Transaction_Time" name="flex_time">Transaction Time</label>

                                </div>

 </div>



 <div id = "backhidden">
  <div id="abc2">
  <div style="background:white;">
  <div class="row" style="padding-left:10px;">
<div class="col-xs-12">
 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;"><i class="fa fa-times" ></i></button> </div>
<div class="col-xs-6">
<div class="form-group" style="text-align:left;margin-bottom: 2px;">
<label class="col-xs-8">Account No</label>
</div>
<div class="form-group" style="margin-bottom: 2px;" >
<div class="col-xs-8">
<input type="text" id="Src_Acc_No" name="Src_Acc_No"  onkeyup="this.value = this.value.toUpperCase();" class="form-control" />
	</div>
	</div>
	</div>
	<div class="col-xs-6">
   <div class="form-group"  style="margin-bottom: 2px;">
     <div class="col-xs-4" style="text-align:center;">
	<input type="button" value="Search" id="Search_button"  name="Search_button" class="btn btn-primary" class="form-control">
	 </div>
	</div>
	</div>
	</div>
	</div>
  	</div>

<div class="wrap" >
    <table class="head" id='wraptable' width="100%" class=" table table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">
				<thead>
					  <tr style="background-color: #2B5979; color: #ffffff;text-align: center;">
						  <th  style="padding:5px;"><font color='white'>Account NO</font></th>
						  <th id='thead' style="padding:5px;"><font color='white'>Account Name</font></th>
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
 </div>
   </div>
 </form>


 </div>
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
