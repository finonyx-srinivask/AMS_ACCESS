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
		 var p=document.getElementById("create").value;	 
		  if(p!=''){
			   
			   $("#n").show();  
			    
			   
		   }else{
			   $("#n").hide(); 
			  
		   }
		  
		 document.getElementById('qy').style.display ="none";
		   document.getElementById('back').style.display ="block";
		   
		$('#Search5').click(function(){
		var num=document.getElementById('code5').value;	
		var num1=document.getElementById('type').value;	
		var des=document.getElementById('description5').value;	
		
		//  alert(des);
		  
		   $.get('Searcht1', {      
			   searcht:num,
			   searcht1:num1,
			   description:des 
			  
	       }, function(response) {
	    	   var select = $('#operations');
	    	   select.find('td').remove();
	    	  if(response=="")
	    	   {
	    		 
	    		   document.getElementById('mapped5').value ="No Data Available";
	    		
		    	   document.getElementById('ajax').style.display ="none";
		    	   document.getElementById('ajaxerror').style.display ="block";
	    	   } 
	    	  
	    	
		       response.forEach(function(data) {
		    	   
		    	   document.getElementById('ajaxerror').style.display ="none";
		    	   document.getElementById('ajax').style.display ="block";
		    	 
		    	   var new_row=
					   "<table><tr><td style='width:25%;'><input class='operation_id'  name='' style='padding-left:5px;width:100%;' type='text'  value='"+data.oper_Id+"' id='OPER_ID' readonly></td><td style='width='75%;'><input name='' type='text' value='"+data.descr+"' id='DESCR' readonly class='description' style='padding-left:5px;width:100%;'/></td></tr></table>";
				
					$("#operations").append(new_row);
					
		    	   });
		       });
		
		 });
	
 var return_back=document.getElementById("fetch").value;
		 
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
						
						$("#file_Name").attr('disabled',true);
					   
						 document.getElementById('lov').style.display = "none";
					
						 document.getElementById('operation1').style.display = "none";
					   
		 } 
		 else  if(return_back==comp_val1){
			
			 document.getElementById('qy').style.display ="none";
			   document.getElementById('back').style.display ="block";
			  // document.getElementById('modify').style.display ="none";
			 //  document.getElementById('authorize').style.display ="none";
			 document.getElementById('copy').style.display ="none";
			 document.getElementById('gridd').style.display ="none";
			// document.getElementById('okd').style.display = "none";
			//   document.getElementById('okdelete').style.display = "none";
			   document.getElementById('S').style.display ="block";
				$("#record_Stat").attr('disabled',true);
				 document.getElementById('lov').style.display = "block";
				 document.getElementById('lan').style.display = "block";
				 document.getElementById('operation1').style.display = "block";
				 document.getElementById('q').style.display ="none";
				 document.getElementById('n').style.display ="none";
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
				$("#email_Message").attr('disabled',true);
				$("#APP_Message").attr('disabled',true);
				$("#APP_DTLS").attr('disabled',true);
				//APP_DTLS
				
				 
				 document.getElementById('lov').style.display = "none";
				 document.getElementById('lan').style.display = "none";
				 document.getElementById('operation1').style.display = "none";
				 
			 }
		$("#n").click(function(){
			
			 document.getElementById("sl").innerHTML = "";

			 $("#textarea_feedback").show();
			$("#APP_DTLS").attr('disabled',false);
						$('#allTextBox').find('input, textarea').attr('disabled',false);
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
							 document.getElementById('lov').style.display = "block";
							 document.getElementById('lan').style.display = "none";
							 document.getElementById('operation1').style.display = "none";
								$("#Sms_Message").attr('disabled',false);
								$("#APP_Message").attr('disabled',false);
								  document.getElementById("Sms_Message").required = true;
								  document.getElementById("APP_Message").required = true;
								  $("#email_Message").attr('disabled',false);
								  document.getElementById("email_Message").required = true;
								  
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
					 $("#lan").click(function(){
						 
						 var num=document.getElementById('tbl_Id').value;
						  var num1=document.getElementById('operation').value;
						  var fetch=document.getElementById('ajaxdiff').value;
						 $.get('delete7', { 
							
						  id:num,
		    			   id1:num1,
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
			    		    	   
			    				   var new_row=
			    					
			    				  
			    					"<table><tr><td style='width:25%;'><input class='language'  name='' type='text'  value='"+data.LANG_CODE+"' style='padding-left:5px;width:100%;' readonly></td><td style='width:75%;'><input class='language1'  name='' type='text'  value='"+data.LANG_NAME+"' style='padding-left:5px;width:100%;' readonly></td></td></tr></table>";
			    					
			    					$("#nethu3").append(new_row);
			    				 
			    					
			    		    	   });
			    		       });
						 
					 }); 
				  $("#q").click(function(){
					  
					  document.getElementById("sl").innerHTML = "";
					  
					  document.getElementById('ajaxdiff').value = "ajax";
					  
						$('#allTextBox').find('input, textarea').attr('disabled',false);
						  document.getElementById('qy').style.display ="block";
						   document.getElementById('back').style.display ="block";
						  // document.getElementById('modify').style.display ="none";
						//   document.getElementById('authorize').style.display ="none";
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
									 $("#sms_subject").attr('disabled',true);
										$("#app_subject").attr('disabled',true);
										 $("#email_subject").attr('disabled',true);
									$("#file_Name").attr('disabled',true);
									
									 $("#lov").click(function(){
							  			 
										
										document.getElementById("operation").value="";
										document.getElementById("lang_Code").value="";
										document.getElementById('lan').style.display = "none";
							  			 
								  		  $.get('delete6', {
							    			 
							    	       }, function(response) {
							    	    	   var select = $('#nethu2');
							    	    	   select.find('td').remove();
							    	    	
							    		       response.forEach(function(data) {
							    		    	
							    		    	   
							    		    	   document.getElementById('load').style.display = "none";
							    		    	   document.getElementById('delay').style.display = "block";
							    		    	   
							    				   var new_row=
							    					
							    				  
							    					"<table><tr><td style='width:25%;'><input class='table_id'  name='' type='text'  value='"+data.TBL_ID+"' style='padding-left:5px;width:100%;' readonly></td><td style='width:75%;'><input class='des'  name='' type='text'  value='"+data.DESCRIPTION+"' style='padding-left:5px;width:100%;' readonly></td><input class='type1'  name='' type='hidden'  value='"+data.TYPE+"' style='padding-left:5px;width:100%;' readonly></td></tr></table>";
							    					
							    					$("#nethu2").append(new_row);
							    				 
							    					
							    		    	   });
							    		       });
								  		 
								  	  });
									 $('#nethu2').on( 'click', '.table_id', function ( user ) {
										  
										  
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
									  
									 
										  $('#nethu2').on( 'click', '.des', function ( user ) {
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
				$('.table_id').click(function(e){
						
					
	 document.getElementById("operation").value="";
	 document.getElementById("lang_Code").value="";
	 document.getElementById('lan').style.display = "none";
						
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
						
		  document.getElementById("operation").value="";
		  document.getElementById("lang_Code").value="";
		  document.getElementById('lan').style.display = "none";
						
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
					  
					  
					document.getElementById("lang_Code").value="";
					document.getElementById('lan').style.display = "block";
					  
					  document.getElementById('code5').value="";
					  document.getElementById('description5').value="";
					  
					  var num=document.getElementById('tbl_Id').value;
					  var num1=document.getElementById('ajaxdiff').value;
					 // alert(num);
					  
		    		   $.get('operation', {
		    			   id:num,
		    			   id1:num1
		    			   
		    	       }, function(response) {
		    	    	   
		    	    	   var select = $('#operations');
		    	    	   select.find('td').remove();
		    	    	   if(response=="")
		    	    	   {
		    	    		 
		    	    		   document.getElementById('mapped5').value ="No Data Available";
		    	    		 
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
						});
				  
				
					  var copy_DB=$('#copy_DB').val();
					  var a2 = document.getElementById("cr").value;
					 
					  if(copy_DB=='copy'){
						 
									 $('#allTextBox').find('input, textarea').attr('disabled',false);
									 $("#record_Stat").attr('disabled',true);
									 document.getElementById('lov').style.display = "block";
									 document.getElementById('lan').style.display = "block";
									 document.getElementById('operation1').style.display = "block";
									 $("#email_Message").attr('disabled',false);
									 $("#APP_Message").attr('disabled',false);
									 $("#APP_DTLS").attr('disabled',false);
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
	});  

$(function() {		
	
	 $('form').submit(function(e) {
		 
		 $("#loaderHidden").fadeTo(200, 1); 
   		document.getElementById('loader').style.display = "block";
		 
		 
	 });
	 
	 
	 
	 
});


	 function MakerEither()
	 {
	  
	  var tbl_Id=document.getElementById("tbl_Id").value ;
	  var operation=document.getElementById("operation").value ;
	  var lang_Code=document.getElementById("lang_Code").value ;
	  //alert(userids);
	  if(tbl_Id=='' ){
		  alert("Message group is mandatory");
		  return false;
	  }
	  if(operation=='' ){
		  alert("Event is mandatory");
		  return false;
	  }
	  if(lang_Code=='' ){
		  alert("Language is mandatory");
		  return false;
	  }
	    if (tbl_Id!='' ) {
	 	
	  
	 		  // alert(maker_group);
	 		  // alert(transaction);
	 	
	 		    $.post('messagedetails.web', {
	 		    	tbl_Id : tbl_Id,
	 		    	operation : operation,
	 		    	lang_Code : lang_Code
						}, function(response) {
	 		    	if(response!=0){
	 		    	//	alert(response);
	 		 	window.location="messagesummaryfetch?id="+response;
	 		 	$("#loaderHidden").fadeTo(200, 1); 
	    		document.getElementById('loader').style.display = "block";
	 		    	}else{
	 		    		alert("Failed to fetch");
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
</script>

<style>	

table tr th {
padding: 15px;
font-size: 0.85em;
    color: #ffffff;
    text-align:center;
    line-height: 1.42857143;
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

</head>
<body>
<div id="wrapper">
     <!-- Navigation -->
           <jsp:include page="/WEB-INF/pages/head.jsp"/>
             <!-- Navigation -->
        <div id="page-wrapper">
        <%--  <div class = "container-fluid">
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
		<form  method="POST" action="messagemaintenanceSave" class="form-horizontal" onsubmit="return validation();">
   <nav class="navbar-static-top screenhead"  >
     <br>
 <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Message Details</h3>

     <%--  <h4 style="color:green;" >${save}</h4> --%>
  <div class="row">
  <div class="btn-group col-sm-12">
  
  <button type="button"  id="back"  onclick="location.href='back'"    name="back" class="btn btn-primary"  style="border-radius:5px;">Cancel</button>
  
<button type="button"  id="n"  name="action"  class="btn btn-primary" style="border-radius:5px;">New</button>
<button type="button"  id="q"  name="action" class="btn btn-primary" style="margin-left:5px;border-radius:5px;" >Enter Query</button>
<input type="submit"  id="S"  onsubmit="greeter()"  name="action" class="btn btn-primary" value="Save" style="margin-left:5px;border-radius:5px;"  /> 
<input type="button"  id="qy"    name="action" class="btn btn-primary" value="Execute Query" onclick="return MakerEither();" style="margin-left:5px;border-radius:5px;" />
<button type="button"  id="copy"   name="action" class="btn btn-primary"  style="margin-left:5px;border-radius:5px;" >Copy</button>
  <label style="color:green;padding-top:7px;font-size:16px;" class="control-label" id="sl">&nbsp;${save}</label>
 		
 		
 	  
    </div>

    </div>    
</nav> 
 <br><br><br>
<br><br> <br> 
 <div class="TopSpace">
 <div id ="loaderHidden">
<div id ="loader" class="spinner">
  <div class="bounce1"></div>
  <div class="bounce2"></div>
  <div class="bounce3"></div>
</div>
</div>

 <div id="allTextBox" >
 
 <div class="form-group">
  <label class=" control-label col-sm-2 col-xs-12">Message Group<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-3 col-xs-10">
<input type="text" class="form-control"  name="tbl_Id"  id="tbl_Id"  value="${tab_id}"  required onkeyup="myFunction()">
  </div> 
<div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;">
<img onclick="div_show()" src="images/LOV.png" width="22px;" class="img-rounded" alt="Cinque Terre"  id="lov" style="padding-top:5px;"> 
   </div>
  

   <label class=" control-label col-sm-2 col-xs-12" >Description</label>
<div class="col-sm-3 col-xs-10">
<input type="text" class="form-control"  name="description"  id="description" value="${des}" required onkeyup="myFunction3()"> 
    </div> 
   
</div>

<div class="form-group">
  <label class=" control-label col-sm-2 col-xs-12">Event<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-3 col-xs-10">
<input type="text" class="form-control"  name="operation"  id="operation"  value="${operation}" required onkeyup="myFunction1()"> 
</div>
<div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;">
<img onclick="div_show3()" src="images/LOV.png" width="22px" class="img-rounded" alt="Cinque Terre"  id="operation1" style="padding-top:5px;">
 </div> 

   <label class=" control-label col-sm-2 col-xs-12">Language<label style="color: red;padding-left:10px;">*</label></label>

<div class="col-sm-3 col-xs-10">
<input type="text" class="form-control"  name="lang_Code"  id="lang_Code" value="${lang}" required onkeyup="myFunction2()"> 
    </div> 
    <div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;">
   <img onclick="div_show1()" src="images/LOV.png" width="22px" class="img-rounded" alt="Cinque Terre"  id="lan" style="padding-top:5px;">
    </div>
    
</div> 

<div class="form-group" >
     
       <label class="control-label col-sm-2 col-xs-12" for="maturity_date">File Name</label>
       <div class="col-sm-3 col-xs-10">

     <input type="text" class="form-control"  name="file_Name"  id="file_Name" value="${file}"> 
     </div>
<div class="col-sm-1 col-xs-2" style="margin-left:-25px;">
 
   </div>
 <c:choose>
    <c:when test="${status=='C'}">
 
  <label class=" control-label col-sm-2 col-xs-12" >Record Status </label>

    <div class="col-sm-3 col-xs-10">
  <select class="form-control" name="record_Stat" id="record_Stat">
  <option value="O" >Open</option>
<option value="C" selected>Close</option>

</select>

    
 </div>
        <br />
    </c:when>
      <c:when test="${status=='O'}">
     
  <label class=" control-label col-sm-2 col-xs-12" >Record Status </label>

    <div class="col-sm-3 col-xs-10">
  <select class="form-control" name="record_Stat" id="record_Stat">
  <option value="O" selected >Open</option>
<option value="C" >Close</option>

</select>

    
 </div>
        <br />
    </c:when>    
    <c:otherwise>
  
  <label class=" control-label col-sm-2 col-xs-12">Record Status</label>

    <div class="col-sm-3 col-xs-10" >
  <select class="form-control" name="record_Stat" id="record_Stat">
  <option value="O" selected >Open</option>
<option value="C" >Close</option>

</select>

    
 </div>
        <br />
    </c:otherwise>
</c:choose> 
    </div>
    <div class="form-group">
  <label class=" control-label col-sm-2 col-xs-12">SMS Subject<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-3 col-xs-10">
<input type="text" class="form-control"  name="sms_subject"  id="sms_subject"  maxlength="6"  value="${sms_subject}" required  > 
</div>
<div class="col-sm-1 col-xs-2" style="margin-left:-25px;">
 
 </div> 

   <label class=" control-label col-sm-2 col-xs-12" >Email Subject<label style="color: red;padding-left:10px;">*</label></label>

<div class="col-sm-3 col-xs-10">
<input type="text" class="form-control"  name="email_subject"  id=email_subject   maxlength="30" value="${email_subject}" required > 
    </div> 
    <div class="col-sm-1 col-xs-2"  style="margin-left:-25px;">
 
    </div>
    
</div> 
    <div class="form-group" >

       <label class="control-label col-sm-2 col-xs-12" for="maturity_date">SMS Message<label style="color: red;padding-left:10px;">*</label></label>
       <div class="col-sm-3 col-xs-10">
     <textarea   type="text" class="form-control"  id="Sms_Message" name="Sms_Message" >${message}</textarea>
     </div>
      <label id="Sms_Message_textarea_feedback" class=" col-sm-1 col-md-1 col-xs-2 " style="margin-left:-25px;"></label>
    <!--  <div class="col-sm-1 col-xs-2" style="margin-left:-25px;">
 </div>  -->
     <label class="control-label col-sm-2 col-xs-12" for="maturity_date">Email Message<label style="color: red;padding-left:10px;">*</label></label>
       <div class="col-sm-3 col-xs-10 ">
     <textarea   type="text" class="form-control"  id="email_Message" name="email_Message" maxlength="4000" >${email_Message}</textarea>
    </div> 
    <label id="textarea_feedback" class=" col-sm-1 col-md-1 col-xs-2 " style="margin-left:-25px;"></label>
      </div> 
      
     
      
      <div class="form-group" style="margin-left:0px;" >
						  <c:choose>
       <c:when test="${message==message1 && app_subject==sms_subject}">
					 <label class=" control-label checkbox-inline "  > <input  type="checkbox" id="APP_DTLS" name="APP_DTLS" checked >App Message Same As SMS</label>
								</c:when> 
								<c:otherwise>
							 <label class=" control-label checkbox-inline "><input type="checkbox" id="APP_DTLS" name="APP_DTLS"   >App Message Same As SMS</label>
								</c:otherwise>
								 </c:choose>
						 </div>	
						 	<div class="form-group" >
								
      <label class="control-label col-sm-2 col-xs-12" for="maturity_date">App Subject<label style="color: red;padding-left:10px;">*</label></label>
   <div class="col-sm-3 col-xs-10">
<input type="text" class="form-control"  name="app_subject"  id="app_subject"   maxlength="6" value="${app_subject}" required > 
    </div> 
     </div>
     
						 	<div class="form-group" >
								
      <label class="control-label col-sm-2 col-xs-12" for="maturity_date">App Message<label style="color: red;padding-left:10px;">*</label></label>
     <div class="col-sm-3 col-xs-10">
     <textarea   type="text" class="form-control"  id="APP_Message" name="APP_Message"  >${message1}</textarea>
     </div>
     <label id="APP_Message_textarea_feedback" class=" col-sm-1 col-md-1 col-xs-2 " style="margin-left:-25px;"></label>
     </div>
  
     </div>

<br><br>


 <div id = "backhidden">
  <div id="abcdefghi">
  
 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button> </div>
   <div style="background-color:white;">
<div class="wrap">
    		  <table class="head"  width="100%" class="table  table-bordered table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">		
						
						    	<thead>
					  <tr style="background-color: #2B5979; color: #ffffff;text-align: center;">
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
   
 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close2()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button> </div>
 
 <div style="background-color:white;">
<div class="wrap">

    
						 <table id="language" class="head"  width="100%" class="table  table-bordered table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">
					 
					   	<thead>
					  <tr style="background-color: #2B5979; color: #ffffff;text-align: center;">
						  <th width="25%" style="padding:5px;"><font color='white'>Lang Code</font></th>
						  <th  width="75%" style="padding:5px;"><font color='white'>Lang Description</font></th>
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
 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close3()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;"><i class="fa fa-times" ></i></button> </div>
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
					  <tr style="background-color: #2B5979; color: #ffffff;text-align: center;">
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
 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close4()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;"><i class="fa fa-times" ></i></button> </div>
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
	    			
	    		 	$("a.Message").addClass('active'); 
	    			$("a.MessageDetails").addClass('active'); 
	});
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
	
	
</body>
</html>
