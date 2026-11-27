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
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css">
 <!-- Bootstrap Core CSS -->
<link href="css/bootstrap.min.css" rel='stylesheet' type='text/css' />
<!-- Custom CSS -->
<link href="css/style.css" rel='stylesheet' type='text/css' />
<!-- Graph CSS -->
<link href="css/lines.css" rel='stylesheet' type='text/css' />
<!-- jQuery -->
<script src="js/jquery.min.js"></script>
<script src="js/chagevalidations.js"></script>
<!----webfonts--->
<link href='http://fonts.googleapis.com/css?family=Roboto:400,100,300,500,700,900' rel='stylesheet' type='text/css'>
<!---//webfonts--->  
<!-- Nav CSS -->
<link href="css/custom.css" rel="stylesheet">
<!-- Metis Menu Plugin JavaScript -->
<script src="js/metisMenu.min.js"></script>
<script src="js/custom.js"></script>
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
	    		   document.getElementById('mapped9').value ="No Data Available";
	    		  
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
		 document.getElementById('ajaxerror').style.display ="none";
			
			
			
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
		
		$(".chargeclass1").click(function(){
			
			$("#lov").show();
    		var chargeclass = document.getElementById('chargeclass').value;	
    		
    		document.getElementById("currency").value="";
    		   $.get('currency_fetch', {
    			   chargeclass1:chargeclass
    			    
    	       }, function(response) {
    	    	   var select = $('#nethu2');
    	    	   select.find('td').remove();
    	    	   if(response=="")
    	    		   {
    	    		   document.getElementById('mapped9').value ="No Data Available";
    	    		  
    	    		   document.getElementById('error').style.display="block";
    	    		   document.getElementById('nethu2').style.display = "none";
    	    		   }
    	    	
    		       response.forEach(function(data) {
    		    	  
    		    	   document.getElementById('error').style.display="none";
    		    	   document.getElementById('mapping1').style.display = "block";
    		    	   
    				   var new_row=
    					
    					"<table><tr><td style='width:18.9%;'><input class='group_Name2'  name='' type='text'  value='"+data.CCY_CODE+"' style='padding-left:5px;width:100%;' readonly></td><td style='width:50%;'><input class='SUB1'  name='' type='text'  value='"+data.CCY_NAME+"' style='padding-left:5px;width:100%;' readonly></td></tr></table>";
    					
    					$("#nethu2").append(new_row);
    				 
    					
    		    	   });
    		       });
    		  
    	
        }); 

		
		
   	 $('#nethu2').on( 'click', '.group_Name2', function (e) {
   		
			var val = $(this).closest('tr').find('.group_Name2').val();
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
		});
	
	 $('#back').click(function(){
  		 window.location="Charge";
	  	 }); 
	$("#S").click(function(){
	 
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
/* 	 $('html').css('overflow-y','hidden'); */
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
	
	var chargeclass = document.getElementById("chargeclass").value;
	var currency = document.getElementById("currency").value;
    if ((chargeclass != "")) {
 $.post('chargeclass.web', {
	 chargeclass : chargeclass
					}, function(response) {
 		    	if(response != 0){
 		   	window.location="ChargeDetailsFecth?id="+response;
 		   $("#loaderHidden").fadeTo(200, 1); 
   		document.getElementById('loader').style.display = "block";
 		   return true;
 		    	}else{
 		    		alert("Failed to fetch");
 		    		return false;
 		    	}
});
 } 
    else
    	{
    	
    	if(chargeclass == "")
    		{
    		alert("Charge Class is mandatory");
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
	return mySaveChargevalidation();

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
		
			 $.post('chgclscurrency', { 
				 chgcls:cls,
				 chgcur:curr
		       }, function(response) {
		    
		    	   response.forEach(function(data) {
		    
			    	  document.getElementById("availgroup").value = data.CHARGE_CLASS;
		    	   });
			       }); 
				});
		    
		});
		
		
		
$(function() {		
	
	 $('form').submit(function(e) {
		 
		 
		  $("#loaderHidden").fadeTo(200, 1); 
  		document.getElementById('loader').style.display = "block"; 
		 
		 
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
    		alert("Charge class already exists");
    		 document.getElementById('chargeclass').value = '';

    		 $("#backhidden1").fadeOut(200);
 			document.getElementById('abc1').style.display = "none";
 			 $("html").removeClass("htmlcss");
 			 

 			$('#chargeclass').focus(); // Return to same input focus element
    		 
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
 table#rAmt tbody tr td {
	padding-top: 4px !important; 
	padding-bottom: 4px !important; 
	width: 100px;
	word-wrap: break-word;
	 text-align:center;
}  
table tr th {
padding: 15px;
font-size: 0.85em;
    color: #ffffff;
    text-align:center;
    line-height: 1.42857143;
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





</style>

</head>
<body>
<div id="wrapper">
          <!-- Navigation -->
           <jsp:include page="/WEB-INF/pages/head.jsp"/>
             <!-- Navigation -->
        <div id="page-wrapper">
  <%--        <div class = "container-fluid">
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
		<form  method="post" action="ChargeCreation" class="form-horizontal" >
		  <nav class="navbar-static-top screenhead"  >
		     <br>
 <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Charge Details</h3>
  <input type="hidden" class="form-control" id="view" value="${view1}" name="view">
	     <input type="hidden" class="form-control" id="create" value="${create}" name="create">
	      <input type="hidden" class="form-control" id="update" value="${update}" name="update">
	        <input type="hidden" class="form-control" id="copy_val" value="${copy}" name="copy_val">
	   <input type="hidden" class="form-control" id="del" value="${del}" name="del">
	   <input type="hidden" class="form-control" id="auth_val" value="${auth}" name="auth_val">
	    <input type="hidden" id="availgroup" value="" name = "availgroup" >
	     <input type="hidden" id="rangevali" value="" name = "rangevali" >
	    
		 <div class="row">
		<div class="btn-group col-sm-12">
     <button type="button"  id="back"   name="action" class="btn btn-primary"  value = "Back" >Cancel</button>
   <button type="button"  id="n"  name="action" value="new" class="btn btn-primary" >New</button>
 <button type="button"  id="q"  name="action" class="btn btn-primary" value="EnterQuery" style="margin-left:5px;">Enter Query</button>
 <input type="submit"  id="S"   onclick="return mySave()" name="action" class="btn btn-primary" value="Save" style="margin-left:5px;" />
   <input type="button"  id="qy"  onclick="return myFunction();"  name="action" class="btn btn-primary" value="Execute Query" style="margin-left:5px;"/>
<label style="color:green;padding-top:7px;font-size:16px;" id="success" class="control-label">&nbsp;${success}</label>
<label style="color:red;padding-top:7px;font-size:16px;" class="control-label" id = "error">&nbsp;${error}</label>
	</div>   
       </div>
       </nav>
       
       <br><br><br><br><br><br>
       <div class="TopSpace">
       <div id ="loaderHidden">
<div id ="loader" class="spinner">
  <div class="bounce1"></div>
  <div class="bounce2"></div>
  <div class="bounce3"></div>
</div>
</div>
       
       
       
       <div id ="loaderHidden">
       <div id="loader" ></div></div>
		<div class="row form-group">
						
                      <label class="control-label col-sm-2 col-xs-12" >Charge Class<label style="color: red;padding-left:10px;">*</label></label>
                        <div class="col-sm-3 col-xs-10 " >  
                         	 
		                 <input type="text" class="form-control" id="chargeclass" name="chargeclass"  onkeyup="this.value = this.value.toUpperCase();" onfocusout="myFunc()"  onkeypress="return AvoidSpace(event);" required>
	               </div>

				 <div class="col-sm-1 col-xs-2  LoVicon" style="margin-left:-25px;" >  
                  <a style="display:inline-block;padding-top:5px;" id="lov1" class="lov_Data1" ><img src="images/Lov.gif" width="22px" onclick="chargeClass()" ></img></a>
 	                  </div> 
 	                <label class=" control-label col-sm-2 col-xs-12">Record Status </label>
   <div class="col-sm-3 col-xs-10">
 <select class="form-control" name="record_Stat" id="record_stat" required>
 <option value="O"  >Open</option>
</select>
</div>
	               </div>
	               
	               

	               	<div class="row form-group">
						
                      <label class="control-label col-sm-2 col-xs-12" >Currency<label style="color: red;padding-left:10px;">*</label></label>
                        <div class="col-sm-3 col-xs-10 " >  
		                 <input type="text" class="form-control" id="currency" name="currency"  required >
	                    </div>
	                     <div class="col-sm-1 col-xs-2  LoVicon" style="margin-left:-25px;" >  
	                 <a style="display:inline-block;padding-top:5px;" id="lov" class="lov_Data" ><img src="images/Lov.gif" width="22px" onclick="chargeCurrency()" ></img></a>
	                  </div> 
	                    <label class="control-label col-sm-2 col-xs-12" >Frequency<label style="color: red;padding-left:10px;">*</label></label>
	               <div class="col-sm-3 col-xs-10 " > 
	               <select class="form-control" name="freq"   id="freq"   >
	                
	                <option value="">Please select </option>
                    <option value="D">Daily</option>
                    <option value="M">Monthly</option>
                    <option value="Q">Quarterly</option>
                    <option value="H">Half Yearly</option>
                    <option value="Y">Yearly</option>
                    </select>
	               
	               </div>
	                  
 
	               </div>
	                    
	               
	       <div class="row form-group" >
    
     <div class="col-sm-3 col-xs-10" > 
<label  class="control-label checkbox-inline"><input  type="checkbox"   name="separatecharges" value="separate" id="separatecharges" OnClick="enable1()"/>Separate Charges </label>
</div>
</div>	      
 <div class="row form-group" >
     <label class="control-label col-sm-2 col-xs-12" >Media</label>
     <div class="col-sm-3 col-xs-10" > 
<label  class="control-label checkbox-inline"><input  type="checkbox"   class = "sm_alert" name="sms_Alert" value="S" id="sms_Alert" OnClick="enable1()"/>SMS</label>
	

<label  class="control-label checkbox-inline"><input type="checkbox" class = "em_alert" name="email_Alert" id="email_Alert" value="E" OnClick="enable1()"/>Email</label> 


<label  class="control-label checkbox-inline"><input type="checkbox" class = "ap_alert" name="app_Alert" id="app_Alert" value="A" OnClick="enable1()"/>App</label>
											</div>	
						</div>	        
						<div class="row form-group">
	               <label class="control-label col-sm-2 col-xs-12" >Charge Basis<label style="color: red;padding-left:10px;">*</label></label>
	               <div class="col-sm-3 col-xs-10 " > 
	               <select class="form-control" name="chargebasis"   id="chargebasis"   >
	                
	                <option value="">Please select </option>
                    <option name="FP"  value="F" id="F" checked>Fee
                   <option name="FP"  value="P" id="P" >Per Transaction
                    </select>
	               
	               </div>  
	               </div>
	               <div class="row form-group">
	               <label class="control-label col-sm-2 col-xs-12" >Charge Type<label style="color: red;padding-left:10px;">*</label></label>
	               <div class="col-sm-3 col-xs-10 " > 
	               <select class="form-control" name="chargetype"   id="chargetype">
	                
	                <option value="">Please select </option>
                   <option name="TS"   value="T" id="Tier"  checked>Tier
                    <option name="TS"  value="S" id="Slab" >Slab
                    </select>
	               
	               </div>  
	               </div> 
	         <!--  <div class="row form-group">
	               <label class="control-label col-sm-2 col-xs-12" >Charge Type</label>
	               <div class="col-sm-3 col-xs-10 " > 
	                     <label class="control-label radio-inline">
                    <input type="radio" name="FP"   value="F" id="F" onclick="document.getElementById('P').checked = false" checked>Fee
                  </label>
                         <label class="control-label radio-inline">
                    <input type="radio" name="FP"   value="P" id="P" onclick="document.getElementById('F').checked = false" >Per Transaction
                  </label>
                 <br>
	                    <label class="control-label radio-inline">
                    <input type="radio" name="TS"   value="T" id="Tier" onclick="document.getElementById('Slab').checked = false" checked>Tier
                  </label>
                  </div>
                  <div class="col-sm-2 col-xs-10 " > 
                      <label class="control-label radio-inline">
                    <input type="radio" name="TS"  value="S" id="Slab" onclick="document.getElementById('Tier').checked = false">Slab
                  </label>
                  </div>
    </div>  -->
 <!--   table -->
    <div class="row">
 <div class="table-responsive  col-md-4" > 
          <div id="sms">
            <div class="panel panel-default">
  <div class="panel-heading">SMS</div>
   <div class="panel-body">
   <div class="form-group">
     <label class="control-label col-sm-4 col-xs-12" >Free Count</label>
                        <div class="col-sm-6 col-xs-10 " >  
                         	 
		                 <input type="number" class="form-control" id="s_freecount" name="s_freecount" onkeypress='return event.charCode >= 48 && event.charCode <= 57' >
	              
	               </div>
	               </div>
    	 <table id="rAmt"  width="100%"  class="table table-bordered col-md-12"  cellspacing="0" border=2>
    	 <thead>
    	  <!-- <thead style="background-color: #00ff00; color: #ffffff;text-align: center;">
    	  
    	  </thead>
    	 <tr>
            <td colspan="2" style="background-color: #2B5979; color: #ffffff;text-align: center;">SMS</td>
         </tr> -->
      <tr style="background-color: #2B5979; color: #ffffff;text-align: center;" >
                <th >Range</th>
                <th >Amount</th>
            </tr>
            </thead>
            <tbody>
            <tr>
          
            <td>   <input type="number" class="form-control" id="s_range1" name="s_range1" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>  <input type="number" class="form-control" id="s_amount1" name="s_amount1"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>     <input type="number" class="form-control" id="s_range2" name="s_range2"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>     <input type="number" class="form-control" id="s_amount2" name="s_amount2"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="s_range3" name="s_range3"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            <td>    <input type="number" class="form-control" id="s_amount3" name="s_amount3"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            </tr>
             <tr>
            <td>   <input type="number" class="form-control" id="s_range4" name="s_range4" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >   </td>
            <td>     <input type="number" class="form-control" id="s_amount4" name="s_amount4" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="s_range5" name="s_range5" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
            <td>    <input type="number" class="form-control" id="s_amount5" name="s_amount5" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
            </tr>

            </tbody>
        </table>
        </div>
        </div>
        </div>
        </div>
      
        
        
         <div class="table-responsive  col-md-4" > 
           <div id="email">
            <div class="panel panel-default">
  <div class="panel-heading">Email</div>
   <div class="panel-body">
        <div class="form-group">
     <label class="control-label col-sm-4 col-xs-12" >Free Count</label>
                        <div class="col-sm-6 col-xs-10 " >  
                         	 
		                 <input type="number" class="form-control" id="e_freecount" name="e_freecount" onkeypress='return event.charCode >= 48 && event.charCode <= 57' >
	              
	               </div>
	               </div>
        <table id="rAmt"  width="100%"  class="table table-bordered col-md-12"  cellspacing="50" border=2>
    	  <thead>
    	  <!-- <thead style="background-color: #00ff00; color: #ffffff;text-align: center;">
    	  
    	  </thead>
    	 <tr>
            <td colspan="2" style="background-color: #2B5979; color: #ffffff;text-align: center;">EMAIL</td>
         </tr> -->
      <tr style="background-color: #2B5979; color: #ffffff;text-align: center;" >
                <th >Range</th>
                <th >Amount</th>
            </tr>
            </thead>
            <tbody>
            <tr>
          
            <td>   <input type="number" class="form-control" id="e_range1" name="e_range1" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>  <input type="number" class="form-control" id="e_amount1" name="e_amount1"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>     <input type="number" class="form-control" id="e_range2" name="e_range2"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>     <input type="number" class="form-control" id="e_amount2" name="e_amount2"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="e_range3" name="e_range3"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            <td>    <input type="number" class="form-control" id="e_amount3" name="e_amount3"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            </tr>
             <tr>
            <td>   <input type="number" class="form-control" id="e_range4" name="e_range4" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >   </td>
            <td>     <input type="number" class="form-control" id="e_amount4" name="e_amount4" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="e_range5" name="e_range5" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
            <td>    <input type="number" class="form-control" id="e_amount5" name="e_amount5" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
            </tr>

            </tbody>
        </table>
        </div>
         </div>
          </div>
           </div>
         
        
           <div class="table-responsive  col-md-4" > 
        <div id="app">
         <div class="panel panel-default">
  <div class="panel-heading">APP</div>
   <div class="panel-body">
     <div class="form-group">
     <label class="control-label col-sm-4 col-xs-12" >Free Count</label>
                        <div class="col-sm-6 col-xs-10 " >  
                         	 
		                 <input type="number" class="form-control" id="a_freecount" name="a_freecount" onkeypress='return event.charCode >= 48 && event.charCode <= 57' >
	              
	               </div>
	               </div>
        <table id="rAmt"  width="100%"  class="table table-bordered col-md-12"  cellspacing="50" border=2>
    	 <thead>
    	  <!-- <thead style="background-color: #00ff00; color: #ffffff;text-align: center;">
    	  
    	  </thead>
    	 <tr>
            <td colspan="2" style="background-color: #2B5979; color: #ffffff;text-align: center;">APP</td>
         </tr> -->
      <tr style="background-color: #2B5979; color: #ffffff;text-align: center;" >
                <th >Range</th>
                <th >Amount</th>
            </tr>
            </thead>
            <tbody>
            <tr>
          
            <td>   <input type="number" class="form-control" id="a_range1" name="a_range1" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>  <input type="number" class="form-control" id="a_amount1" name="a_amount1"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>     <input type="number" class="form-control" id="a_range2" name="a_range2"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>     <input type="number" class="form-control" id="a_amount2" name="a_amount2"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="a_range3" name="a_range3"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            <td>    <input type="number" class="form-control" id="a_amount3" name="a_amount3"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            </tr>
             <tr>
            <td>   <input type="number" class="form-control" id="a_range4" name="a_range4" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >   </td>
            <td>     <input type="number" class="form-control" id="a_amount4" name="a_amount4" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="a_range5" name="a_range5" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
            <td>    <input type="number" class="form-control" id="a_amount5" name="a_amount5" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
            </tr>

            </tbody>
        </table>
        </div>
        </div>
        </div>
        </div>
 <div class="table-responsive  col-md-4" > 
           <div id="all">
            <div class="panel panel-default">
  <div class="panel-heading"></div>
   <div class="panel-body">
         <div class="form-group">
     <label class="control-label col-sm-4 col-xs-12" >Free Count</label>
                        <div class="col-sm-6 col-xs-10 " >  
                         	 
		                 <input type="number" class="form-control" id="freecount" name="freecount" onkeypress='return event.charCode >= 48 && event.charCode <= 57' >
	              
	               </div>
	               </div>
        <table id="all_Media"  width="100%"  class="table table-bordered col-md-12"  cellspacing="50" border=2>
    	 <thead>
    	  
      <tr style="background-color: #2B5979; color: #ffffff;text-align: center;" >
                <th >Range</th>
                <th >Amount</th>
            </tr>
            </thead>
            <tbody>
            <tr>
          
            <td>   <input type="number" class="form-control" id="range1" name="range1" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>  <input type="number" class="form-control" id="amount1" name="amount1"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>     <input type="number" class="form-control" id="range2" name="range2"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>     <input type="number" class="form-control" id="amount2" name="amount2"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="range3" name="range3"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            <td>    <input type="number" class="form-control" id="amount3" name="amount3"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            </tr>
             <tr>
            <td>   <input type="number" class="form-control" id="range4" name="range4" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >   </td>
            <td>     <input type="number" class="form-control" id="amount4" name="amount4" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="range5" name="range5" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
            <td>    <input type="number" class="form-control" id="amount5" name="amount5" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
            </tr>

            </tbody>
        </table>
        </div>
        </div>
        </div>
        </div>
     </div> 

    
    </div>

	               <div id = "backhidden1">
   
  <div id="abc1" >
  <div style="background-color:white;">
  <button type="button"  id="close1" onclick="div_close1()"  name="action" class="btn btn-primary"  value="close" style="background-color:#2B5979;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button>
<div class="wrap1">
<div id="nethu3">	
	<div  id="mapping1">	
      <table class="head"    width="100%" class="table  table-bordered table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">		
						
						<thead>
					  <tr style="background-color: #2B5979; color: #ffffff;text-align: center;">
						  <th width="18.5%" style="padding:5px;"><font color='white'>CURRENCY</font></th>
						  <th  width="50%" style="padding:5px;"><font color='white'>DESCRIPTION</font></th>
						    </tr>
						    </thead>
					</table>
					<div class="inner_table" style="background-color:white;" id="nethu2"  >
					<!-- <div id="load" style="background-color:white;" > -->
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
			 
 	 <!-- <div id="ajax" style="background-color:white;">
			 <div id="mapping">
			   <table>
			
			   </table>
			 </div>
    </div> -->
			     <!-- <div id="ajaxerror" style="background-color:white;">
			 <table >
			 <tr>
			 <td>
			 <input type="text"  id="mapped" name="mapped" style="text-align:center;width:100%;color:red;" readonly>
			 </td>
			 </tr>
          </table>
    </div>  -->
			 
			 </div>
			 </div>
			 </div>
  </div>
  </div>
  
  
    <div id = "backhidden2">
  <div id="abc5" >
  <div style="background-color:white;">
  <button type="button"  id="close2" onclick="div_close2()"  name="action" class="btn btn-primary"  value="close" style="background-color:#2B5979;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button>
<div class="wrap">
    <table class="head" class=" table table-bordered table-responsive" cellspacing="0" border=2>
						
						
					  <tr>
						  <th style="text-align:center;background-color:#2B5979;color:#ffffff;padding:5px;">Charge Class</th>
					
						    </tr>
					</table>
        <div class="inner_table">		 
			
 <table>
   <c:choose>
 <c:when test="${not empty chgclslist}"> 
					 	 <c:forEach var="screen" items="${chgclslist}">
       
						    <tr>
						   <td style="text-align:center;">
        <input type='text' class='chargeclass1' value="${screen}" id="chargeclass1" style="padding-left:5px;width:100%;" readonly />   
          
          </td>		  
				</tr>
					
					</c:forEach>
			</c:when>
				<c:otherwise>
			
					 <tr>
			 <td>
			 <input type="text"  id="" name="" value="No Data Available" style="text-align:center;width:100%;color:red;" readonly>
			 </td>
			 </tr>
			
			</c:otherwise>
			</c:choose>
			 </table>
			 </div> 
			 
			 </div>
			 </div>
  </div>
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
$("a.Charg").addClass('active'); 
$("a.Charge_Details").addClass('active'); 			
	    		 	
});
</script>
</body>
</html>
