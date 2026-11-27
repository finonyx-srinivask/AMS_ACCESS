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
	
<script type="text/javascript">

	$(document).ready(function() {
		  $(window).keydown(function(event){
		    if(event.keyCode == 13) {
		      event.preventDefault();
		      return false;
		    }
		  });

		  $("#sms_CR").click(function(){
				 var sms_CR = document.getElementById("sms_CR");
				 if (sms_CR.checked == true){
					  document.getElementById("SMS_CR_LIMIT").disabled=false;
				 }
				  else{
					  document.getElementById("SMS_CR_LIMIT").disabled=true;
					  document.getElementById("SMS_CR_LIMIT").value="";
				  }
			});
			$("#sms_DR").click(function(){
				 var sms_DR = document.getElementById("sms_DR");
				 if (sms_DR.checked == true){

					  document.getElementById("SMS_DR_LIMIT").disabled=false;
				 }
				  else{
					  document.getElementById("SMS_DR_LIMIT").disabled=true;
					  document.getElementById("SMS_DR_LIMIT").value="";
				  }
			});
			$("#EMAIL_CR").click(function(){
				 var EMAIL_CR = document.getElementById("EMAIL_CR");
				 if (EMAIL_CR.checked == true){
					  document.getElementById("EMAIL_CR_LIMIT").disabled=false;
				 }
				  else{
					  document.getElementById("EMAIL_CR_LIMIT").disabled=true;
					  document.getElementById("EMAIL_CR_LIMIT").value="";
				  }

			});
			$("#EMAIL_DR").click(function(){
				var EMAIL_DR = document.getElementById("EMAIL_DR");
				 if (EMAIL_DR.checked == true){
					  document.getElementById("EMAIL_DR_LIMIT").disabled=false;
				 }
				  else{
					  document.getElementById("EMAIL_DR_LIMIT").disabled=true;
					  document.getElementById("EMAIL_DR_LIMIT").value="";
				  }
			});
		$('#email_id_1').on("change",(function(e){
			document.getElementById('availEmailprofile').value = "";
	var account_no = document.getElementById("Account_Number").value;
	var mobno = document.getElementById("Mobile_no_1").value;
	var email = document.getElementById("email_id_1").value;

	 if((mobno != '' && email != '') || (mobno != '' && email == '') || (mobno == '' && email != ''))
	{
		 $.get('SaveProfileadd', {
				account_no:account_no,
				   mobno:"",
				   email:email,
				   from:"new"
		       }, function(response) {
		    		   response.forEach(function(data) {

		    		  if(email == data.email_id)
	    			  {
		    			   document.getElementById("availEmailprofile").value = data.email_id;
	    			  }
		    		   });
	});
	}
}));
$("#Mobile_no_1").on("change",(function(e){
	document.getElementById('availMobprofile').value = "";

	var account_no = document.getElementById("Account_Number").value;
	var mobno = document.getElementById("Mobile_no_1").value;
	var email = document.getElementById("email_id_1").value;

	 if((mobno != '' && email != '') || (mobno != '' && email == '') || (mobno == '' && email != ''))
	{
		 $.get('SaveProfileadd', {
				account_no:account_no,
				   mobno:mobno,
				   email:"",
				   from:"new"
		       }, function(response) {
		    		   response.forEach(function(data) {
		    			   if(mobno == data.mobile_no)
			    			  {
			    			   document.getElementById("availMobprofile").value = data.mobile_no;
			    			  }
			    		  /* if(email == data.email_id)
		    			  {
			    			   document.getElementById("availMobprofile").value = data.email_id;
		    			  } */
		    		   });
	});
	}
}));
});
	$(document).ready(function(){

	    $.get('Customer_Categoryadd.web', {

        }, function(response) {

        	//var data1=response[0];

        var select = $('#Customer_Category');
        //select.find('option').remove();
          $('<option>').val("").text("Select").appendTo(select);


      $.each(response, function(index, value) {

    	  $('<option>').val(value).text(value).appendTo(select);

      });

	});
		 $('#back').click(function(){


		  		window.location="customermaintenanceadd";
		  	 });



			 var a2 = document.getElementById("create").value;
			 var a5 = document.getElementById("view").value;
			 document.getElementById('Accountnumber').style.display = "none";
			 document.getElementById('lov').style.display = "none";
			 document.getElementById('lan').style.display = "none";
			$("#RECORD_STAT").attr('disabled',true);
			$("#Customer_Category").attr('disabled',true);
			//$('#allTextBox').find('input, textarea').attr('disabled',true);
			
				$("#Customer_Number").attr('disabled',true);
				$("#Customer_Name").attr('disabled',true);
				$("#Account_Number").attr('disabled',true);
				$("#Account_Currency").attr('disabled',true);
				$("#Customer_Category").attr('disabled',true);
				$("#lang_code").attr('disabled',true);
				$("#email_id_1").attr('disabled',true);
				$("#Mobile_no_1").attr('disabled',true);
				$("#Branch_Code").attr('disabled',true);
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
				
			
			 $('#Alert').attr('disabled',true);
  		     $('#DORMANCY_checkBox').attr('disabled',true);
	   		    $("#BRD_checkBox").attr('disabled',true);
	   		    $('#LOAN_DTLS_checkBox').attr('disabled',true);
	   		    $('#TD_DTLS_checkBox').attr('disabled',true);
	   		    $('#CHQ_DTLS_checkBox').attr('disabled',true);
	   		    $('#SI_DTLS_checkBox').attr('disabled',true);
	   		    $('#DLY_TXN_DTLS_checkBox').attr('disabled',true);
	   		    $('#MTY_TXN_DTLS_checkBox').attr('disabled',true);
			
			
			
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
				   document.getElementById('n').style.display ="block";
				 }
		    	 else
		    		 {
		    		 document.getElementById('n').style.display ="none";
		    		 }


			/* $("#Alert").click(function () {

	    		if (document.getElementById("Alert").checked) {

	    		}
	    		else
	    			{

	    			}
	    	  }); */
	    	  $("#Alert").click(function () {

		    		if (document.getElementById("Alert").checked) {
		   		     $('#DORMANCY_checkBox').attr('disabled',false);
		   		    $("#BRD_checkBox").attr('disabled',false);
		   		    $('#LOAN_DTLS_checkBox').attr('disabled',false);
		   		    $('#TD_DTLS_checkBox').attr('disabled',false);
		   		    $('#CHQ_DTLS_checkBox').attr('disabled',false);
		   		    $('#SI_DTLS_checkBox').attr('disabled',false);
		   		    $('#DLY_TXN_DTLS_checkBox').attr('disabled',false);
		   		    $('#MTY_TXN_DTLS_checkBox').attr('disabled',false);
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
		    				$("#DLY_TXN_DTLS_checkBox").prop('checked',false);
		    				$('#DLY_TXN_DTLS_checkBox').attr('disabled',true);
		    				$("#MTY_TXN_DTLS_checkBox").prop('checked',false);
		    				$('#MTY_TXN_DTLS_checkBox').attr('disabled',true);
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
				 document.getElementById("Mobile_no_1").disabled=false;
				  document.getElementById("email_id_1").disabled=false;
				  document.getElementById("Customer_Number").disabled=false;
				  document.getElementById("Account_Number").disabled=false;
				 document.getElementById('lov').style.display = "block";
		        document.getElementById('qy').style.display ="block";
		        document.getElementById('S').style.display ="none";
		  	document.getElementById('n').style.display ="none";
			document.getElementById('q').style.display ="none";
			document.getElementById('query').value="QUERY";


			$('#Alert').attr('disabled',true);
			$('#DORMANCY_checkBox').attr('disabled',true);

		    $('#BRD_checkBox').attr('disabled',true);

		    $('#LOAN_DTLS_checkBox').attr('disabled',true);

			$('#TD_DTLS_checkBox').attr('disabled',true);

			$('#CHQ_DTLS_checkBox').attr('disabled',true);

			$('#SI_DTLS_checkBox').attr('disabled',true);

			$('#DLY_TXN_DTLS_checkBox').attr('disabled',true);

			$('#MTY_TXN_DTLS_checkBox').attr('disabled',true);

			 /* $('#sms_Alert').attr('disabled',true);

			$('#email_Alert').attr('disabled',true);

			$('#app_Alert').attr('disabled',true); */

				$("#Accountnumber").click(function(){

					var idsAll=0;

			    		var num=document.getElementById('Customer_Number').value;

			    		   $.get('Accountnumber_fetchadd', {
			    			   id:num,
			    			   from:"query"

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


				$('#Search_button').click(function(){

		    		var num=document.getElementById('Src_Cust_Num').value;
		    		var num1=document.getElementById('Src_Cust_Name').value;

		    		   $.get('Searchcustadd', {
		    			   searcht:num,
		    			   searcht1:num1,
		    			   from:"query"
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

		});
			 $("#n").click(function(){
				  document.getElementById("sl").innerHTML = "";
				  $("#Customer_Category").attr('disabled',false);
				  $('#Alert').attr('disabled',false);
				  
				  
				  $('#Alert').attr('disabled',false);
				  $("#Customer_Number").attr('disabled',false);
					$("#Customer_Name").attr('disabled',false);
					$("#Account_Number").attr('disabled',false);
					$("#Account_Currency").attr('disabled',false);
					$("#Customer_Category").attr('disabled',false);
					$("#lang_code").attr('disabled',false);
					$("#email_id_1").attr('disabled',false);
					$("#Mobile_no_1").attr('disabled',false);
					$("#Branch_Code").attr('disabled',false);
					
					$("#sms_enabled").attr('disabled',false);
					$("#sms_CR").attr('disabled',false);
					$("#sms_DR").attr('disabled',false);
					$("#SMS_OTHER").attr('disabled',false);
					$("#SMS_ACC_MASK").attr('disabled',false);
					$("#SMS_SHOW_BALANCE").attr('disabled',false);
					$("#show_weekly_balance_sms").attr('disabled',false);
					$("#show_monthly_balance_sms").attr('disabled',false);
					
					$("#email_enabled").attr('disabled',false);
					$("#EMAIL_CR").attr('disabled',false);
					$("#EMAIL_DR").attr('disabled',false);
					$("#EMAIL_OTHER").attr('disabled',false);
					$("#EMAIL_ACC_MASK").attr('disabled',false);
					$("#EMAIL_SHOW_BALANCE").attr('disabled',false);
					$("#show_weekly_balance_email").attr('disabled',false);
					$("#show_monthly_balance_email").attr('disabled',false);


				 /*  $('#DORMANCY_checkBox').attr('disabled',false);

				    $('#BRD_checkBox').attr('disabled',false);

				    $('#LOAN_DTLS_checkBox').attr('disabled',false);

					$('#TD_DTLS_checkBox').attr('disabled',false);

					$('#CHQ_DTLS_checkBox').attr('disabled',false);

					$('#SI_DTLS_checkBox').attr('disabled',false);

					$('#DLY_TXN_DTLS_checkBox').attr('disabled',false);

					$('#MTY_TXN_DTLS_checkBox').attr('disabled',false); */

					 /* $('#sms_Alert').attr('disabled',false);

					$('#email_Alert').attr('disabled',false);

					$('#app_Alert').attr('disabled',false); */
					/* alert(document.getElementById("Alert").checked);
					if (document.getElementById("Alert").checked) {
						alert('if');
			   		     $('#DORMANCY_checkBox').attr('disabled',false);
			   		    $("#BRD_checkBox").attr('disabled',false);
			   		    $('#LOAN_DTLS_checkBox').attr('disabled',false);
			   		    $('#TD_DTLS_checkBox').attr('disabled',false);
			   		    $('#CHQ_DTLS_checkBox').attr('disabled',false);
			   		    $('#SI_DTLS_checkBox').attr('disabled',false);
			   		    $('#DLY_TXN_DTLS_checkBox').attr('disabled',false);
			   		    $('#MTY_TXN_DTLS_checkBox').attr('disabled',false);
			   		/*  $('#sms_Alert').attr('disabled',false);
			   		    $('#email_Alert').attr('disabled',false);
			   		    $('#app_Alert').attr('disabled',false); */
			    		/*}
			    		else
			    			{
			    			alert('else');
			    			    $('#DORMANCY_checkBox').attr('disabled',true);
			    			    $('#BRD_checkBox').attr('disabled',true);
			    			    $('#LOAN_DTLS_checkBox').attr('disabled',true);
			    				$('#TD_DTLS_checkBox').attr('disabled',true);
			    				$('#CHQ_DTLS_checkBox').attr('disabled',true);
			    				$('#SI_DTLS_checkBox').attr('disabled',true);
			    				$('#DLY_TXN_DTLS_checkBox').attr('disabled',true);
			    				$('#MTY_TXN_DTLS_checkBox').attr('disabled',true);
			    			} */

				   $('#selectAll').attr('disabled',false);
				   document.getElementById('back').style.display ="block";
					document.getElementById('n').style.display ="none";
					document.getElementById('q').style.display ="none";
					  document.getElementById('S').style.display ="block";
				  document.getElementById('Accountnumber').style.display = "none";
				  document.getElementById('lov').style.display = "block";
				  document.getElementById('lan').style.display = "block";
				  /* document.getElementById('charge_class').readOnly = true; */
					$('#allTextBox').find('input, textarea').attr('disabled',false);
					document.getElementById("lang_code").required=true;
				    document.getElementById('qy').style.display ="none";
				    $("#RECORD_STAT").attr('disabled',true);
				    document.getElementById("SMS_CR_LIMIT").disabled=true;
					  document.getElementById("SMS_DR_LIMIT").disabled=true;
					  document.getElementById("EMAIL_CR_LIMIT").disabled=true;
					  document.getElementById("EMAIL_DR_LIMIT").disabled=true;






					$("#Accountnumber").click(function(){

						var idsAll=0;

				    		var num=document.getElementById('Customer_Number').value;

				    		   $.get('Accountnumber_fetchadd', {
				    			   id:num,
				    			   from:"new"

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

				    					  var new_row = "<tr><td><input class='account_num'  name='' type='text'  value='"+data.ACCOUNT_NUMBER+"' id='account"+idsAll+"' style='width:100%;' readonly></td><td><input name='' type='text' value='"+data.ACCOUNT_CURRENCY+"' id='cc"+idsAll+"' readonly class='ccy' style='width:100%;'/>  </td><td ><input name='' type='text'  value='"+data.BRANCH_CODE+"' id='branch4"+idsAll+"' class='branch' style='width:100%;' readonly/></td><input name='' type='hidden'  value='"+data.LANG_CODE+"' id='langcode4"+idsAll+"' class='langcode' style='width:100%;' readonly/></td></tr>";
				    	           $("#nethu1").append(new_row);


				    		    	   });
				    		       });

				    		$("#backhidden1").fadeTo(200, 1);
				    		document.getElementById('abcd').style.display = "block";
				    		$("html").addClass("htmlcss");

				        });



					$('#Search_button').click(function(){

			    		var num=document.getElementById('Src_Cust_Num').value;
			    		var num1=document.getElementById('Src_Cust_Name').value;

			    		   $.get('Searchcustadd', {
			    			   searcht:num,
			    			   searcht1:num1,
			    			   from:"new"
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



					$('#DORMANCY_checkBox').attr('disabled',true);
				    $('#BRD_checkBox').attr('disabled',true);
				    $('#LOAN_DTLS_checkBox').attr('disabled',true);
					$('#TD_DTLS_checkBox').attr('disabled',true);
					$('#CHQ_DTLS_checkBox').attr('disabled',true);
					$('#SI_DTLS_checkBox').attr('disabled',true);
					$('#DLY_TXN_DTLS_checkBox').attr('disabled',true);
					$('#MTY_TXN_DTLS_checkBox').attr('disabled',true);




			  });

			  $("#lov").click(function(){


		    	document.getElementById('Src_Cust_Num').value="";
		    	document.getElementById('Src_Cust_Name').value="";
		    	 var num1=document.getElementById('query').value;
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
							/* var val4 = $(this).closest('tr').find('.chargeclass').val(); */
							var val5 = $(this).closest('tr').find('.langcode').val();
							document.getElementById("accnofrmlov").value=val;
							var query = document.getElementById("query").value;

							if(query == '')
								{
								//alert(val5);
							if(val5 != 'undefined')
							{
						document.getElementById("lang_code").value=val5;
							}
						/* 	if(val4 != 'undefined')
							{
						document.getElementById("charge_class").value=val4;
							}
						else{
							document.getElementById("charge_class").value = "";
						    } */
							 document.getElementById("Account_Currency").value=val1;
							 document.getElementById("Branch_Code").value=val2;
							 document.getElementById("accounttype").value=val3;
								}
							 document.getElementById("Account_Number").value=val;



							$("#backhidden1").fadeOut(200);
							document.getElementById('abcd').style.display = "none";
							 $("html").removeClass("htmlcss");


							});

		        		  $('#nethu1').on( 'click', '.ccy', function ( user ) {

							var val = $(this).closest('tr').find('.account_num').val();
							var val1 = $(this).closest('tr').find('.ccy').val();
							var val2 = $(this).closest('tr').find('.branch').val();
							var val3 = $(this).closest('tr').find('.accountclass').val();
							/* var val4 = $(this).closest('tr').find('.chargeclass').val(); */
							var val5 = $(this).closest('tr').find('.langcode').val();
							document.getElementById("accnofrmlov").value=val;
							var query = document.getElementById("query").value;
							if(query == '')
								{
							if(val5 != 'undefined')
							{
						document.getElementById("lang_code").value=val5;
							}
							/* if(val4 != 'undefined')
							{
						document.getElementById("charge_class").value=val4;
							}
						else{
							document.getElementById("charge_class").value = "";
						    } */
							document.getElementById("Account_Currency").value=val1;
							 document.getElementById("Branch_Code").value=val2;
							 document.getElementById("accounttype").value=val3;
								}
							 document.getElementById("Account_Number").value=val;





							$("#backhidden1").fadeOut(200);
							document.getElementById('abcd').style.display = "none";
							 $("html").removeClass("htmlcss");


							});


		        		  $('#nethu1').on( 'click', '.branch', function ( user ) {

							var val = $(this).closest('tr').find('.account_num').val();
							var val1 = $(this).closest('tr').find('.ccy').val();
							var val2 = $(this).closest('tr').find('.branch').val();
							var val3 = $(this).closest('tr').find('.accountclass').val();
							/* var val4 = $(this).closest('tr').find('.chargeclass').val(); */
							var val5 = $(this).closest('tr').find('.langcode').val();
							document.getElementById("accnofrmlov").value=val;
							var query = document.getElementById("query").value;
							if(query == '')
								{
							if(val5 != 'undefined')
							{
						document.getElementById("lang_code").value=val5;
							}
						/* 	if(val4 != 'undefined')
							{
						document.getElementById("charge_class").value=val4;
							}
						else{
							document.getElementById("charge_class").value = "";
						    } */

							 document.getElementById("Account_Currency").value=val1;
							 document.getElementById("Branch_Code").value=val2;
							 document.getElementById("accounttype").value=val3;
								}
							 document.getElementById("Account_Number").value=val;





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




    });


	

	 function MakerEither()
	 {
		 document.getElementById('error').innerHTML ="";
/* 	  var propertyname=document.getElementById("Customer_Number").value ; */
	  var propertyname1=document.getElementById("Account_Number").value ;
	  var Mobile_no_1=document.getElementById("Mobile_no_1").value ;
	  var email_id_1=document.getElementById("email_id_1").value ;
	  if(Mobile_no_1 != '' || email_id_1 != '')
	  {
	    if (propertyname1!='') {
	    	 
	 		    $.post('customernameadd.web', {
	 		    	accname : propertyname1,
	 		    	mobile_num : Mobile_no_1,
	 		    	Email_id : email_id_1

						}, function(response) {
	 		    	if(response!=0){

	 		   	window.location="customer_list_Editadd?"+response;

	 		    	}
	 		    	else{
	 		    		/* alert("No data available"); */
	 		    		
	 		    		document.getElementById('error').innerHTML = "No data available";
	 		    	}

	});
	 }
	    else
 	{
	    	alert("Field Account number is mandatory");
	    	}
	  }
	    else{
			  alert("Field Mobile number or Email is mandatory");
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
/* 	function myFunction1() {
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
	function AccnoAllFiledsPopluate()
	{
		var Account_Number =  document.getElementById('Account_Number').value;
		var from = document.getElementById('query').value;
		var accnofrmlov= document.getElementById("accnofrmlov").value;
		/* alert(from+".."); */
		if(from == '')
			{
			if(accnofrmlov == '')
				{
	    		   $.get('AllFiledsPopluate', {
	    			    accno:Account_Number
	    	       }, function(response) {
	    	    	   if(response=="No data available")
	    	    		   {

	    	    		   }
	    		           response.forEach(function(data) {
	    		    	   document.getElementById('Customer_Number').value =   data.CUSTOMER_NUMBER;
	    		    	   document.getElementById('Customer_Name').value =   data.CUSTOMER_FULL_NAME;
	    		    	   document.getElementById('Account_Currency').value =   data.ACCOUNT_CURRENCY;
	    		    	   document.getElementById('lang_code').value =   data.LANG_CODE;
	    		    	  /*  if(data.CHARGE_CLASS != undefined)
	    		    		   {
	    		    	   document.getElementById('charge_class').value =   data.CHARGE_CLASS;
	    		    		   }
	    		    	   else{
	    		    		   document.getElementById('charge_class').value =  "";
	    		    	   } */
	    		    	   document.getElementById('Branch_Code').value =   data.BRANCH_CODE;

	    				});

	    		       });
				}
			}
	}



 	function Profilesave()
 	{
 		var sms_CR = document.getElementById("sms_CR");
 		 var sms_DR = document.getElementById("sms_DR");
 		 var EMAIL_CR = document.getElementById("EMAIL_CR");
 		 var EMAIL_DR = document.getElementById("EMAIL_DR");
 		/*  var PUSH_CR = document.getElementById("PUSH_CR");
 		 var PUSH_DR = document.getElementById("PUSH_DR"); */

 		 //alert(sms_CR.checked);
 			  if (sms_CR.checked == true){

 				  var SMS_CR_LIMIT = document.getElementById("SMS_CR_LIMIT").value;
 				  //alert(SMS_CR_LIMIT);
 			 if(SMS_CR_LIMIT == '')
 				 {
 				 document.getElementById("SMS_CR_LIMIT").required = true;
 				 }
 			 }
 			  else{
 					 document.getElementById("SMS_CR_LIMIT").required = false;
 				 }
 			  if (sms_DR.checked == true){
 				  var SMS_DR_LIMIT = document.getElementById("SMS_DR_LIMIT").value;
 			 if(SMS_DR_LIMIT == '')
 				 {
 				// alert("yyyyyyyyy");
 				 document.getElementById("SMS_DR_LIMIT").required = true;
 				 }
 			}
 			  else{
 				  //alert("sssssssssss");
 					 document.getElementById("SMS_DR_LIMIT").required = false;
 				 }
 			  if (EMAIL_CR.checked == true){
 				  var EMAIL_CR_LIMIT = document.getElementById("EMAIL_CR_LIMIT").value;
 			 if(EMAIL_CR_LIMIT == '')
 				 {
 				 document.getElementById("EMAIL_CR_LIMIT").required = true;
 				 }
 			  }
 			  else{
 					 document.getElementById("EMAIL_CR_LIMIT").required = false;
 				 }
 			  if (EMAIL_DR.checked == true){
 				  var EMAIL_DR_LIMIT = document.getElementById("EMAIL_DR_LIMIT").value;
 			 if(EMAIL_DR_LIMIT == '')
 				 {
 				 document.getElementById("EMAIL_DR_LIMIT").required = true;
 				 }
 			 }
 			  else{
 					 document.getElementById("EMAIL_DR_LIMIT").required = false;
 				 }

 		var availMobprofile = document.getElementById('availMobprofile').value;
 		var availEmailprofile = document.getElementById('availEmailprofile').value;
 		var mobno = document.getElementById("Mobile_no_1").value;
 		var email = document.getElementById("email_id_1").value;
 		//alert(availMobprofile);
 		if(mobno == '' && email == '')
		{
		alert("Field Email or Mobile number is mandatory");

	return false;
		}
 		if(availMobprofile != '' && availEmailprofile != '')
 			{
 			alert("Fields Email and Mobile number already exists");
 			/* document.getElementById('availMobprofile').value = "";
 			document.getElementById('availEmailprofile').value = ""; */
 			return false;
 			}
 		else if(availMobprofile == '' && availEmailprofile != '')
			{
 			alert("Field Email already exists");
 			/* document.getElementById('availEmailprofile').value = ""; */
 			return false;
			}
 		else if(availMobprofile != '' && availEmailprofile == '')
			{
 			alert("Field Mobile number already exists");
 			/* document.getElementById('availMobprofile').value = ""; */
 			return false;
			}
 		/* else{

			
	    		return true;
 		} */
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
								
								<form  method="POST"  name="validatiom" action="customermaintenanceSaveadd">	
								
								 <div class="row">
					
								 <button type="button"  id="back"   name="back"  class="btn btn-primary"  style="margin-left:10px;">Cancel</button>

  <button type="button"  id="n"  name="action"  class="btn btn-primary" style="margin-left:10px;">New</button>

 <button type="button"  id="q"  name="action" class="btn btn-primary" style="margin-left:10px;" >Enter Query</button>

 <input type="submit"  id="S"    name="action" class="btn btn-primary" value="Save" onclick="return Profilesave();" style="margin-left:10px;" />


   <input type="button"  id="qy"  onclick="return MakerEither();"   name="action" class="btn btn-primary" value="Execute Query"  style="margin-left:10px;"/>


  <label style="color:green;padding-top:7px;" class="control-label" id="sl">&nbsp;${save}</label>
  <label style="color:red;padding-top:7px;" class="control-label" id = "error">&nbsp;${error}</label>

 </div>
						
									 		<br>
									<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Customer Number</label><label style="color: red;padding-left:10px;">*</label>
											
											<input type="number" class="form-control"  name="Customer_Number"  id="Customer_Number"  value="${cust_num}"  required="required"  onkeyup="myFunction()" onkeypress="return event.charCode >= 48 && event.charCode <= 57"/>
											
				                     	</div>				
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" >
                                  <img onclick="div_show()" src="images/Lov.gif" class="img-rounded" alt="Cinque Terre" width="22px" id="lov" style="display:inline-block;padding-top:30px;margin-left:-20px;">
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
											
											<label class="form-label">Record Status</label>
											 <select class="form-control" name="record_stat" id="RECORD_STAT">
                                            <option value="O" >Open</option>
                                            <!-- <option value="C" selected>Close</option> -->

                                             </select>
                                            
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
                                         
                                         </div>
										
																				
										</div>
										
										<div class="row">
										
										 <div class="col-sm-3 col-xs-12">
										<div class="form-group">
										<label class="form-label">Account Number</label><label style="color: red;padding-left:10px;">*</label>
											<input type="number" class="form-control"  name="Account_Number"  id="Account_Number"  value="${account_num}"  onblur="AccnoAllFiledsPopluate()"  required="required" onkeypress="return event.charCode >= 48 && event.charCode <= 57"/>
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
										 <select class="form-control" name=customer_category id="Customer_Category" required>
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
											
											 <input type="text" class="form-control"  name="lang_code"  id="lang_code" value="${lang}" onkeyup="myFunction2()">
											  
											
										</div>
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
										<img onclick="div_show1()" src="images/Lov.gif" class="img-rounded" width="22px" alt="Cinque Terre" id="lan" style="padding-top:30px;margin-left:-20px;">
										</div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Email Id</label>
											
											 <input type="text" class="form-control"  name="email_id"  id="email_id_1" value="${email1}" onkeyup="this.value = this.value.toLowerCase();" onblur="emailvalidation()" >
											  
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
										</div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Mobile No</label>
											
											<input type="text" class="form-control" maxlength="15" onkeypress="return event.charCode >= 48 && event.charCode <= 57" name="mobile_no"  id="Mobile_no_1" placeholder=""  value="${mobile_num1}">
											  
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
										</div>
										
										
										</div>
										
										<div class="row">
										
                                         <div class="col-sm-3 col-xs-12">
										<div class="form-group">
											
											<label class="form-label">Branch</label>
											<input type="text" class="form-control"  name="branch_code"  id="Branch_Code" value="${branch}" readonly>
											  
											
										</div>
										</div>
										<div class="col-sm-1 col-xs-2 LoVicon" style="">
										</div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
										</div>
										</div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
										</div>
										</div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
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
								
								<label style="margin-left:15px;" class="control-label checkbox-inline"><input type="checkbox" id="CHQ_DTLS_checkBox" name="cheque" style="margin-right:5px;" >Cheque Returns</label>
								
								<label style="margin-left:15px;" class="control-label checkbox-inline"><input type="checkbox" id="SI_DTLS_checkBox" name="standing_inst" style="margin-right:5px;" >Standing Instruction</label>
                               
                                <label style="margin-left:15px;" class="control-label checkbox-inline"><input type="checkbox" id="DLY_TXN_DTLS_checkBox" name="daily_statement" style="margin-right:5px;">Daily Statement</label>
                              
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
<input type="number" class="form-control" step="any"  id="SMS_CR_LIMIT" name="sms_cr_limit"  value="" onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode == 46'>
    </div>
   </div>
    <div class="row form-group"  >
         <label class="control-label col-sm-4" >Debit</label>

    <input type="checkbox" class="col-sm-1 checkbox-inline" id="sms_DR" name="sms_dr" style ="margin-left:5px;margin-top:10px;">
        </div>

        <div class="row form-group">
   <label class=" control-label col-sm-4 col-xs-12" >Debit Limit</label>
<div class="col-sm-6 col-xs-12">
<input type="number" class="form-control" step="any" id="SMS_DR_LIMIT" name="sms_dr_limit"  onkeypress='return (event.charCode >= 48 && event.charCode <= 57) || event.charCode == 46' value="">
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
   <button type="button"  id="close" onclick="div_close()"  name="action" class="btn btn-primary"  value="close" style="background-color:#3177b4;float:right;"><i class="fa fa-times" ></i></button> 
   <div class="row" style="padding-left:30px;">
   <div class="col-xs-12">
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

<div class="col-sm-1 col-xs-2 LoVicon" style="">
</div>

<div class="col-xs-12">
<div class="col-xs-6">

<div class="form-group" style="text-align:left;margin-bottom: 2px;">
<label class="col-xs-10">Customer Name</label>
</div>
<div class="form-group" style="margin-bottom: 2px;" >
<div class="col-xs-10">
<input type="text" id="Src_Cust_Name" name="Src_Cust_Name"  onkeyup="this.value = this.value.toUpperCase();"  class="form-control" />
	</div>
	
	</div>
	
	</div>
	<div class="col-xs-6">
   <div class="form-group"  style="margin-bottom: 15px;">
     <div class="col-xs-4" style="padding-top:15px;text-align:center;">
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
					  <tr style="background-color: #3177b4; color: #ffffff;text-align: center;">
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
  <button type="button"  id="close" onclick="div_close1()"  name="action" class="btn btn-primary"  value="close" style="background-color:#3177b4;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button>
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
    
    
 <!--   <div id = "backhidden4">
  <div id="abc1">
 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close4()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button> </div>
<div style="background-color:white;">
<div class="wrap">
  <div id="chgclsvals">
    <table class="messages" class="head" width="100%"  class=" table table-bordered table-responsive" cellspacing="0" border=2>

						<thead>
					  <tr style="background-color: #3177b4; color: #ffffff;text-align: center;">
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
  </div> -->
  
  
  
 <div id = "backhidden2">
  <div id="abcde">

 <div style="background-color:#3177b4;"> <button type="button"  id="close" onclick="div_close2()"  name="action" class="btn btn-primary"  value="close" style="background-color:#3177b4;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button> </div>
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
                      <input type="hidden" id="accnofrmlov" name="accnofrmlov" value="" />

               <input type="hidden" id="alert" name="alert"  value="${alert}">

                 <input type="hidden" id="accounttype" name="accounttype">

                <input type="hidden" id="Customer_Number" name="Customer_Number"  value="${cust_num}">
                 <input type="hidden" id="Account_Number" name="Account_Number"  value="${account_num}">
               <input type="hidden" id="availMobprofile" name="availMobprofile"  >
               <input type="hidden" id="availEmailprofile" name="availEmailprofile"  >

  <input type="hidden" class="form-control" id="view" value="${view1}" name="view">
	     <input type="hidden" class="form-control" id="create" value="${create}" name="create">
   										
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