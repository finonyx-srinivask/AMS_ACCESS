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
padding: 15px;
font-size: 0.85em;
    color: #ffffff;
    text-align:center;
    line-height: 1.42857143;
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
	/* width: 100px; */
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
	  		 
	  		 
		  		window.location="customermaintenance";
		  	 });
		 /* $('#selectAll').click(function(e) {
				//alert("hello");
				  var table = $(e.target).closest('table');
				  $('td:first-child input:checkbox', table).prop('checked', this.checked);
				}); */
		$("#Ok").click(function(){
			
			document.getElementById("multi_del").required=true; 
			
    	   	var id_delete=$("#multi_del").val();
    	    
    	    if(id_delete!=''){
    	     
    	   		window.location="customer_screen_Edit_delete?id="+id_delete;  
    	    }
    	    else{
    	    	alert("Select the Version and Mod for deletion");
    	    	return false;
    	    }

    	});
		
		/* $('#Search5').click(function(){
		
			var num=document.getElementById('code5').value;	
			var num1=document.getElementById('description5').value;
	    	
 		   $.get('Search_transactioncode', {      
 			   searcht:num ,
 			   searcht1:num1 
    	       }, function(response) {
    	    	   var select = $('#mapping');
    	    	   select.find('td').remove();
    	    	   if(response=="")
    	    	   {
    	    		
    	    		   document.getElementById('mapped5').value ="No Data Available";
    	    		   document.getElementById('load').style.display ="none";
    		    	   document.getElementById('ajax').style.display ="none";
    		    	   document.getElementById('ajaxerror').style.display ="block";
    	    	   }
    	    	      
    	    	
    		       response.forEach(function(data) {
    		    	   document.getElementById('load').style.display ="none";
    		    	   document.getElementById('ajax').style.display ="block";
    		    	   document.getElementById('FromSearch').value="FromSearch";	
    				 var new_row = "<table><tr><td style='width:25%;'><input class='operation_id'  name='oper' type='text' style='padding-left:5px;width:100%;' value='"+data.oper_Id+"' id='oper' readonly></td><td style='width:75%;'><input name='des' type='text' value='"+data.descr+"'  style='padding-left:5px;width:100%;' id='des' class='description' readonly ></td></tr></table>";
    				
    					$("#mapping").append(new_row);
    					
    		    	   });
    		       });
			
		 });   */
		$('#Search_button').click(function(){
			
			
			
    		var num=document.getElementById('Src_Cust_Num').value;
    		var num1=document.getElementById('Src_Cust_Name').value;	
    	
    		   $.get('Searchcust', {      
    			   searcht:num,
    			   searcht1:num1 
    	       }, function(response) {
    	    	   
    	    	   
    	    	   var select = $('#mapping6');
    	    	   select.find('td').remove();
    	    	   if(response=="")
    	    	   {
    	    		  
    	    		   document.getElementById('mapped9').value ="No Data Available";
    	    		
    		    	   document.getElementById('ajax1').style.display ="none";
    		    	   document.getElementById('ajaxerror1').style.display ="block";
    	    	   }
    	    	      
    	    	
    		       response.forEach(function(data) {
    		    	   
    		    	   document.getElementById('ajax1').style.display ="block";
    		    	   document.getElementById('FromSearch').value="FromSearch";	
    				 var new_row = "<table><tr><td style='width:25%;'><input class='firstName'  name='' type='text' style='padding-left:5px;width:100%;' value='"+data.customer_no+"' id='Customer_Number1' readonly></td><td style='width:75%;'><input name='firstName1' type='text' value='"+data.customer_name1+"'  style='padding-left:5px;width:100%;' id='Customer_Name1' class='firstName1' readonly ></td></tr></table>";
    				
    					$("#mapping6").append(new_row);
    					
    		    	   });
    		       });
    		   
    		  
			
		 });
		
		 document.getElementById('chgcls').style.display = "none";
		 var return_back=document.getElementById("fetch").value;
		 
		 var comp_val="fetch";
		 
		 if(return_back==comp_val){
			 
		
		
			   document.getElementById('back').style.display ="block";
			   var bshow = document.getElementById("bshow").value;
		    	  
	    	   if(bshow=="backvalue"){
	 				 $("#back1").show();
	 				  $("#back").hide();
	 			    }
	    	   else{
	    		   $("#back1").hide();
	    	   }
			  
				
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
			
			    if(p==1){

 	   				
 	   				// $("#copy").show();
 	   			    			 }
			   else
	   			  {
	   			// $("#copy").hide();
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
			
			 $('#previous').click(function(){
				 if(bshow=="backvalue"){
					  window.location="customer_list_Edit?id="+p5+"~0";  
				  }
				 else{
					 window.location="customer_list_Edit?id="+p5;
				 }
			  		
			  		 
			  	 });
			  	 $('#next').click(function(){
			  		 if(bshow=="backvalue"){
						  window.location="customer_list_Edit?id="+p6+"~0";  
					  }
					 else{
						 window.location="customer_list_Edit?id="+p6;
					 }
			   	 });
			  	 $('#latest').click(function(){
			  		 if(bshow=="backvalue"){
						  window.location="customer_list_Edit?id="+p7+"~0";  
					  }
					 else{
						 window.location="customer_list_Edit?id="+p7;
					 }
			   	 });
			   	 $('#initail').click(function(){
			   		 if(bshow=="backvalue"){
						  window.location="customer_list_Edit?id="+p8+"~0";  
					  }
					 else{
						 window.location="customer_list_Edit?id="+p8;
					 }
			    		 
			    	 });
			
			
			 
			   
			   
			   if(document.getElementById("alert").value=="Y")
				   {
			   
				$("input[name='Alert']").prop('checked', true);
				 
		       }
			   if(document.getElementById("bdy").value=="Y")
			   {
		   
			$("input[name='BDY_DTLS']").prop('checked', true);
			
	       }
			   if(document.getElementById("dormancy").value=="Y")
			   {
		   
			$("input[name='DORMANCY']").prop('checked', true);
			
	       }
			   if(document.getElementById("loan").value=="Y")
			   {
		   
			$("input[name='LOAN_DTLS']").prop('checked', true);
			
	       }
			   if(document.getElementById("td").value=="Y")
			   {
		   
			$("input[name='TD_DTLS']").prop('checked', true);
			
	       }
			   if(document.getElementById("checqe").value=="Y")
			   {
		   
			$("input[name='CHQ_DTLS']").prop('checked', true);
			
	       }
			   if(document.getElementById("dly").value=="Y")
			   {
		   
			$("input[name='DLY_TXNS']").prop('checked', true);
			
	       }
			   if(document.getElementById("mty").value=="Y")
			   {
		   
			$("input[name='MONTHLY_STMT']").prop('checked', true);
			
	       }
			   if(document.getElementById("si").value=="Y")
			   {
		   
			$("input[name='SI_DTLS']").prop('checked', true);
			
	       }
			   if(document.getElementById("sms").value=="Y")
			   {
		   
			$("input[name='sms_Alert']").prop('checked', true);
			
	       }
			   if(document.getElementById("email").value=="Y")
			   {
		   
			$("input[name='email_Alert']").prop('checked', true);
			
	       }
			
			   if(document.getElementById("app").value=="Y")
			   {
		   
			$("input[name='app_Alert']").prop('checked', true);
			
	       }
			
			   
			   
		 
		
				document.getElementById('S').style.display ="none"; 
			
				   document.getElementById('lan').style.display = "none";
				   document.getElementById('Accountnumber').style.display = "none";
				  // document.getElementById("newrow").disabled=true; 
				 
				   $('#Alert').attr('disabled',true);
				   $('#BRD_checkBox').attr('disabled',true);
				   $('#DORMANCY_checkBox').attr('disabled',true);
				   $('#LOAN_DTLS_checkBox').attr('disabled',true);
				   $('#TD_DTLS_checkBox').attr('disabled',true);
				   $('#CHQ_DTLS_checkBox').attr('disabled',true);
				   $('#DLY_TXN_DTLS_checkBox').attr('disabled',true);
				   $('#MTY_TXN_DTLS_checkBox').attr('disabled',true);
				   $('#SI_DTLS_checkBox').attr('disabled',true);
				   $('#sms_Alert').attr('disabled',true);
				   $('#email_Alert').attr('disabled',true);
				   $('#app_Alert').attr('disabled',true);
				 //  document.getElementById("selectAll").disabled=true;
				    document.getElementById("Customer_Number").disabled=true; 
				   document.getElementById("Account_Number").disabled=true; 
				    document.getElementById("lang_code").disabled=true; 
					//document.getElementById("deleterow").disabled=true; 
					 document.getElementById("Mobile_no_1").disabled=true; 
					  document.getElementById("email_id_1").disabled=true; 
					  document.getElementById("charge_class").disabled=true; 
				   document.getElementById('lov').style.display = "none";
					$("#RECORD_STAT").attr('disabled',true);
				   var size=document.getElementById("size").value;
				   var map=document.getElementById("map").value;
				
				   if(map=="")
					   {
					   
					   }
				   else
					   {
				 /* var ib=[];
				  
				   ib = map.split("~ ");
				
			
				   var  idsAll_int=1;
				   
				  
					 for(y = 0; y <ib.length; y=y+6)
						 {
					     var idsAll=0;
					 idsAll=idsAll_int;
					    	
				   		
			   
				   		
				    	 var new_row="<tr><td style='width:10%;text-align:center;'><div class=''><div class='col-sm-12' style='padding-top:7px;'><input name='ipaddr' type='checkbox' value='checkbox' class='table_cheakbox' id='chk"+idsAll+"'/></div></div></td><td ><div class='row form-group'><div class='col-sm-10 col-xs-10'><input name='TRANSACTION_CODE' type='text' id='TRANSACTION_CODE"+idsAll+"' class='InnerTable form-control' value='"+ib[y]+"' name='"+"Trans_code_name"+"' required/></div><div class='col-sm-2 col-xs-2 LoVicon' style='margin-left:-25px;'><a style='display:inline-block;padding-top:5px;' class='lov_Data_OFS'  ><img src='images/Lov.gif' width='22px' id="+idsAll+" onclick='GetId(this.id);' ></img></a></div></div></td><td ><div class='row form-group'><div class='col-sm-12'><input name='TRANSACTION_DESCRIPTION' type='text' value='"+ib[y+1]+"' id='TRANSACTION_DESCRIPTION"+idsAll+"' readonly class='InnerTable form-control' required/></div></div></td><td  ><div class='row form-group'><div class='col-sm-12'><input name='MINIMAL_LIMIT_AMOUNT' type='text'  value='"+ib[y+2]+"'id='MINIMAL_LIMIT_AMOUNT"+idsAll+"' class='InnerTable1 form-control' onkeyup="+'"'+"this.value = this.value.replace(/[^0-9]/g,'')"+'"'+" required/></div></div></td><td ><div class='row form-group'><div class='col-sm-12'><input name='MAXIMUM_LIMIT_AMOUNT' type='text' value='"+ib[y+3]+"' id='MAXIMUM_LIMIT_AMOUNT"+idsAll+"' class='InnerTable1 form-control' onkeyup="+'"'+"this.value = this.value.replace(/[^0-9]/g,'')"+'"'+" required/></div></div></td><td style='width:10%;text-align:center;'><div class=''><div class='col-sm-12' style='padding-top:7px;'><input  type='checkbox' name='CREDIT' id='CREDIT"+idsAll+"' class='InnerTable Alert_ChkBox' /></div></div></td><td style='width:10%;text-align:center;'><div class=''><div class='col-sm-12' style='padding-top:7px;'><input type='checkbox' name='DEBIT' id='DEBIT"+idsAll+"' class='InnerTable Alert_ChkBox' /></div></div></td></tr>";
				    	 
				     	$("#dynamic").append(new_row);
				    	 
					  document.getElementById("chk"+idsAll).disabled = true;
				     	
				     	  document.getElementById(idsAll).style.display = "none";
				     	
				     	if(ib[y+4]=="Y")
				     		{
				     	
				     		$("input[id='CREDIT"+idsAll+"']").prop('checked', true);
				     		
				     		
				     	    }
				     
				     	
				     	if(ib[y+5]=="Y")
			     		{
				     	
				     		$("input[id='DEBIT"+idsAll+"']").prop('checked', true);
				     		
			     		}
				     
				     
				     	document.getElementById("TRANSACTION_CODE"+idsAll).disabled=true;
						 document.getElementById(idsAll).disabled=true;
			     	document.getElementById("TRANSACTION_DESCRIPTION"+idsAll).disabled=true;
				     	document.getElementById("MINIMAL_LIMIT_AMOUNT"+idsAll).disabled=true;
				     	document.getElementById("MAXIMUM_LIMIT_AMOUNT"+idsAll).disabled=true;
				     	document.getElementById("CREDIT"+idsAll).disabled=true;
				     	document.getElementById("DEBIT"+idsAll).disabled=true;
				     	 
				     	
				     	 
				      	idsAll_int++;
				     
						 }  */
					 
					   }
					 $('#modify').click(function(){
						 document.getElementById('chgcls').style.display = "block";
						 document.getElementById("lang_code").disabled=false; 
						 
						 
						 if(document.getElementById("sl").value=="")
							 {
							 
							 }
						 else
							 {
							 document.getElementById("sl").innerHTML = ""; 
							 }
						 
						 
						//document.getElementById("selectAll").disabled=false;
						 
						 
						  $('#Alert').attr('disabled',false);
						  if(document.getElementById("alert").value=="Y")
						  {
					  $('#BRD_checkBox').attr('disabled',false);
					   $('#DORMANCY_checkBox').attr('disabled',false);
					   $('#LOAN_DTLS_checkBox').attr('disabled',false);
					   $('#TD_DTLS_checkBox').attr('disabled',false);
					   $('#CHQ_DTLS_checkBox').attr('disabled',false);
					   $('#DLY_TXN_DTLS_checkBox').attr('disabled',false);
					   $('#MTY_TXN_DTLS_checkBox').attr('disabled',false);
					   $('#SI_DTLS_checkBox').attr('disabled',false);
					   $('#sms_Alert').attr('disabled',false);
					   $('#email_Alert').attr('disabled',false);
					   $('#app_Alert').attr('disabled',false);
						  }
						
						
						 document.getElementById('S').style.display ="block";
						  document.getElementById('back').style.display ="block";
						  document.getElementById('modify').style.display ="none";
						// document.getElementById('copy').style.display ="none";
						   document.getElementById('authorize').style.display ="none";
						   document.getElementById("Mobile_no_1").disabled=false; 
							  document.getElementById("email_id_1").disabled=false; 
							  document.getElementById("charge_class").disabled=false;
							  document.getElementById("lang_code").readonly=true; 
							  document.getElementById('lan').style.display = "block";
							  document.getElementById('lov').style.display = "none";
							  document.getElementById('okd').style.display = "none";
							
							//  document.getElementById("newrow").disabled=false; 
								//document.getElementById("deleterow").disabled=false; 
								  document.getElementById('gridd').style.display ="none";
							  var map=document.getElementById("map").value;
								$("#RECORD_STAT").attr('disabled',false);
							  if(map=="")
							   {
							   
							   }
							  else
								  {
								/*  var ib=[];
								  
								   ib = map.split("~ ");
								
							
								   var  idsAll_int=1;
									 for(y = 0; y <ib.length; y=y+6)
										 {
										 var idsAll=0;
										 idsAll=idsAll_int;
										 document.getElementById(idsAll).style.display = "block";
										 document.getElementById("TRANSACTION_CODE"+idsAll).disabled=false;
										 document.getElementById(idsAll).disabled=false;
								     	document.getElementById("TRANSACTION_DESCRIPTION"+idsAll).disabled=false;
								     	document.getElementById("MINIMAL_LIMIT_AMOUNT"+idsAll).disabled=false;
								     	document.getElementById("MAXIMUM_LIMIT_AMOUNT"+idsAll).disabled=false;
								     	document.getElementById("CREDIT"+idsAll).disabled=false;
								     	document.getElementById("DEBIT"+idsAll).disabled=false;
										document.getElementById("chk"+idsAll).disabled = false;
								      	idsAll_int++;
										 } */
								  }
						
								$("#back1").hide();	 
								
								   $("#chgcls").click(function(){
								    	 
								    	 
								    	 var Account_Currency = document.getElementById('Account_Currency').value;
								    /* 	 alert(Account_Currency); */
							    		   $.get('Chgclscncy', {
							    			   Account_Currency:Account_Currency
							    			    
							    	       }, function(response) {
							    	    	
							    	    	   var select = $('#Accchgcls');
							    	    	   select.find('td').remove();
							    	     	   if(response=="")
							    	    	   {
							    	    		   document.getElementById('nodata').value ="No Data Available";
							    	    		   document.getElementById('chgclsvals').style.display ="none";
							    	    		   document.getElementById('chgclsvals1').style.display = "block";
							    	    	   }
							    		       response.forEach(function(data) {
							    		    	   document.getElementById('chgclsvals').style.display = "block";
							    					 document.getElementById('chgclsvals1').style.display = "none";
							    		    	  
							    			   var new_row=
							    				   "<tr><td><input class='chgcur'  name='' type='text'  value='"+data.CHARGE_CLASS+"' id='chgcur' style='padding-left:5px;width:100%;' readonly></td></tr>";
							    				  
							    					$("#Accchgcls").append(new_row);
							    				 
							    					
							    		    	   });
								    	 
								    	 
								     });
							    			$("#backhidden5").fadeTo(200, 1);
								    		document.getElementById('abc1').style.display = "block";
								    		$("html").addClass("htmlcss");
								     });
								   $('#chgclsvals').on( 'click', '.chgcur', function (e) {
									   
										
										var val = $(this).closest('tr').find('.chgcur').val();
										 document.getElementById("charge_class").value=val;
										 $("#backhidden5").fadeOut(200);
										document.getElementById('abc1').style.display = "none";
										$("html").removeClass("htmlcss");
										});
									 
								 
					  });
						
					  /* $('#copy').click(function(){
						  document.getElementById("Customer_Number").disabled=false;
							document.getElementById("Account_Number").disabled=false;
							document.getElementById("lang_code").disabled=false; 
						
						 if(document.getElementById("sl").value=="")
						 {
						 
						 }
					 else
						 {
						 document.getElementById("sl").innerHTML = ""; 
						 }
						 
						  
								document.getElementById("selectAll").disabled=false;
						 
						 
						 
						$('#allTextBox').find('input, textarea').attr('disabled',false);
						  $('#Alert').attr('disabled',false);
						  if(document.getElementById("alert").value=="Y")
							  {
						  $('#BRD_checkBox').attr('disabled',false);
						   $('#DORMANCY_checkBox').attr('disabled',false);
						   $('#LOAN_DTLS_checkBox').attr('disabled',false);
						   $('#TD_DTLS_checkBox').attr('disabled',false);
						   $('#CHQ_DTLS_checkBox').attr('disabled',false);
						   $('#DLY_TXN_DTLS_checkBox').attr('disabled',false);
						   $('#MTY_TXN_DTLS_checkBox').attr('disabled',false);
						   $('#SI_DTLS_checkBox').attr('disabled',false);
						   $('#sms_Alert').attr('disabled',false);
						   $('#email_Alert').attr('disabled',false);
						   $('#app_Alert').attr('disabled',false);
							  }
						  document.getElementById('okd').style.display = "none";
			
						 document.getElementById('modify').style.display ="none";
						  document.getElementById('copy').style.display ="none";
						   document.getElementById('authorize').style.display ="none";
						 document.getElementById('S').style.display ="block";
						  document.getElementById('back').style.display ="block";
						  document.getElementById('back1').style.display ="none";
						  
						  document.getElementById('gridd').style.display ="none";
						  document.getElementById("Mobile_no_1").disabled=false; 
						  document.getElementById("email_id_1").disabled=false; 
						  document.getElementById("charge_class").disabled=false;
						  document.getElementById('lan').style.display = "block";
						  document.getElementById('lov').style.display = "block";
						  document.getElementById("newrow").disabled=false; 
							document.getElementById("deleterow").disabled=false;
							
							 document.getElementById('Customer_Name').value = "";
							 document.getElementById('Account_Number').value = "";
							 document.getElementById('Customer_Number').value = "";
							 document.getElementById('Branch_Code').value = "";
							 document.getElementById('Account_Currency').value = "";
							 document.getElementById('lang_code').value = "";
							 
							 
							
							 document.getElementById("copysave").value="COPY";
						  
						  var map=document.getElementById("map").value;
							 var ib=[];
							  
							   ib = map.split("~ ");
							
						
							   var  idsAll_int=1;
								  for(y = 0; y <ib.length; y=y+6)
									 {
									 var idsAll=0;
									 idsAll=idsAll_int;
									 document.getElementById(idsAll).style.display = "block";
									 document.getElementById("TRANSACTION_CODE"+idsAll).disabled=false;
									document.getElementById(idsAll).disabled=false;
							     	document.getElementById("TRANSACTION_DESCRIPTION"+idsAll).disabled=false;
							     	document.getElementById("MINIMAL_LIMIT_AMOUNT"+idsAll).disabled=false;
							     	document.getElementById("MAXIMUM_LIMIT_AMOUNT"+idsAll).disabled=false;
							    	document.getElementById("CREDIT"+idsAll).disabled=false;
							     	document.getElementById("DEBIT"+idsAll).disabled=false;
									 document.getElementById("chk"+idsAll).disabled = false;
							      	idsAll_int++;
									 } 
									$("#back1").hide();
									
                                 
								
					  });  */
					 $("#Accountnumber").click(function(){
				    	 
				    		var num=document.getElementById('Customer_Number').value;		
				    		document.getElementById('charge_class').value = "";
				    		 document.getElementById('chgcls').style.display = "block";
				    		   $.get('Accountnumber_create', {
				    			   id:num
				    			    
				    	       }, function(response) {
				    	    
				    	    	   var select = $('#nethu1');
				    	    	   select.find('td').remove();
				    	    	   if(response=="Account numbers are already mapped")
				    	   {
				    	    	
				    	    		   
				    					document.getElementById('mappingval1').style.display = "block";
				    					document.getElementById('mappingval').style.display = "none";
				    	    	   select.find('input').remove();
				    	    	   document.getElementById('mapped').value ="No Data Available";
				    	       }
				    	    	   
				    		       response.forEach(function(data) {
				    		    	   document.getElementById('mappingval1').style.display = "none";
				    					document.getElementById('mappingval').style.display = "block";
				    		    	  
				    			   var new_row=
				    				   "<tr><td><input class='account_num'  name='' type='text'  value='"+data.CUST_AC_NO+"' id='account"+idsAll+"' style='padding-left:5px;width:100%;' readonly></td><td><input name='' type='text' value='"+data.CCY+"' id='cc"+idsAll+"' readonly class='ccy' style='padding-left:5px;width:100%;' readonly />  </td><td ><input name='' type='text'  value='"+data.BRANCH_CODE+"' id='branch4"+idsAll+"' class='branch' style='padding-left:5px;width:100%;' readonly /></td><input name='' type='hidden' value='"+data.ACCOUNT_CLASS+"' id='accountclass"+idsAll+"' readonly class='accountclass' readonly/></tr>";
				    				  
				    					$("#nethu1").append(new_row);
				    				 
				    					
				    		    	   });
				    		       });
				    		    
				    		
				    		
				    		$("#backhidden1").fadeTo(200, 1);
				    		document.getElementById('abcd').style.display = "block";
				    		$("html").addClass("htmlcss");
				        }); 
					 
					 
					 
					  $("#chgcls").click(function(){
					    	var Account_Currency = document.getElementById('Account_Currency').value;
					    	/*  alert(Account_Currency); */
				    		   $.get('Chgclscncy', {
				    			   Account_Currency:Account_Currency
				    			    
				    	       }, function(response) {
				    	    	
				    	    	   var select = $('#Accchgcls');
				    	    	   select.find('td').remove();

				    		       response.forEach(function(data) {
				    					document.getElementById('chgclsvals').style.display = "block";
				    		    	  
				    			   var new_row=
				    				   "<tr><td><input class='chgcur'  name='' type='text'  value='"+data.CHARGE_CLASS+"' id='chgcur' style='padding-left:5px;width:100%;' readonly></td></tr>";
				    				  
				    					$("#Accchgcls").append(new_row);
				    				 
				    					
				    		    	   });
					    	 
					    	 
					     });
				    			$("#backhidden5").fadeTo(200, 1);
					    		document.getElementById('abc1').style.display = "block";
					    		$("html").addClass("htmlcss");
					     });
					   $('#chgclsvals').on( 'click', '.chgcur', function (e) {
						   
							
							var val = $(this).closest('tr').find('.chgcur').val();
							 document.getElementById("charge_class").value=val;
							 $("#backhidden5").fadeOut(200);
							document.getElementById('abc1').style.display = "none";
							$("html").removeClass("htmlcss");
							});
					 var size=document.getElementById("size").value;
					  
						var size1=parseInt(size) + 1;;
						     var idsAll=0;
						     $(".add-row").click(function(){
						  idsAll=size1;
						    
						    	
						    	 document.getElementById("idsAll").value=idsAll;
					    	 
					   		
					    	 	var new_row="<tr><td style='width:10%;text-align:center;'><div class=''><div class='col-sm-12' style='padding-top:7px;'><input name='ipaddr' type='checkbox' value='checkbox' class='table_cheakbox' id='chk'/></div></div></td><td ><div class='row form-group'><div class='col-sm-10 col-xs-10'><input name='TRANSACTION_CODE' type='text' id='TRANSACTION_CODE"+idsAll+"' class='InnerTable form-control' value='' name='"+"Trans_code_name"+"' required/></div><div class='col-sm-2 col-xs-2 LoVicon' style='margin-left:-25px;'><a style='display:inline-block;padding-top:5px;' class='lov_Data_OFS'  ><img src='images/Lov.gif' width='22px' id="+idsAll+" onclick='GetId(this.id);'></img></a></div></div></td><td ><div class='row form-group'><div class='col-sm-12'><input name='TRANSACTION_DESCRIPTION' type='text' value='' id='TRANSACTION_DESCRIPTION"+idsAll+"' readonly class='InnerTable form-control' required/></div></div></td><td  ><div class='row form-group'><div class='col-sm-12'><input name='MINIMAL_LIMIT_AMOUNT' type='text'  value='' id='MINIMAL_LIMIT_AMOUNT"+idsAll+"' class='InnerTable1 form-control' onkeyup="+'"'+"this.value = this.value.replace(/[^0-9]/g,'')"+'"'+" required/></div></div></td><td ><div class='row form-group'><div class='col-sm-12'><input name='MAXIMUM_LIMIT_AMOUNT' type='text' value=''id='MAXIMUM_LIMIT_AMOUNT"+idsAll+"' class='InnerTable1 form-control' onkeyup="+'"'+"this.value = this.value.replace(/[^0-9]/g,'')"+'"'+" required/></div></div></td><td style='width:10%;text-align:center;'><div class=''><div class='col-sm-12' style='padding-top:7px;'><input  type='checkbox' name='CREDIT' id='CREDIT"+idsAll+"'  class='InnerTable Alert_ChkBox'/></div></div></td><td style='width:10%;text-align:center;'><div class=''><div class='col-sm-12' style='padding-top:7px;'><input type='checkbox' name='DEBIT'  id='DEBIT"+idsAll+"'   class='InnerTable Alert_ChkBox'/></div></div></td></tr>";
					     	$("#dynamic").append(new_row);
					     	 	
					     	size1++;
					     }); 	 
		 }
		
		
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
	   		 $('#sms_Alert').attr('disabled',false);
	   		    $('#email_Alert').attr('disabled',false);
	   		    $('#app_Alert').attr('disabled',false);
	   		    
	   		    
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
	    				 $('#sms_Alert').attr('disabled',true);
	    		   		    $('#email_Alert').attr('disabled',true);
	    		   		    $('#app_Alert').attr('disabled',true);
	    		   		 $("#sms_Alert").prop('checked',false);
	    		   		$("#email_Alert").prop('checked',false);
	    		   		$("#app_Alert").prop('checked',false);
	    			}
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
	    	    		 
	    	    		   document.getElementById('mapped9').value ="No Data Available";
	    	    		 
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
				  
		     // Find and remove selected table rows
		       /*  $(".delete-row").click(function(){
			
		        	var g="";
		            $("table tbody").find('input[name="ipaddr"]').each(function(){
		            	
		            	if($(this).is(":checked")){
		            		g="check1";
		            		var a= document.getElementById("idsAll").value;
		            		var b=a-1;
		            		 document.getElementById("idsAll").value=b;
		            	
		                    $(this).parents("tr").remove();
		                }
		            });
		            if(g=="")
	            	{
	            	alert("Select the row to delete");
	            	
	            	}
		         
		        }); */
		   
		       
		        	
		     
		        		  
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
		    
		        	 /*  $('.operation_id').click(function(e){
				        	
							var val = $(this).closest('tr').find('.operation_id').val();
							var val1 = $(this).closest('tr').find('.description').val();
						
							var idaAll= $("#idAll").val();	  
					
							 idsAll=idaAll;
							 
								 document.getElementById("TRANSACTION_CODE"+idsAll).value=val;
								 document.getElementById("TRANSACTION_DESCRIPTION"+idsAll).value=val1;
								
							$("#backhidden3").fadeOut(200);
							document.getElementById('abcdef').style.display = "none";
							$("html").removeClass("htmlcss");
							}); */
		        	 /*  $('.description').click(function(e){
				        	
							var val = $(this).closest('tr').find('.operation_id').val();
							var val1 = $(this).closest('tr').find('.description').val();
						
							var idaAll= $("#idAll").val();	  
					
							 idsAll=idaAll;
							 
								 document.getElementById("TRANSACTION_CODE"+idsAll).value=val;
								 document.getElementById("TRANSACTION_DESCRIPTION"+idsAll).value=val1;
								
							$("#backhidden3").fadeOut(200);
							document.getElementById('abcdef').style.display = "none";
							$("html").removeClass("htmlcss");
							}); */

		     
		       	/*  $('#mapping').on( 'click', '.operation_id', function ( user ) {
		        
		        	
					var val = $(this).closest('tr').find('.operation_id').val();
					var val1 = $(this).closest('tr').find('.description').val();
				
					var idaAll= $("#idAll").val();	  
			
					 idsAll=idaAll;
					 
						 document.getElementById("TRANSACTION_CODE"+idsAll).value=val;
						 document.getElementById("TRANSACTION_DESCRIPTION"+idsAll).value=val1;
						
					$("#backhidden3").fadeOut(200);
					document.getElementById('abcdef').style.display = "none";
					$("html").removeClass("htmlcss");
					}); */
		      	 /* $('#mapping').on( 'click', '.description', function ( user ){
		        	
					var val = $(this).closest('tr').find('.operation_id').val();
					var val1 = $(this).closest('tr').find('.description').val();
				
					var idaAll= $("#idAll").val();	  
			
					 idsAll=idaAll;
					 
						 document.getElementById("TRANSACTION_CODE"+idsAll).value=val;
						 document.getElementById("TRANSACTION_DESCRIPTION"+idsAll).value=val1;
						
					$("#backhidden3").fadeOut(200);
					document.getElementById('abcdef').style.display = "none";
					$("html").removeClass("htmlcss");
					}); */
		        
		
		       
		    	$('#okd').click(function(){
		    		
		    		 var id=$("#searched_id").val();
		    	       $.get('ver-mod', {
		    	    	   id:id
		    	    	  
		    	       	
		    	       }, function(response) {

		    	       var select = $('#multi_del');
		    	       select.find('option').remove();
		    	       $('<option>').val("").text("Select the Version and Mod for deletion").appendTo(select);
		    	       
		    	         $.each(response, function(index, value) {
		    	        	 $('<option>').val(value.ids).text(value.version).appendTo(select);
		    	     });
		    	       });
		    	  });
		    	  $(".readonly").on('keydown paste', function(e){
		    	        e.preventDefault();
		    	    });
		    	  
		    	  $(Search_button).click(function(){
		    		  
		    		  document.getElementById("search").value="Search";
		    		
		    	   });
		    	  $("#S").click(function(){
			    		
			        	 var check_all_textbox = 0;
			        	 var i=0;
			        	 
			        	 var take =[];
			        	 var j=0;
			        	 
			    		 same_values="";
			    		 same_values1="";
			/*  $('.InnerTable ').each(function(){ 
			    			 
			    		    			 
			    		 for(;i==check_all_textbox;i=i+4,j++)
			    		 {
			    		
			    			 for(var k=j;k>=0;--k)
			    				 {
			    				
			    			
			    				 	if(take[k]==$(this).val())
			    				 		{
			    				 	
			    				 		document.getElementById($(this).attr('id')).style.color = "red";
			    				 			same_values="exit";    				 			
			    				 			  				 			
			    				 		} 
			    				 }
			    			 
			    			 take[j]=$(this).val();
			    			 
			    		 }    		
			    		 check_all_textbox++;
			    		
			    		 
			    		   }); */
			 
			 i=0;
		
			 j=0;
			 var min=0;
			 var max=0;
			 check_all_textbox=0;
		
			 /* $('.InnerTable1').each(function(){ 
				 var a = $(this).attr('id');
				var b =a.substring(0,20);
			 
				 if(b=='MINIMAL_LIMIT_AMOUNT'){
				
	    			
	    			 min=$(this).val();
	    		
				 }
	    	
	    	 if(b=='MAXIMUM_LIMIT_AMOUNT'){
	    		
	    			 max=$(this).val();
	    	
	    	 }
	    		
	  
	    		 if(b=='MAXIMUM_LIMIT_AMOUNT'){
	    				  if(parseInt(min)>parseInt(max))
				 {
	    		
	    			 document.getElementById($(this).attr('id')).style.color = "red";
	    		
					 same_values1="exit";  
					 min=0;
					 max=0;
				 }
	    		 }
	    		
	    		   });
			 if(same_values1=="exit")
			 {  
	    		 alert("Maximum amount should be greater than the minimum amount");  
	    		 	return false;
	    	
			 }
			  */
			        	 /* if(same_values=="exit")
			    		 {  
			        		 alert("Duplicate Transaction codes cannot be saved");  
			    		 	return false;
			    		 } */
		
			    	 });  
			    	  
		    	  
    }); 
	
	
	$(function() {		
		
		 $('form').submit(function(e) {
			 
			 $("#loaderHidden").fadeTo(200, 1); 
	    		document.getElementById('loader').style.display = "block";
			 
			 
		 });
		 
		 
		 
		 
	 });
	/* function GetId(obj)
	{
		
		document.getElementById('load').style.display ="block";
  	   document.getElementById('ajax').style.display ="none";
  	 document.getElementById('ajaxerror').style.display ="none";
  	  document.getElementById('code5').value ="";
		
		document.getElementById("idAll").value=obj;
		$("#backhidden3").fadeTo(200, 1);
		document.getElementById('abcdef').style.display = "block";
		$("html").addClass("htmlcss");
		return true;
	    
	} */
	/* function checkAll(e) {
		
		
		$('#selectAll').click(function(e) {
			  var table = $(e.target).closest('table');
			  $('td:first-child input:checkbox', table).prop('checked', this.checked);
			});
	} */
	/* function load(){
		
		 $("#newrow").click();
	} */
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
	/* function div_close3()
	{
		$("#backhidden3").fadeOut(200);
		document.getElementById('abcdef').style.display = "none";
		$("html").removeClass("htmlcss");
		return true;
	} */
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
	function div_close5()
	{
		$("#backhidden5").fadeOut(200);
		document.getElementById('abc1').style.display = "none";
		$("html").removeClass("htmlcss");
		return true;
	}
	
	/* function passwordChange() {
		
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
		  
		
	} */
	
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
		<form  method="POST"  name="validatiom" action="customermaintenancemodify" class="form-horizontal" onsubmit="return passwordChange();">
   <nav class="navbar-static-top screenhead"  >
     <br>
 <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Customer Details</h3>
<!--  <br> -->

  <div class="row">
   <div class="btn-group col-sm-12">
  <button type="button"  id="back"   name="back"  class="btn btn-primary"  style="border-radius:5px;">Cancel</button>
  <button type="button"  id="back1"   name="back1"  onclick="location.href='cust_summary'" class="btn btn-primary"  style="border-radius:5px;">Back</button>
  
 <input type="submit"  id="S"    name="action" class="btn btn-primary" value="Save" style="margin-left:5px;border-radius:5px;"/> 
 <!-- <button type="button"  id="copy"   name="action" class="btn btn-primary" style="margin-left:5px;border-radius:5px;" >Copy</button> --> 
    <button type="button"  id="modify"   name="action" class="btn btn-primary" style="margin-left:5px;border-radius:5px;" >Modify</button>
 <input type="submit"  id="authorize"   name="action" class="btn btn-primary" value="Authorize" style="margin-left:5px;border-radius:5px;"/>
<button type="button"  id="okd"  onclick="div_show4()"  name="action" class="btn btn-primary" value="Delete"  style="margin-left:5px;border-radius:3px;">Delete</button>

<label style="color:green;padding-top:7px;font-size:16px;" class="control-label" id="sl">&nbsp;${save}</label>

    </div>

    </div>   
 </nav> 
 <br><br><br> <br><br><br>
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
  <label class=" control-label col-sm-2 col-xs-12">Customer Number<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-2 col-xs-10" >
<input type="text" class="form-control"  name="Customer_Number"  id="Customer_Number"  value="${cust_num}"  required  onkeyup="myFunction()" >
</div>
<div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;">
<img onclick="div_show()" src="images/Lov.gif" class="img-rounded" alt="Cinque Terre" width="22px" id="lov" style="display:inline-block;padding-top:5px;"> 
    </div>

   <label class=" control-label col-sm-1 col-xs-12" >Name</label>
<div class="col-sm-2 col-xs-10"  >
<input type="text" class="form-control"  name="Customer_Name"  id="Customer_Name" value="${name}" readonly> 
    </div> 
    
     <label class=" control-label col-sm-2 col-xs-12">Branch</label>
<div class="col-sm-2 col-xs-10"  >
<input type="text" class="form-control"  name="Branch_Code"  id="Branch_Code" value="${branch}" readonly> 
    </div> 
    
</div>

<div class="form-group">
  <label class=" control-label col-sm-2 col-xs-12">Account Number<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-2 col-xs-10" >
<input type="text" class="form-control"  name="Account_Number"  id="Account_Number"  value="${account_num}" required  onkeyup="myFunction1()"> 
</div>
<div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;">
<img name="action" src="images/Lov.gif" class="img-rounded" alt="Cinque Terre" name="Accountnumber" width="22px"  id="Accountnumber" style="padding-top:5px;"> 
  
    </div> 

   <label class=" control-label col-sm-1 col-xs-12" >Currency</label>
<div class="col-sm-2 col-xs-10" >
<input type="text" class="form-control"  name="Account_Currency"  id="Account_Currency" value="${currency}" readonly> 
    </div> 
          <label class=" control-label col-sm-2 col-xs-12">Cell Phone no<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-2 col-xs-10" >
<input type="text" class="form-control"  name="Mobile_no_1"  id="Mobile_no_1"  value="${mobile_num}" required> 
    </div> 
</div> 
<div class="form-group">
   <label class=" control-label col-sm-2 col-xs-12">Charge Class</label>
<div class="col-sm-2 col-xs-10" >
<input type="text"   class="form-control"  name="charge_class"  id="charge_class" value="${chrgclss}" readonly> 
    </div> 
<div class="col-sm-1 col-xs-2" style="margin-left:-25px;">  
<img  src="images/Lov.gif" class="chgcls" alt="Cinque Terre" name="chgcls" width="22px"  id="chgcls" style="padding-top:5px;">
    </div> 
   <label class=" control-label col-sm-1 col-xs-12" >Email<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-2 col-xs-10" >
<input type="text" class="form-control"  name="email_id_1"  id="email_id_1" value="${email}" onblur="emailvalidation()" required> 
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

    <div class="col-sm-2 col-xs-10" >
  <select class="form-control" name="RECORD_STAT" id="RECORD_STAT">
  <option value="O" selected >Open</option>
<option value="C" >Close</option>

</select>
  </div>
    

    </c:when>    
    <c:otherwise>

  <label class=" control-label col-sm-2 col-xs-12">Record Status </label>

    <div class="col-sm-2 col-xs-10" >
  <select class="form-control" name="RECORD_STAT" id="RECORD_STAT">
  <option value="O" selected >Open</option>
<option value="C" >Close</option>

</select>
  </div>
    

    </c:otherwise>
</c:choose> 
    
</div> 
<div class="form-group">
     <label class=" control-label col-sm-2 col-xs-12">Preferred Language<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-2 col-xs-10" >
<input type="text" class="form-control"  name="lang_code"  id="lang_code" value="${lang}" onkeyup="myFunction2()" required> 
  </div>
<div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;">
<img onclick="div_show1()" src="images/Lov.gif" class="img-rounded" width="22px" alt="Cinque Terre" id="lan" style="padding-top:5px;">
 
    </div> 
</div>
 
       <div class="row form-group" style="margin-left:0px;" >
   <label  class="control-label checkbox-inline"> <input  type="checkbox" id="Alert" name="Alert" >Enable Alerts</label>
    </div>
      
               <div class="row form-group" >
       <label class="control-label col-sm-2 col-xs-12" >Media</label>
     <div class="col-sm-3 col-xs-10" > 
  
<label  class="control-label checkbox-inline"><input type="checkbox" name="sms_Alert" id="sms_Alert" OnClick="enableTextBox1();"/>SMS</label>
	

<label  class="control-label checkbox-inline"><input type="checkbox" name="email_Alert" id="email_Alert" OnClick="enableTextBox1();"/>Email</label> 


<label  class="control-label checkbox-inline"><input type="checkbox" name="app_Alert" id="app_Alert" OnClick="enableTextBox1();"/>App</label>

					</div>
						</div>
     
  <div class="row form-group"  style="margin-left:0px;" >
 
<!--  <div class="col-sm-1 col-md-1" > -->
								<label  class="control-label checkbox-inline"><input type="checkbox" id="BRD_checkBox" name="BDY_DTLS" >Birthday</label>
							<!-- 	</div> -->
							<!-- 	<div class="col-sm-1 col-md-1" > -->
								<label  class="control-label checkbox-inline"><input type="checkbox" id="DORMANCY_checkBox" name="DORMANCY" >Dormancy</label>
						<!-- 		</div>
								<div class="col-sm-1 col-md-1" > -->
								<label  class="control-label checkbox-inline"><input type="checkbox" id="LOAN_DTLS_checkBox" name="LOAN_DTLS"  >Loan</label>
						<!-- 		</div>
								<div class="col-sm-2 col-md-2" > -->
								<label  class="control-label checkbox-inline"><input type="checkbox" id="TD_DTLS_checkBox" name="TD_DTLS"  >Term Deposit</label>
							<!-- 	</div>
								<div class="col-sm-2 col-md-2" > -->
								<label  class="control-label checkbox-inline"><input type="checkbox" id="CHQ_DTLS_checkBox" name="CHQ_DTLS" >Cheque Returns</label>
							<!-- 	</div>
								<div class="col-sm-2 col-md-2" > -->
								<label  class="control-label checkbox-inline"><input type="checkbox" id="SI_DTLS_checkBox" name="SI_DTLS" >Standing Instruction</label>
                            <!--    </div>
                               <div class="col-sm-2 col-md-1"> -->
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="DLY_TXN_DTLS_checkBox" name="DLY_TXNS" >Daily Statement</label>
                          <!--      </div>
                               <div class="col-sm-2 col-md-1" > -->
                                <label  class="control-label checkbox-inline"><input type="checkbox" id="MTY_TXN_DTLS_checkBox" name="MONTHLY_STMT">Monthly Statement</label> 
 
 </div>
 </div>
 	  <br>
 	  <!-- <div class="form-group">
    <div class="col-sm-3">
   	<input type="hidden" class="" id="idsAll" name="idsAll">
   	  	<input type="hidden" class="" id="idAll" name="idAll" >
   	<input type="hidden" class="" id="idsFile" value="0" >
       		
    	<button type="button" class="add-row btn btn-primary"  id="newrow">Add Row</button> <button type="button"  id="deleterow" class="delete-row btn btn-primary">Delete Row</button>
 </div>
 </div> -->
 <!-- <div class="table-responsive">
 
    	  <table class=" table table-bordered " id="dynamic">
        <thead style="background-color:#2B5979;color:#ffffff;"> 
            <tr>
            <th ><input type="checkbox" id="selectAll" onchange="checkAll(this)" name="chk[]" /></th>
                <th>Transaction Code</th>
<th >Transaction Description</th>
<th>Credit Limit Amount</th>
<th >Debit Limit Amount</th>
<th >Credit</th>
<th >Debit</th>
            </tr>
        </thead>
        <tbody>
        </tbody>
    </table>
    </div> -->
 
 
 
 <div id = "backhidden">
  <div id="abcdefgh">
  <div style="background:white;">
  <div class="row" style="padding-left:10px;"> 
   <div class="col-xs-12">
 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;"><i class="fa fa-times" ></i></button> </div>
   <div class="col-xs-6">
    <div class="form-group" style="text-align:left;margin-bottom: 2px;" >
<label class="col-xs-12">Customer NO</label>
</div>
<div class="form-group" style="margin-bottom: 2px;" >
<div class="col-xs-12">
<input type="text" id="Src_Cust_Num" name="Src_Cust_Num" class="form-control" />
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
 <div id = "backhidden5">
  <div id="abc1">
 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close5()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button> </div>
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
  
  
  
    <%--  <div id = "backhidden3">
  <div id="abcdef">
	<div style="background:white;">
	<div class="row" style="padding-left:10px;"> 
	 <div class="col-xs-12">
 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close3()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;"><i class="fa fa-times" ></i></button> </div>
   <div class="col-xs-6">
    <div class="form-group" style="text-align:left;margin-bottom: 2px;" >
<label class="col-xs-12">Transaction Code</label>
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
	<div class="form-group" style="margin-bottom: 2px;" >
     <div class="col-xs-12" style="padding-top:25px;text-align:center;">
	<input type="button" class="btn btn-primary" value="Search" id="Search5"  name="Search5" class="form-control" >
	</div>
	</div>
	</div>
	</div>
	</div>
	</div>
<div class="wrap"> 
    <table class="head" width="100%" class=" table table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">
						
					  <tr style="background-color: #2B5979; color: #ffffff; text-align: center;">
						  <th style="width:25%;padding:5px;"><font color='white'>Transaction Code</font></th>
						  <th style="width:75%;padding:5px;"><font color='white'>Transaction Description</font></th>
						 
						    </tr>
	</table>
  <div id="load" style="background-color:white;">
	 <div class="inner_table" >
	 <table>
						  <c:forEach var="screen" items="${Operation}">
       
						    <tr>
						   <td style="width:25%;" >
        <input type='text' class='operation_id' value="${screen.oper_Id}" id="oper" style="padding-left:5px;width:100%;" readonly />   
          
          </td>
						  
						  			   <td style="width:75%;" >
          <input type='text' class='description' value="${screen.descr}" id="des" style="padding-left:5px;width:100%;" readonly />
          
          </td>
          	
				</tr>
					
					</c:forEach>  
			</table>
			</div>
			</div>
			 <div id="ajax" style="background-color:white;">
			<div class="inner_table"  id="mapping">
	       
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
  </div> --%>
  
  
  <div id="backhidden4">
  <div id="abcdefg">
   <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close4()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;"><i class="fa fa-times" ></i></button> </div>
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

     <input type="hidden" class="form-control" id="previous_c" value="${previous}" name="previous_c">
	  <input type="hidden" class="form-control" id="next_c" value="${next}" name="next_c">
     
     	   <input type="hidden" class="form-control" id="latest_c" value="${latest_id}" name="previous_c">
	  <input type="hidden" class="form-control" id="initial_c" value="${initial_id}" name="next_c">
	   <input type="hidden" class="form-control" id="copy_val" value="${copy}" name="copy_val">
	   <input type="hidden" class="form-control" id="del" value="${del}" name="del">
	    <input type="hidden" class="form-control" id="auth_val" value="${auth1}" name="auth_val">
	    <input type="hidden" class="form-control" id="view" value="${view}" name="view">
	     <input type="hidden" class="form-control" id="create" value="${create}" name="create">
	  <input type="hidden" class="form-control" id="update" value="${update}" name="update">
	  
	   	  <input type="hidden" class="form-control" id="searched_id" value="${searched_id}" name="searched_id">
	  <input type="hidden" class="form-control" id="bshow" value="${bshow}" name="bshow">
	  
	  
	   <input type="hidden" class="form-control" id="copysave"  name="copysave">
	  
	  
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
               <input type="hidden" id="dormancy" name="dormancy"  value="${dormancy}">
               <input type="hidden" id="loan" name="loan"  value="${loan}">
               <input type="hidden" id="td" name="td"  value="${td}">
               <input type="hidden" id="checqe" name="checqe"  value="${checqe}">
               <input type="hidden" id="dly" name="dly"  value="${dly}">
                <input type="hidden" id="mty" name="mty"  value="${mty}">
                 <input type="hidden" id="si" name="si"  value="${si}">
                 
                 
                  <input type="hidden" id="sms" name="sms"  value="${sms}">
                <input type="hidden" id="email" name="email"  value="${emailalert}">
                 <input type="hidden" id="app" name="app"  value="${app}">
                 
                 <input type="hidden" id="accounttype" name="accounttype" value="${accounttype}"  >
                 
                 
                <input type="hidden" id="Customer_Number" name="Customer_Number"  value="${cust_num}">
                 <input type="hidden" id="Account_Number" name="Account_Number"  value="${account_num}">
               
               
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
		
	 	$("a.Customer").addClass('active'); 
	 	 $("a.CustomerDetails").addClass('active');
	});
	</script>
	
	
</body>
</html>
