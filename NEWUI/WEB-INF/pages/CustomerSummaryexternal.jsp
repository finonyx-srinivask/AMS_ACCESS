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

		$(function() {

			 $('form').submit(function(e) {

				 $("#loaderHidden").fadeTo(200, 1);
		    		document.getElementById('loader').style.display = "block";


			 });

		 });
	function make(e) {
		 $("#loaderHidden").fadeTo(200, 1);
			document.getElementById('loader').style.display = "block";
			  $("html").addClass("htmlcss");
	}

 $(function () {

		   	/* var g=$('#from').val();
		   	 setTimeout(function(){  document.getElementById("RECORD_STAT").value =g; }, 600); */

		 	var h=$('#auth').val();
		   	 setTimeout(function(){  document.getElementById("AUTH_STAT").value =h; }, 600);

		  	/* var k=$('#cust').val();
		   	 setTimeout(function(){  document.getElementById("Customer_Number").value =k; }, 600); */
		   	var l=$('#acc').val();
		   	 setTimeout(function(){  document.getElementById("Account_Number").value =l; }, 600);


	 });



 $(document).ready(function() {



	 /* var g=$('#maker_id').val(); */

	/*  $.post('Makerids', {

		}, function(response) {

		var select = $('#Maker');

		select.find('option').remove();

		$('<option>').val("").text("Select").appendTo(select);
		$.each(response, function(index, value) {

		 $('<option>').val(value).text(value).appendTo(select);


		});
	   	 setTimeout(function(){  document.getElementById("Maker").value =g; }, 600);
		}); */

	 /* $("#lov").click(function(){
 		$("#backhidden").fadeTo(200, 1);
 		document.getElementById('abc2').style.display = "block";
	    	$("html").addClass("htmlcss");
	    	}); */


	 /* $('#Search_button').click(function(){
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
		 });*/

	/*  $('.Acc_Number1').click(function(e){
			var val = $(this).closest('tr').find('.Acc_Number1').val();
			document.getElementById("Account_Number").value=val;
			$("#backhidden").fadeOut(200);
			document.getElementById('abc2').style.display = "none";
			  $("html").removeClass("htmlcss");
			}); */
	 /*  $('#mapping6').on( 'click', '.Acc_Number1', function ( user ) {
		  var val = $(this).closest('tr').find('.Acc_Number1').val();
			 document.getElementById("Account_Number").value=val;
			$("#backhidden").fadeOut(200);
			document.getElementById('abc2').style.display = "none";
			  $("html").removeClass("htmlcss");
			  });  */

	});


function Mysearch(){
    var accno = document.getElementById("Account_Number").value;
    var AUTH_STAT = document.getElementById("AUTH_STAT").value;
    /* var Maker = document.getElementById("Maker").value; */
    if(AUTH_STAT == 'U')
	{
	 /* if(Maker == '')
		 {
			alert("Field Created By is mandatory");
	    	return false;
		 } */
	return true;
	}
 if(accno == '')
	{
	alert("Field Account number is mandatory");
	return false;
	}
else{
	return true;
}

}
function div_close()
{
	$("#backhidden").fadeOut(200);
	document.getElementById('abc2').style.display = "none";
	 $("html").removeClass("htmlcss");
	return true;
}
    </script>
<style>
/* .active {
  background-color: black;
  color:white;
}
 */
 /* .wrap {
	width: 100%;
}

.wrap table {
	width: 100%;
	table-layout: fixed;
} */
/*  table tr td {
	padding: 1px;
	border: 1px solid #eee;
 	width: 100px;
	word-wrap: break-word;
	align : left;
} */
/* .inner_table {
	min-width:100%;
	height: 200px;
	 overflow-y: auto;
	 overflow-x:scroll;
}
.inner_table table tr td {
    padding-left: 2px;
	border: 1px solid black;
	word-wrap: break-word;
	text-align : left;
} */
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
<form class="form-horizontal" method="post" action="custviewexternal">
  <nav class="navbar-static-top screenhead"  >
     <br>
     <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;External Profile Summary</h3>
     </nav>
 <br><br><br><br>
 <!-- text fields div starts here -->
<div class="TopSpacechangepwd">
<div id ="loaderHidden">
<div id ="loader" class="spinner">
  <div class="bounce1"></div>
  <div class="bounce2"></div>
  <div class="bounce3"></div>
</div>
</div>
 <div class="form-group ">
     <%--  <label class="control-label col-sm-2" for="pwd">Customer NO</label>
      <div class="col-sm-3">
        <input type="number" class="form-control" id="Customer_Number"  name="customer_number" value=""  onkeypress="return event.charCode >= 48 && event.charCode <= 57">
      </div> --%>

      <label class="control-label col-sm-2" for="pwd" >Account NO</label>
       <div class="col-sm-3">
        <input type="number" class="form-control" id="Account_Number"  name="account_number" value="" onkeypress="return event.charCode >= 48 && event.charCode <= 57" >
      </div>
      <!-- <div class="col-sm-1 col-xs-2 LoVicon" >
<img name="action" src="images/Lov.gif" class="img-rounded" alt="Cinque Terre" name="Accountnumber" width="22px"  id="lov" style="padding-top:2px;margin-left:-25px;">
    </div> -->
<div class="col-sm-2">
      </div>
       <label class="control-label col-sm-2" for="pwd" >Auth Status</label>
      <div  class="col-sm-3" >
      <select class="form-control" id="AUTH_STAT" name="auth_stat" >
      <option value="">Select</option>
        <option value="A">Auth</option>
          <option value="U">UnAuth</option>
      </select>
      </div>


       <%--  <label class="control-label col-sm-2" for="pwd" >Mobile No</label>
       <div class="col-sm-3">
    <input type="text" maxlength="15" class="form-control"   onkeypress="return event.charCode >= 48 && event.charCode <= 57" name="mobile_no"  id="mobile_no" value="" placeholder="" >
      </div> --%>
    </div>

    <div class="form-group ">
     <!--  <label class="control-label col-sm-2" for="pwd">Email Id</label>
      <div class="col-sm-3">
      <input type="text" class="form-control"  name="email_id"  id="email_id" value="" onkeyup="this.value = this.value.toLowerCase();" onblur="emailvalidation()" >
      </div> -->
     <!--  <label class="control-label col-sm-2" for="pwd">Record Status</label>
      <div  class="col-sm-3" >
      <select class="form-control" id=RECORD_STAT name="record_stat">
      <option value="">Select</option>
        <option value="O">Open</option>
          <option value="C">Close</option>
      </select>
      </div>
      <div class="col-sm-2">
      </div>-->
     <!--  <label class="control-label col-sm-2" for="pwd" >Created By</label>
      <div  class="col-sm-3" >
      <select class="form-control" id="Maker" name="Maker" >

      </select>
      </div> -->

    </div>

    <div class="form-group">

       <div class="col-sm-2">
      </div>

    </div>


    <div class="row text-center form-group">
    <br>
    <button type = "Submit"  name="action" value="Clear" id="Clear" class = "btn btn-primary"  style="padding-left:15px;padding-right:15px;">Clear</button>
  <button  class="btn btn-primary" id="Search" type="submit" name="action" value="Search"  style="padding-left:15px;padding-right:15px;" onclick="return Mysearch();"> Search</button>
      </div>



      <!-- <div id = "backhidden">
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
						  <th  style="padding:5px;text-align: center;"><font color='white'>Account NO</font></th>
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
  </div> -->


 <%-- <input type="hidden" name="from" id="from" value="${status}"> --%>

  <input type="hidden" name="auth" id="auth" value="${auth}">
  <%-- <input type="hidden" name="email" id="email" value="${email}">
    <input type="hidden" name="mobno" id="mobno" value="${mobno}"> --%>
 <%-- <input type="hidden" name="cust" id="cust" value="${cust}"> --%>
    <input type="hidden" name="acc" id="acc" value="${acc}">
    <%-- <input type="hidden" name="maker_id" id="maker_id" value="${maker_id}"> --%>
    <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
<jsp:include page="/WEB-INF/views/includes/bodyforCustomerSummaryexternal.jsp"/>

</div>

</form>
 </div>
      <!--main page code ends here -->
		</div>
       </div>
      <!-- /#page-wrapper -->
   </div>
    <!-- /#wrapper -->
    <!-- Bootstrap Core JavaScript -->
    <script src="js/bootstrap.min.js"></script>
	    	    <script type="text/javascript">
$(document).ready(function(){
  	$("#side-menu").metisMenu({
			   activeClass: 'active'
		 });
	$("a.ExternalSummary").addClass('active');
	 	$("a.CustomerExternal").addClass('active');
		 $("a.CustomerSummaryadd").removeClass('active');
		$("#link2").removeClass('in');
		$("#Customer").removeClass('active');
	});
	</script>


</body>
</html>
