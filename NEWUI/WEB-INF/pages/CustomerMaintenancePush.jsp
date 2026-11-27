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

	    /* $.get('Customer_CategoryPush.web', {

        }, function(response) {

        	//var data1=response[0];

        var select = $('#Customer_Category');
        //select.find('option').remove();
          $('<option>').val("").text("Select The Customer Category").appendTo(select);


      $.each(response, function(index, value) {

    	  $('<option>').val(value).text(value).appendTo(select);

      });

	}); */
		 $('#back').click(function(){


		  		window.location="customermaintenancePush";
		  	 });

		$('#Search_button').click(function(){

    		var num=document.getElementById('Src_Cust_Num').value;
    		var num1=document.getElementById('Src_Cust_Name').value;

    		   $.get('SearchcustPush', {
    			   searcht:num,
    			   searcht1:num1
    	       }, function(response) {
    	    	   var select = $('#mapping6');
    	    	   select.find('td').remove();
    	    	   if(response=="")
    	    	   {
    	    		   //alert("hi");
    	    		   document.getElementById('mapped9').value ="No data available";

    		    	   document.getElementById('ajax1').style.display ="none";
    		    	   document.getElementById('ajaxerror1').style.display ="block";
    	    	   }


    		       response.forEach(function(data) {

    		    	   document.getElementById('ajax1').style.display ="block";
    		    	   document.getElementById('FromSearch').value="FromSearch";
    				 var new_row = "<table><tr><td style='width:25%;'><input class='firstName'  name='' type='text' style='padding-left:5px;width:100%;' value='"+data.CUSTOMER_NUMBER+"' id='Customer_Number1' readonly></td><td style='width:75%;'><input name='firstName1' type='text' value='"+data.CUSTOMER_FULL_NAME+"'  style='padding-left:5px;width:100%;' id='Customer_Name1' class='firstName1' readonly ></td></tr></table>";

    					$("#mapping6").append(new_row);

    		    	   });
    		       });

		 });



			 var a2 = document.getElementById("create").value;
			 var a5 = document.getElementById("view").value;
			 document.getElementById('Accountnumber').style.display = "none";
			 document.getElementById('lov').style.display = "none";
			 document.getElementById('chgcls').style.display = "none";
			 document.getElementById('lan').style.display = "none";
			$("#RECORD_STAT").attr('disabled',true);
			$("#Customer_Category").attr('disabled',true);
			$('#allTextBox').find('input, textarea').attr('disabled',true);
			document.getElementById('S').style.display ="none";
			   document.getElementById('qy').style.display ="none";
			   document.getElementById('back').style.display ="none";


			   if(a5==1)
				 {
		    		 document.getElementById('q').style.display ="block";
				 }
		    	 else
		    		 {
		    		 document.getElementById('q').style.display ="none";
		    		 }

			   if(a2==1)
				 {

				 }
		    	 else
		    		 {

		    		 }


			$("#Alert").click(function () {

	    		if (document.getElementById("Alert").checked) {
	   		     $('#DORMANCY_checkBox').attr('disabled',false);
	   		    $("#BRD_checkBox").attr('disabled',false);
	   		    $('#LOAN_DTLS_checkBox').attr('disabled',false);
	   		    $('#TD_DTLS_checkBox').attr('disabled',false);
	   		    $('#CHQ_DTLS_checkBox').attr('disabled',false);
	   		    $('#SI_DTLS_checkBox').attr('disabled',false);
	   		    /* $('#DLY_TXN_DTLS_checkBox').attr('disabled',false);
	   		    $('#MTY_TXN_DTLS_checkBox').attr('disabled',false); */
	   		/*  $('#sms_Alert').attr('disabled',false);
	   		    $('#email_Alert').attr('disabled',false);
	   		    $('#app_Alert').attr('disabled',false); */
	    		}
	    		else
	    			{
	    			   $("#DORMANCY_checkBox").prop('checked',false);
	    			    $('#DORMANCY_checkBox').attr('disabled',true);
	    			    $("#BRD_checkBox").prop('checked',false);
	    			    $('#BRD_checkBox').attr('disabled',true);
	    			    $("#LOAN_DTLS_checkBox").prop('checked',false);
	    			    $('#LOAN_DTLS_checkBox').attr('disabled',true);
	    				$("#TD_DTLS_checkBox").prop('checked',false);
	    				$('#TD_DTLS_checkBox').attr('disabled',true);
	    				$("#CHQ_DTLS_checkBox").prop('checked',false);
	    				$('#CHQ_DTLS_checkBox').attr('disabled',true);
	    				$("#SI_DTLS_checkBox").prop('checked',false);
	    				$('#SI_DTLS_checkBox').attr('disabled',true);
	    				/* $("#DLY_TXN_DTLS_checkBox").prop('checked',false);
	    				$('#DLY_TXN_DTLS_checkBox').attr('disabled',true);
	    				$("#MTY_TXN_DTLS_checkBox").prop('checked',false);
	    				$('#MTY_TXN_DTLS_checkBox').attr('disabled',true); */
	    				/* $('#sms_Alert').attr('disabled',true);
	    		   		    $('#email_Alert').attr('disabled',true);
	    		   		    $('#app_Alert').attr('disabled',true);
	    		   		 $("#sms_Alert").prop('checked',false);
	    		   		$("#email_Alert").prop('checked',false);
	    		   		$("#app_Alert").prop('checked',false); */
	    			}
	    	  });
		  $('.language').click(function(e){

				var val = $(this).closest('tr').find('.language').val();


				 document.getElementById("lang_code").value=val;


				$("#backhidden2").fadeOut(200);
				document.getElementById('abcde').style.display = "none";
				 $("html").removeClass("htmlcss");

				});
		  $('.language1').click(function(e){

				var val = $(this).closest('tr').find('.language').val();


				 document.getElementById("lang_code").value=val;


				$("#backhidden2").fadeOut(200);
				document.getElementById('abcde').style.display = "none";
				 $("html").removeClass("htmlcss");

				});

			$('#q').click(function(){

				document.getElementById("sl").innerHTML = "";
				   document.getElementById('back').style.display ="block";
				$('#allTextBox').find('input, textarea').attr('disabled',true);
				/*  document.getElementById("Mobile_no_1").disabled=true;
				  document.getElementById("email_id_1").disabled=true;
				  document.getElementById("charge_class").disabled=true;
				  document.getElementById("lang_code").disabled=true; */
				  document.getElementById("Customer_Number").disabled=false;
				  document.getElementById("Account_Number").disabled=false;


				 document.getElementById('lov').style.display = "block";
		   document.getElementById('qy').style.display ="block";
		   document.getElementById('S').style.display ="none";
		   //	document.getElementById('n').style.display ="none";
			document.getElementById('q').style.display ="none";
			document.getElementById('query').value="QUERY";


			$('#Alert').attr('disabled',true);
			  $('#DORMANCY_checkBox').attr('disabled',true);

			    $('#BRD_checkBox').attr('disabled',true);

			    $('#LOAN_DTLS_checkBox').attr('disabled',true);

				$('#TD_DTLS_checkBox').attr('disabled',true);

				$('#CHQ_DTLS_checkBox').attr('disabled',true);

				$('#SI_DTLS_checkBox').attr('disabled',true);

				/* $('#DLY_TXN_DTLS_checkBox').attr('disabled',true);

				$('#MTY_TXN_DTLS_checkBox').attr('disabled',true); */

          /* $('#sms_Alert').attr('disabled',true);

				$('#email_Alert').attr('disabled',true);

				$('#app_Alert').attr('disabled',true); */




			$("#Accountnumber").click(function(){

				var idsAll=0;

		    		var num=document.getElementById('Customer_Number').value;

		    		   $.get('Accountnumber_fetchPush', {
		    			   id:num

		    	       }, function(response) {
		    	    	   var select = $('#nethu1');
		    	    	   select.find('td').remove();

		    	    	   if(response=="No data available")
		    	    		   {


		    	    	   document.getElementById('mappingval1').style.display = "block";
	    					document.getElementById('mappingval').style.display = "none";
	    	    	   select.find('input').remove();
	    	    	   document.getElementById('mapped').value =response;
		    	    		   }

		    		       response.forEach(function(data) {


		    		    	   document.getElementById('mappingval1').style.display = "none";
		    					document.getElementById('mappingval').style.display = "block";

		    					  var new_row = "<tr><td><input class='account_num'  name='' type='text'  value='"+data.ACCOUNT_NUMBER+"' id='account"+idsAll+"' style='width:100%;' readonly></td><td><input name='' type='text' value='"+data.ACCOUNT_CURRENCY+"' id='cc"+idsAll+"' readonly class='ccy' style='width:100%;'/>  </td><td ><input name='' type='text'  value='"+data.BRANCH_CODE+"' id='branch4"+idsAll+"' class='branch' style='width:100%;' readonly/></td></tr>";
		    	           $("#nethu1").append(new_row);


		    		    	   });
		    		       });

		    		$("#backhidden1").fadeTo(200, 1);
		    		document.getElementById('abcd').style.display = "block";
		    		$("html").addClass("htmlcss");

		        });



		});

			  $("#lov").click(function(){


		    	document.getElementById('Src_Cust_Num').value="";
		    	document.getElementById('Src_Cust_Name').value="";
		    	 var num1=document.getElementById('query').value;

		    	/*  $.get('load_custnumbers', {

		    		 fetch:num1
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

	    		    	   document.getElementById('ajaxerror1').style.display ="none";
	    		    	   document.getElementById('ajax1').style.display ="block";


	    		    	   var new_row = "<table><tr><td style='width:25%;'><input class='firstName'  name='' type='text' style='padding-left:5px;width:100%;' value='"+data.CUSTOMER_NO+"' id='Customer_Number1' readonly></td><td style='width:75%;'><input name='firstName1' type='text' value='"+data.CUSTOMER_NAME1+"'  style='padding-left:5px;width:100%;' id='Customer_Name1' class='firstName1' readonly ></td></tr></table>";

	    					$("#mapping6").append(new_row);


	    		    	   });
	    		       }); */
	    		$("#backhidden").fadeTo(200, 1);
	    		document.getElementById('abcdefgh').style.display = "block";
		    	$("html").addClass("htmlcss");
		    	});
			  $('.firstName').click(function(e){

					var val = $(this).closest('tr').find('.firstName').val();
					var val1 = $(this).closest('tr').find('.firstName1').val();

					 document.getElementById("Customer_Number").value=val;
					 document.getElementById("Customer_Name").value=val1;

					$("#backhidden").fadeOut(200);
					document.getElementById('abcdefgh').style.display = "none";
					  document.getElementById('Accountnumber').style.display = "block";
					  document.getElementById('Account_Number').value= "";
					  document.getElementById('Account_Currency').value= "";
					  document.getElementById('Branch_Code').value= "";
					  $("html").removeClass("htmlcss");
					});

			  $('.firstName1').click(function(e){

					var val = $(this).closest('tr').find('.firstName').val();
					var val1 = $(this).closest('tr').find('.firstName1').val();

					 document.getElementById("Customer_Number").value=val;
					 document.getElementById("Customer_Name").value=val1;

					$("#backhidden").fadeOut(200);
					document.getElementById('abcdefgh').style.display = "none";
					  document.getElementById('Accountnumber').style.display = "block";
					  document.getElementById('Account_Number').value= "";
					  document.getElementById('Account_Currency').value= "";
					  document.getElementById('Branch_Code').value= "";
					  $("html").removeClass("htmlcss");
					});


				  $('#mapping6').on( 'click', '.firstName', function ( user ) {


					var val = $(this).closest('tr').find('.firstName').val();
					var val1 = $(this).closest('tr').find('.firstName1').val();

					 document.getElementById("Customer_Number").value=val;
					 document.getElementById("Customer_Name").value=val1;

					$("#backhidden").fadeOut(200);
					document.getElementById('abcdefgh').style.display = "none";
					  document.getElementById('Accountnumber').style.display = "block";
					  document.getElementById('Account_Number').value= "";
					  document.getElementById('Account_Currency').value= "";
					  document.getElementById('Branch_Code').value= "";
					  $("html").removeClass("htmlcss");
					});


				  $('#mapping6').on( 'click', '.firstName1', function ( user ) {
					var val = $(this).closest('tr').find('.firstName').val();
					var val1 = $(this).closest('tr').find('.firstName1').val();

					 document.getElementById("Customer_Number").value=val;
					 document.getElementById("Customer_Name").value=val1;

					$("#backhidden").fadeOut(200);
					document.getElementById('abcdefgh').style.display = "none";
					  document.getElementById('Accountnumber').style.display = "block";
					  document.getElementById('Account_Number').value= "";
					  document.getElementById('Account_Currency').value= "";
					  document.getElementById('Branch_Code').value= "";
					  $("html").removeClass("htmlcss");
					});



		        		  $('#nethu1').on( 'click', '.account_num', function ( user ) {


							var val = $(this).closest('tr').find('.account_num').val();
							var val1 = $(this).closest('tr').find('.ccy').val();
							var val2 = $(this).closest('tr').find('.branch').val();

							var val3 = $(this).closest('tr').find('.accountclass').val();


							 document.getElementById("Account_Number").value=val;
							 document.getElementById("Account_Currency").value=val1;
							 document.getElementById("Branch_Code").value=val2;
							 document.getElementById("accounttype").value=val3;




							$("#backhidden1").fadeOut(200);
							document.getElementById('abcd').style.display = "none";
							 $("html").removeClass("htmlcss");


							});

		        		  $('#nethu1').on( 'click', '.ccy', function ( user ) {

							var val = $(this).closest('tr').find('.account_num').val();
							var val1 = $(this).closest('tr').find('.ccy').val();
							var val2 = $(this).closest('tr').find('.branch').val();

							var val3 = $(this).closest('tr').find('.accountclass').val();


							 document.getElementById("Account_Number").value=val;
							 document.getElementById("Account_Currency").value=val1;
							 document.getElementById("Branch_Code").value=val2;
							 document.getElementById("accounttype").value=val3;




							$("#backhidden1").fadeOut(200);
							document.getElementById('abcd').style.display = "none";
							 $("html").removeClass("htmlcss");


							});


		        		  $('#nethu1').on( 'click', '.branch', function ( user ) {

							var val = $(this).closest('tr').find('.account_num').val();
							var val1 = $(this).closest('tr').find('.ccy').val();
							var val2 = $(this).closest('tr').find('.branch').val();

							var val3 = $(this).closest('tr').find('.accountclass').val();


							 document.getElementById("Account_Number").value=val;
							 document.getElementById("Account_Currency").value=val1;
							 document.getElementById("Branch_Code").value=val2;
							 document.getElementById("accounttype").value=val3;




							$("#backhidden1").fadeOut(200);
							document.getElementById('abcd').style.display = "none";
							 $("html").removeClass("htmlcss");


							});



		    	  $(".readonly").on('keydown paste', function(e){
		    	        e.preventDefault();
		    	    });

		    	  $('#Search_button').click(function(){

		    		  document.getElementById("search").value="Search";

		    	   });

		    	 $("#S").click(function(){

		        	 var check_all_textbox = 0;
		        	 var i=0;

		        	 var take =[];
		        	 var j=0;

		    		 same_values="";
		    		 same_values1="";


		 i=0;

		 j=0;
		 var min=0;
		 var max=0;
		 check_all_textbox=0;



		    	 });


    });


	 $(function() {

		 $('form').submit(function(e) {



			 $("#loaderHidden").fadeTo(200, 1);
	    		document.getElementById('loader').style.display = "block";



		 });




	 });

	 function MakerEither()
	 {
		 document.getElementById('error').innerHTML ="";
	  /* var propertyname=document.getElementById("Customer_Number").value ; */
	  var propertyname1=document.getElementById("Account_Number").value ;
	    if (propertyname1!='') {
	    	 $("#loaderHidden").fadeTo(200, 1);
	 	 		document.getElementById('loader').style.display = "block";

	 		    $.post('customernamePush.web', {
	 		    	accname : propertyname1
						}, function(response) {

	 		    	if(response != 0){
	 		   	window.location="customer_list_EditPush?"+response;

	 		    	}
	 		   	else{
 		    		/* alert("No data available"); */
 		    		 $("#loaderHidden").fadeOut(200);
		 	 		document.getElementById('loader').style.display = "none";
	 		   	$("html").removeClass("htmlcss");
	 		   	document.getElementById('error').innerHTML = "No data available";
 		    	}
	});
	 }

	    else
    	{
    	alert("Account number is mandatory");
    	}
	}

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
	/* function myFunction1() {
	    var x = document.getElementById("Account_Number");
	    x.value ="";
	} */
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
	function div_close4()
	{
		$("#backhidden4").fadeOut(200);
		document.getElementById('abc1').style.display = "none";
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



	function emailvalidation(){
		var user_email=document.getElementById("email_id_1").value;
		var mailformat = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
		+ "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";

		  if(!user_email.match(mailformat) && user_email!='')  {
		alert("Please enter a valid Email");
		document.getElementById("email_id_1").value="";
		        return false;
		}else{
		return true;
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
		<form  method="POST"  name="validatiom" action="customermaintenanceSavePush" class="form-horizontal" onsubmit="return passwordChange();">
		  <nav class="navbar-static-top screenhead"  >
     <br>
 <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Push Customer Profile</h3>
<!--  <br> -->

 <div class="row">
   <div class="btn-group col-sm-12">
  <button type="button"  id="back"   name="back"  class="btn btn-primary"  style="border-radius:5px;">Cancel</button>

 <!-- <button type="button"  id="n"  name="action"  class="btn btn-primary" style="border-radius:5px;">New</button> -->

 <button type="button"  id="q"  name="action" class="btn btn-primary" style="margin-left:5px;border-radius:5px;" >Enter Query</button>

 <input type="submit"  id="S"    name="action" class="btn btn-primary" value="Save" style="margin-left:5px;border-radius:5px;"/>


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
  <label class=" control-label col-sm-2 col-xs-12">Customer Number<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-2 col-xs-10" >
<input type="number" class="form-control"  name="Customer_Number"  id="Customer_Number"  value="${cust_num}"  required="required"  onkeyup="myFunction()" onkeypress="return event.charCode >= 48 && event.charCode <= 57"/>
</div>
<div class="col-sm-1 col-xs-2 LoVicon" >
<img onclick="div_show()" src="images/Lov.gif" class="img-rounded" alt="Cinque Terre" width="22px" id="lov" style="display:inline-block;padding-top:2px;margin-left:-25px;">
    </div>

   <label class=" control-label col-sm-1 col-xs-12" >Name</label>
<div class="col-sm-2 col-xs-10" >
<input type="text" class="form-control"  name="Customer_Name"  id="Customer_Name" value="${name}" readonly>
    </div>
    <c:choose>
    <c:when test="${status=='C'}">

  <label class=" control-label col-sm-2 col-xs-12">Record Status </label>

    <div class="col-sm-2 col-xs-10" >
  <select class="form-control" name="RECORD_STAT" id="RECORD_STAT">
  <option value="O" >Open</option>
<option value="C" selected>Close</option>

</select>
  </div>

    </c:when>
      <c:when test="${status=='O'}">

  <label class=" control-label col-sm-2 col-xs-12">Record Status </label>

    <div class="col-sm-2 col-xs-10">
  <select class="form-control" name="RECORD_STAT" id="RECORD_STAT">
  <option value="O" selected >Open</option>
<option value="C" >Close</option>

</select>
  </div>

    </c:when>
    <c:otherwise>

  <label class=" control-label col-sm-2 col-xs-12">Record Status </label>

    <div class="col-sm-2 col-xs-10">
  <select class="form-control" name="RECORD_STAT" id="RECORD_STAT">
  <option value="O" selected >Open</option>
<option value="C" >Close</option>

</select>
  </div>

    </c:otherwise>
</c:choose>

</div>

<div class="row form-group">
  <label class=" control-label col-sm-2 col-xs-12">Account Number<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-2 col-xs-10" >
<input type="number" class="form-control"  name="Account_Number"  id="Account_Number"  value="${account_num}"  required="required" onkeypress="return event.charCode >= 48 && event.charCode <= 57"/>
</div>
<div class="col-sm-1 col-xs-2 LoVicon" >
<img name="action" src="images/Lov.gif" class="img-rounded" alt="Cinque Terre" name="Accountnumber" width="22px"  id="Accountnumber" style="padding-top:2px;margin-left:-25px;">

    </div>

   <label class=" control-label col-sm-1 col-xs-12" >Currency</label>
<div class="col-sm-2 col-xs-10" >
<input type="text" class="form-control"  name="Account_Currency"  id="Account_Currency" value="${currency}" readonly>
    </div>
      <label class=" control-label col-sm-2 col-xs-12">Customer Category</label>
<div class="col-sm-2 col-xs-10" >
 <select class="form-control" name=Customer_Category id="Customer_Category">
</select>
    </div>


</div>
<div class="row form-group">
     <label class=" control-label col-sm-2 col-xs-12">Charge Class</label>
<div class="col-sm-2 col-xs-10" >
<input type="text"   class="form-control"  name="charge_class"  id="charge_class" value="${chrgclss}" readonly>
    </div>
<div class="col-sm-1 col-xs-2" >
<img  src="images/Lov.gif" class="chgcls" alt="Cinque Terre" name="chgcls" width="22px"  id="chgcls" style="padding-top:2px;margin-left:-25px;">
    </div>
      <label class=" control-label col-sm-1 col-xs-12">Branch</label>
<div class="col-sm-2 col-xs-10"  >
<input type="text" class="form-control"  name="Branch_Code"  id="Branch_Code" value="${branch}" readonly>
    </div>
    <label class=" control-label col-sm-2 col-xs-12 ">Preferred Language</label>
<div class="col-sm-2 col-xs-10" >
<input type="text" class="form-control"  name="lang_code"  id="lang_code" value="${lang}" onkeyup="myFunction2()">
  </div>
<div class="col-sm-1 col-xs-2 LoVicon" >
<img onclick="div_show1()" src="images/Lov.gif" class="img-rounded" width="22px" alt="Cinque Terre" id="lan" style="padding-top:2px;margin-left:-25px;">

    </div>
</div>

<!-- <div class="row form-group">



</div> -->
<!-- <div  class="row form-group">



</div> -->

      <div class="row form-group" style="margin-left:0px;" >
   <label  class="control-label checkbox-inline"> <input  type="checkbox" id="Alert" name="Alert" >Enable Alerts</label>
    </div>

   <div class="row form-group"  style="margin-left:0px;" >

								<label  class="control-label checkbox-inline"><input type="checkbox" id="BRD_checkBox" name="BDY_DTLS" >Birthday</label>

								<label  class="control-label checkbox-inline"><input type="checkbox" id="DORMANCY_checkBox" name="DORMANCY" >Dormancy</label>

								<label  class="control-label checkbox-inline"><input type="checkbox" id="LOAN_DTLS_checkBox" name="LOAN_DTLS"  >Loan</label>

								<label  class="control-label checkbox-inline"><input type="checkbox" id="TD_DTLS_checkBox" name="TD_DTLS"  >Term Deposit</label>

								<label  class="control-label checkbox-inline"><input type="checkbox" id="CHQ_DTLS_checkBox" name="CHQ_DTLS" >Cheque Returns</label>

								<label  class="control-label checkbox-inline"><input type="checkbox" id="SI_DTLS_checkBox" name="SI_DTLS" >Standing Instruction</label>

                               <!--  <label  class="control-label checkbox-inline"><input type="checkbox" id="DLY_TXN_DTLS_checkBox" name="DLY_TXNS" >Daily Statement</label>

                                <label  class="control-label checkbox-inline"><input type="checkbox" id="MTY_TXN_DTLS_checkBox" name="MONTHLY_STMT">Monthly Statement</label> -->

 </div>

</div>


 	  <br>



 <div id = "backhidden">
  <div id="abcdefgh">
  <div style="background:white;">
  <div class="row" style="padding-left:10px;">
   <div class="col-xs-12">
 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;"><i class="fa fa-times" ></i></button> </div>
  <div class="col-xs-6">
    <div class="form-group" style="text-align:left;margin-bottom: 2px;" >
<label class="col-xs-10">Customer NO</label>
</div>
<div class="form-group" style="margin-bottom: 2px;" >
<div class="col-xs-10">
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
<label class="col-xs-10">Customer Name</label>
</div>
<div class="form-group" style="margin-bottom: 2px;" >
<div class="col-xs-10">
<input type="text" id="Src_Cust_Name" name="Src_Cust_Name"  onkeyup="this.value = this.value.toUpperCase();" class="form-control" />
	</div>
	</div>
	</div>
	<div class="col-xs-6">
   <div class="form-group"  style="margin-bottom: 2px;">
     <div class="col-xs-4" style="padding-top:25px;text-align:center;">
	<input type="button" value="Search" id="Search_button"  name="Search_button" class="btn btn-primary" class="form-control">
	 </div>
	</div>
	</div>
	</div>
	</div>
	</div>

<div class="wrap" >

    <table class="head"  width="100%" class=" table table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">
				<thead>
					  <tr style="background-color: #2B5979; color: #ffffff;text-align: center;">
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
 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close1()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button> </div>
<div style="background-color:white;">
<div class="wrap">
  <div id="mappingval">
    <table class="messages" class="head" width="100%"  class=" table table-bordered table-responsive" cellspacing="0" border=2>

						<thead>
					  <tr style="background-color: #2B5979; color: #ffffff;text-align: center;">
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
					  <tr style="background-color: #2B5979; color: #ffffff;font-size: 12px;text-align: center;">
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

 <!--  chgclass Lov -->
 <div id = "backhidden4">
  <div id="abc1">
 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close4()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button> </div>
<div style="background-color:white;">
<div class="wrap">
  <div id="chgclsvals">
    <table class="messages" class="head" width="100%"  class=" table table-bordered table-responsive" cellspacing="0" border=2>

						<thead>
					  <tr style="background-color: #2B5979; color: #ffffff;text-align: center;">
						  <th style="padding:5px;"><font color='white'>Charge Class</font></th>
						  </tr>
	</thead>

			</table>
			<div class="inner_table">
			  <table id="Accchgcls">

			  </table>
			</div>
    </div>
    <div id="chgclsvals1" style="background-color:white;">
     <table class="messages" class="head" width="100%"  class=" table table-bordered table-responsive" cellspacing="0" border=2>

						<thead>
					  <tr style="background-color: #2B5979; color: #ffffff;text-align: center;">
						  <th style="padding:5px;"><font color='white'>Charge Class</font></th>
						  </tr>
	</thead>

			</table>
    <div class="inner_table">
    	 <table>
			 <tr>
			 <td>
			 <input type="text"  id="nodata" name="nodata" style="text-align:center;width:100%;color:red;" readonly>
			 </td>
			 </tr>
          </table>
          </div>
    </div>

    </div>
  </div>
  </div>
  </div>
 <!--  chgclass Lov -->



   <div id = "backhidden2">
  <div id="abcde">

 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close2()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button> </div>
 <div style="background-color:white;">
<div class="wrap">
    <table class="head"  id="language" class=" table table-bordered table-responsive" cellspacing="0" border=2>


					  <tr style="background-color: #2B5979; color: #ffffff;font-size: 12px;text-align: center;">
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





  <input type="hidden" id="autoclick" name="autoclick"  value="${LOV}">
    <input type="hidden" id="Customer5" name="Customer5"  value="${Customer5}">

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


               <input type="hidden" id="FromSearch" name="FromSearch" />

                    <input type="hidden" id="search" name="search" />
                      <input type="hidden" id="query" name="query" value="${query}" />

               <input type="hidden" id="alert" name="alert"  value="${alert}">
               <%-- <input type="hidden" id="bdy" name="bdy"  value="${bdy}">
               <input type="hidden" id="dormancy" name="dormancy"  value="${dormancy}">
               <input type="hidden" id="loan" name="loan"  value="${loan}">
               <input type="hidden" id="td" name="td"  value="${td}">
               <input type="hidden" id="checqe" name="checqe"  value="${checqe}">
               <input type="hidden" id="dly" name="dly"  value="${dly}">
                <input type="hidden" id="mty" name="mty"  value="${mty}">
                 <input type="hidden" id="si" name="si"  value="${si}"> --%>
                 <input type="hidden" id="accounttype" name="accounttype">

                <input type="hidden" id="Customer_Number" name="Customer_Number"  value="${cust_num}">
                 <input type="hidden" id="Account_Number" name="Account_Number"  value="${account_num}">


  <input type="hidden" class="form-control" id="view" value="${view1}" name="view">
	     <input type="hidden" class="form-control" id="create" value="${create}" name="create">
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


	    			$("a.CustomerPush").addClass('active');
	    		 	$("a.CustomerDetailsPush").addClass('active');
	    		 	$("a.CustomerDetails").removeClass('active');
	    		 	$("#link2").removeClass('in');
	    			$("#Customer").removeClass('active');
	});
	</script>


</body>
</html>
