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
	
	var sepcheck=document.getElementById("sep_check").value;
	
	  var chrgtypeT =	document.getElementById("chrgtypeT").value;
	   var chrgtypeS = document.getElementById("chrgtypeS").value;
	   
	   var chrgtypeF =	document.getElementById("F1").value;
	   var chrgtypeP = document.getElementById("P1").value;
	   
	   var email_Alert = document.getElementById("email_Alert1").value;
		  
		  var sms_Alert = document.getElementById("sms_Alert1").value;
		  
		  var app_Alert = document.getElementById("app_Alert1").value;

		  var freq = document.getElementById("freq1").value;
		  
		  $(function () {

				var k=$('#chrgtypeS').val();
				if(k != "" && k != null)
				{
				
				 setTimeout(function(){  document.getElementById("chargetype").value =k; }, 600);
				}
			});
			$(function () {

				var k=$('#chrgtypeT').val();
				if(k != "" && k != null)
				{
				
				 setTimeout(function(){  document.getElementById("chargetype").value =k; }, 600);
				}
			});
			
			
			$(function () {

				var k=$('#F1').val();
				if(k != "" && k != null)
				{
				
				 setTimeout(function(){  document.getElementById("chargebasis").value =k; }, 600);
				}
			});
			$(function () {

				var k=$('#P1').val();
				if(k != "" && k != null)
				{
				
				 setTimeout(function(){  document.getElementById("chargebasis").value =k; }, 600);
				}
			});
			
		  $(function () {

				var k=$('#freq1').val();
				if(k != "" && k != null)
				{
					//alert(k);
				 setTimeout(function(){  document.getElementById("freq").value =k; }, 600);
				}
			});


	   
	   document.getElementById("F").disabled = true;
		 document.getElementById("P").disabled = true;
		 document.getElementById("sms_Alert").disabled = true;
		 document.getElementById("email_Alert").disabled = true;
		 document.getElementById("app_Alert").disabled = true;
		 document.getElementById("freq").disabled = true;
/* 	   alert(chrgtypeT);
	   alert(chrgtypeS); */
	   if(chrgtypeT != "")
	   {
/* 	   alert(chrgtypeT+"in"); */
	   /* document.getElementById("Tier").checked = true; */
	   document.getElementById("chargetype").checked = true;
	   }
   else
	   {
/* 	   alert(chrgtypeS+"in ele"); */
	  /*  document.getElementById("Slab").checked = true; */
	   document.getElementById("chargetype").checked = true;
	   }
   
   if(chrgtypeF != "")
   {
	   document.getElementById("chargebasis").checked = true;
   /* document.getElementById("F").checked = true;
   document.getElementById("P").checked = false; */
   }
else
   { 	  
   document.getElementById("chargebasis").checked = true;
  /*  document.getElementById("P").checked = true;
   document.getElementById("F").checked = false; */
   }
   $("#email").hide();
   $("#sms").hide();
   $("#app").hide();
   
   if(sepcheck == "ALL")
	   {
	   if(sms_Alert=="S")
	   {
	   document.getElementById("sms_Alert").checked = true;
	   }
	   
	   if(email_Alert == "E")
	   {
	   document.getElementById("email_Alert").checked = true;
	   } 
	   
	   if(app_Alert=="A")
	   {
	   document.getElementById("app_Alert").checked = true;
	   }
	   
	   
	   
	   }
   
   if(sepcheck != "ALL")
	   {
	   document.getElementById("separatecharges").checked = true;
   
	   if(email_Alert == "E")
	   {
	   document.getElementById("email_Alert").checked = true;
	   $("#email").show();
       $("#all").hide();
	   }    
	   
	   if(sms_Alert=="S")
		   {
		   document.getElementById("sms_Alert").checked = true;
		   $("#sms").show();
           $("#all").hide();
		   }
	   
	   if(app_Alert=="A")
	   {   
	   document.getElementById("app_Alert").checked = true;
	   $("#app").show();
       $("#all").hide();
	   }
	   
	   
	   }
	   
	   
	 $("#lov").hide();
	 $("#lov1").hide();
	 $("#save").hide();
	 $("#S").hide();
	 $("#back").hide();
	 $("#qy").hide();

	 var return_back = document.getElementById("Fetch").value;
	 var comp_val4="Fetch";
	   var p2=document.getElementById("del").value;
	   var p5=document.getElementById("previous_c").value;
	   var p6=document.getElementById("next_c").value;
	   var p7=document.getElementById("latest_c").value;
	   var p8=document.getElementById("initial_c").value; 
	   var p9=document.getElementById("id").value; 
	    $("#delete2").hide();
	    
		 if(p2==1)
		 {
		 
		 $("#delete2").show();
		 }
	   $('#previous').click(function(){
			window.location="ChargeDeleteFecth?id="+p5;
			
			 
		 });
		 $('#next').click(function(){
			window.location="ChargeDeleteFecth?id="+p6;
			 
		 });
		 $('#Last').click(function(){
			window.location="ChargeDeleteFecth?id="+p7;
			 
		 });
		 $('#First').click(function(){
			window.location="ChargeDeleteFecth?id="+p8;
			 
		 });	
	 if(return_back == comp_val4){
/* 		 document.getElementById("success").innerHTML = "";
		 document.getElementById("error").innerHTML = ""; */
		 $('input[type="text"]').attr("readonly", true);
		 $('input[type="number"]').attr("readonly", true);
		 $('select').attr("disabled",true);
		/*  document.getElementById("Tier").disabled = true;
		 document.getElementById("Slab").disabled = true;
		 document.getElementById("F").disabled = true;
		 document.getElementById("P").disabled = true; */
		 document.getElementById("chargetype").disabled = true;
		 document.getElementById("chargebasis").disabled = true;
		 document.getElementById("sms_Alert").disabled = true;
		 document.getElementById("email_Alert").disabled = true;
		 document.getElementById("app_Alert").disabled = true;
		 document.getElementById("separatecharges").disabled = true;
		  if(p5!=''){
			   $("#previous").removeAttr("disabled")
			    $("#First").removeAttr("disabled")
		  }
			    else{
			    	 $("#previous").attr('disabled','disabled');  
   			    $("#First").attr('disabled','disabled');
			    }
	if(p6!=''){
		$("#next").removeAttr("disabled")
	   $("#Last").removeAttr("disabled")
		   }else{
			   $("#next").attr('disabled','disabled');  
			   $("#Last").attr('disabled','disabled'); 
		   }
	if(p7!=''){
		if(p7==p9){
			 $("#Last").attr('disabled','disabled');  
			 $("#next").attr('disabled','disabled');  
			
		}else{
			$("#next").removeAttr("disabled")
		   $("#Last").removeAttr("disabled")
		}
		   }else{
			   $("#next").attr('disabled','disabled');  
			   $("#Last").attr('disabled','disabled'); 
		   }
	 $("#back").show();
	 $("#form5").show();
	
	
				$('#delete2').click(function(){

					$("#back").show();
					 document.getElementById("success").innerHTML = "";
					 document.getElementById("error").innerHTML = ""; 
					 $('input[type="text"]').attr("readonly", false);
					 $('input[type="number"]').attr("readonly", false);
					 $('select').attr("disabled",true);
					 /* document.getElementById("Tier").disabled = false;
					 document.getElementById("Slab").disabled = false;
					 document.getElementById("F").disabled = false;
					 document.getElementById("P").disabled = false; */
					 document.getElementById("chargetype").disabled = false;
					 document.getElementById("chargebasis").disabled = false;
					 document.getElementById("sms_Alert").disabled = false;
					 document.getElementById("email_Alert").disabled = false;
					 document.getElementById("app_Alert").disabled = false;
					 
					/*  document.getElementById("inputgroupid").disabled = false;	 */		
					
					 
					
				});
				 $('#back').click(function(){
			  		 
			  		 
				  		window.location="Charge?";
				  	 });
	 }
	 
	 
});

function chargeCurrency()
{
	
	$("#backhidden1").fadeTo(200, 1); 
	document.getElementById('abc1').style.display = "block";
	return true;
	}
function div_close1()
{
	$("#backhidden1").fadeOut(200);
	document.getElementById('abc1').style.display = "none";
	return true;
}
function alphaOnly(event) {
	  var key = event.keyCode;
	  return ((key >= 65 && key <= 90) || key == 8);
	};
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
	});
	
	
	
$(function() {		
	
	 $('form').submit(function(e) {
		 
		 $("#loaderHidden").fadeTo(200, 1); 
   		document.getElementById('loader').style.display = "block";
		 
		 
	 });
	 
	 
	 
	 
});
	
	
</script>
<style>

 table#all_Media{
    max-width:300px;
    border-collapse: collapse;
    float: left;
    margin-right: 5%;
   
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
</style>

</head>
<body>
<div id="wrapper">
         <!-- Navigation -->
           <jsp:include page="/WEB-INF/pages/head.jsp"/>
             <!-- Navigation -->
        <div id="page-wrapper">
<%--          <div class = "container-fluid">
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
		<form  method="post" action="ChargeDelete" class="form-horizontal" >
		  <nav class="navbar-static-top screenhead"  >
		     <br>
 <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Charge Details</h3>
         <input type="hidden" class="form-control" id="previous_c" value="${previous}" name="previous_c">
	  <input type="hidden" class="form-control" id="next_c" value="${next}" name="next_c">
	   <input type="hidden" class="form-control" id="latest_c" value="${latest_id}" name="previous_c">
	  <input type="hidden" class="form-control" id="initial_c" value="${initial_id}" name="next_c">
	  <input type="hidden" class="form-control" id="searched_id" value="${searched_id}" name="searched_id">
	  <input type="hidden" id="id" name="id" value="${id}">
	   <input type="hidden" class="form-control" id="del" value="${del}" name="del">
 <input type="hidden" id="Fetch" value="${Fetch}">
   <!--   <input type="hidden" class="form-control"  name="modify1"  id="modify1"> -->
     	    <input type="hidden" class="form-control" id="chrgtypeT" value="${chrgtypeT}" name="chrgtypeT">
	      <input type="hidden" class="form-control" id="chrgtypeS" value="${chrgtypeS}" name="chrgtypeS">
		      <input type="hidden" class="form-control" id="F1" value="${F1}" name="F1">
	      <input type="hidden" class="form-control" id="P1" value="${P1}" name="P1">
	       <input type="hidden" class="form-control" id="sms_Alert1" value="${sms_alert}" name="sms_Alert1">
	          <input type="hidden" class="form-control" id="email_Alert1" value="${email_alert}" name="email_Alert1">
	         <input type="hidden" class="form-control" id="app_Alert1" value="${app_alert}" name="app_Alert1">
	         <input type="hidden" class="form-control" id="freq1" value="${charge_frequency}" name="freq1">
	         
	          <input type="hidden" class="form-control" id="sep_check" value="${sep_check}" name="sep_check">
	         
	        
<input type="hidden" id="Fetch5" value="${Fetch5}">
 <input type="hidden" id="vmno" name="vmno" value="${vmno}">
		 <div class="row">
		<div class="btn-group col-sm-12">
 <button type="button"  id="back"   name="action" class="btn btn-primary"  value = "Back" >Cancel</button>
 <button type="submit"  id="delete2"   name="action" class="btn btn-primary"  value="Delete" style="margin-left:5px;">Delete</button> 
<label style="color:green;padding-top:7px;font-size:16px;" id="success" class="control-label">&nbsp;${success}</label>
<label style="color:red;padding-top:7px;font-size:16px;" class="control-label">&nbsp;${error}</label>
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
		<div class="row form-group">
						
                      <label class="control-label col-sm-2 col-xs-12" >Charge Class<label style="color: red;padding-left:10px;">*</label></label>
                        <div class="col-sm-3 col-xs-10 " >  
                         	 
		                 <input type="text" class="form-control" id="chargeclass" name="chargeclass"  onkeyup="this.value = this.value.toUpperCase();" value="${chgcls}" required>
	               </div>

				 <div class="col-sm-1 col-xs-2  LoVicon" style="margin-left:-25px;" >  
                  <a style="display:inline-block;padding-top:5px;" id="lov1" class="lov_Data1" ><img src="images/Lov.gif" width="22px" onclick="chargeClass()" ></img></a>
 	                  </div> 
                      <%-- <label class="control-label col-sm-2 col-xs-12" >Free Count</label>
                        <div class="col-sm-3 col-xs-10 " >  
                         	 
		                 <input type="number" class="form-control raf" id="freecount" name="freecount" onkeypress='return event.charCode >= 48 && event.charCode <= 57' value="${freecount}" >
	              
	               </div> --%>
	                <c:choose>
   <c:when test="${RecorStat=='C'}">
     
 <label class=" control-label col-sm-2 col-xs-12">Record Status </label>

   <div class="col-sm-3 col-xs-10">
 <select class="form-control" name="record_Stat" id="record_stat" required>
 <option value="C" selected>Close</option>
 <option value="O" >Open</option>


</select>
 </div>
   

   </c:when>
     <c:when test="${RecorStat=='O'}">
     
 <label class=" control-label col-sm-2 col-xs-12">Record Status </label>

   <div class="col-sm-3 col-xs-10">
 <select class="form-control" name="record_Stat" id="record_stat" required>
 <option value="O" selected >Open</option>
<option value="C" >Close</option>

</select>
 </div>
 
   </c:when>    
   <c:otherwise>

 <label class=" control-label col-sm-2 col-xs-12">Record Status </label>

   <div class="col-sm-3 col-xs-10">
 <select class="form-control" name="record_Stat" id="record_stat" required>
 <option value="O"  >Open</option>


</select>
 </div>

     
   </c:otherwise>
</c:choose>
	               </div>
	               
	               

	               	<div class="row form-group">
						
                      <label class="control-label col-sm-2 col-xs-12" >Currency<label style="color: red;padding-left:10px;">*</label></label>
                        <div class="col-sm-3 col-xs-10 " >  
		                 <input type="text" class="form-control" id="currency" name="currency" value="${currency}" required >
	                    </div>
	                     <div class="col-sm-1 col-xs-2  LoVicon" style="margin-left:-25px;" >  
	                 <a style="display:inline-block;padding-top:5px;" id="lov" class="lov_Data" ><img src="images/Lov.gif" width="22px" onclick="chargeCurrency()" ></img></a>
	                  </div> 
 <label class="control-label col-sm-2 col-xs-12" >Frequency</label>
	               <div class="col-sm-3 col-xs-10 " > 
	               <select class="form-control" name="frequency" id="freq"  >
	                  
                    <option value="D">Daily</option>
                    <option value="M">Monthly</option>
                    <option value="Q">Quarterly</option>
                    <option value="H">Half Yearly</option>
                    <option value="Y">Yearly</option>
                    </select>
	               
	               </div>
	               </div>
	          
	              <!--  <div class="row form-group">
	               
	               </div> -->
	               
	               <div class="row form-group" >
    
     <div class="col-sm-3 col-xs-10" > 
<label  class="control-label checkbox-inline"><input  type="checkbox"   name="separatecharges" value="separate" id="separatecharges" OnClick="enableTextBox1();"   />Separate Charges </label>
</div>
</div>	
	               
                   <div class="row form-group" >
       <label class="control-label col-sm-2 col-xs-12" >Media</label>
     <div class="col-sm-3 col-xs-10" > 
<label  class="control-label checkbox-inline"><input  type="checkbox" name="sms_Alert" id="sms_Alert" OnClick="enableTextBox1();"/>SMS</label>
	

<label  class="control-label checkbox-inline"><input type="checkbox" name="email_Alert" id="email_Alert" OnClick="enableTextBox1();"/>Email</label> 


<label  class="control-label checkbox-inline"><input type="checkbox" name="app_Alert" id="app_Alert" OnClick="enableTextBox1();"/>App</label>

											</div>	   
	          </div>
	          <div class="row form-group">
	               <label class="control-label col-sm-2 col-xs-12" >Charge Basis</label>
	               <div class="col-sm-3 col-xs-10 " > 
	               <select class="form-control" name="chargebasis"   id="chargebasis"   >
	                
	                 <option value="">Please select </option>
                    <option name="FP"  value="F" id="F" checked>Fee
                   <option name="FP"  value="P" id="P" checked>Per Transaction
                    </select>
	               
	               </div>  
	               </div>
	               <div class="row form-group">
	               <label class="control-label col-sm-2 col-xs-12" >Charge Type</label>
	               <div class="col-sm-3 col-xs-10 " > 
	               <select class="form-control" name="chargetype"   id="chargetype">
	                
	                 <option value="">Please select </option>
                   <option name="TS"   value="T" id="Tier"  checked>Tier
                    <option name="TS"  value="S" id="Slab" checked>Slab
                    </select>
	               
	            </div>  
	            </div> 
	              <!--  <div class="row form-group">
	               <label class="control-label col-sm-2 col-xs-12" >Charge Type</label>
	               <div class="col-sm-3 col-xs-10 " > 
	                      <label class="control-label radio-inline">
                    <input type="radio" name="F"   value="F" id="F" onclick="document.getElementById('P').checked = false" checked>Fee
                  </label>
                  	                     <label class="control-label radio-inline">
                    <input type="radio" name="P"   value="P" id="P" onclick="document.getElementById('F').checked = false" >Per Transaction
                  </label>
                  <br>
	                    <label class="control-label radio-inline">
                    <input type="radio" name="TS"  value="T" id="Tier" onclick="document.getElementById('Slab').checked = false" >Tier
                  </label>
                  </div>
                  <div class="col-sm-2 col-xs-10 " > 
                      <label class="control-label radio-inline">
                    <input type="radio" name="TS"  value="S" id="Slab" onclick="document.getElementById('Tier').checked = false">Slab
                  </label>
                  </div>
    </div> -->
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
                         	 
		                 <input type="number" class="form-control" id="s_freecount" name="s_freecount" value ="${s_freecount}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' >
	              
	               </div>
	               </div>
    	 <table id="rAmt"  width="100%"  class="table table-bordered col-md-12"  cellspacing="0" border=2>
    	 <thead>
    	  
      <tr style="background-color: #2B5979; color: #ffffff;text-align: center;" >
                <th >Range</th>
                <th >Amount</th>
            </tr>
            </thead>
            <tbody>
            <tr>
          
            <td>   <input type="number" class="form-control" id="s_range1" name="s_range1" value="${s_range1}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>  <input type="number" class="form-control" id="s_amount1" name="s_amount1"  value="${s_amount1}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>     <input type="number" class="form-control" id="s_range2" name="s_range2"  value="${s_range2}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>     <input type="number" class="form-control" id="s_amount2" name="s_amount2"  value="${s_amount2}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="s_range3" name="s_range3" value="${s_range3}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            <td>    <input type="number" class="form-control" id="s_amount3" name="s_amount3"  value="${s_amount3}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            </tr>
             <tr>
            <td>   <input type="number" class="form-control" id="s_range4" name="s_range4" value="${s_range4}" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >   </td>
            <td>     <input type="number" class="form-control" id="s_amount4" name="s_amount4"  value="${s_amount4}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="s_range5" name="s_range5" value="${s_range4}" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
            <td>    <input type="number" class="form-control" id="s_amount5" name="s_amount5"  value="${s_amount4}" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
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
                         	 
		                 <input type="number" class="form-control" id="e_freecount" name="e_freecount" value ="${e_freecount}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' >
	              
	               </div>
	               </div>
        <table id="rAmt"  width="100%"  class="table table-bordered col-md-12"  cellspacing="50" border=2>
    	  <thead>
    	
      <tr style="background-color: #2B5979; color: #ffffff;text-align: center;" >
                <th >Range</th>
                <th >Amount</th>
            </tr>
            </thead>
            <tbody>
            <tr>
          
            <td>   <input type="number" class="form-control" id="e_range1" name="e_range1" value="${e_range1}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>  <input type="number" class="form-control" id="e_amount1" name="e_amount1" value="${e_amount1}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>     <input type="number" class="form-control" id="e_range2" name="e_range2" value="${e_range2}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>     <input type="number" class="form-control" id="e_amount2" name="e_amount2" value="${e_amount2}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="e_range3" name="e_range3" value="${e_range3}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            <td>    <input type="number" class="form-control" id="e_amount3" name="e_amount3" value="${e_amount3}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            </tr>
             <tr>
            <td>   <input type="number" class="form-control" id="e_range4" name="e_range4" value="${e_range4}" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >   </td>
            <td>     <input type="number" class="form-control" id="e_amount4" name="e_amount4" value="${e_amount4}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="e_range5" name="e_range5" value="${e_range5}" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
            <td>    <input type="number" class="form-control" id="e_amount5" name="e_amount5" value="${e_amount5}" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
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
                         	 
		                 <input type="number" class="form-control" id="a_freecount" name="a_freecount" value ="${a_freecount}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' >
	              
	               </div>
	               </div>
        <table id="rAmt"  width="100%"  class="table table-bordered col-md-12"  cellspacing="50" border=2>
    	 <thead>
      <tr style="background-color: #2B5979; color: #ffffff;text-align: center;" >
                <th >Range</th>
                <th >Amount</th>
            </tr>
            </thead>
            <tbody>
            <tr>
          
            <td>   <input type="number" class="form-control" id="a_range1" name="a_range1" value="${a_range1}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>  <input type="number" class="form-control" id="a_amount1" name="a_amount1"  value="${a_amount1}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>     <input type="number" class="form-control" id="a_range2" name="a_range2"  value="${a_range2}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>     <input type="number" class="form-control" id="a_amount2" name="a_amount2" value="${a_amount2}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="a_range3" name="a_range3"  value="${a_range3}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            <td>    <input type="number" class="form-control" id="a_amount3" name="a_amount3" value="${a_amount3}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            </tr>
             <tr>
            <td>   <input type="number" class="form-control" id="a_range4" name="a_range4" value="${a_range4}" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >   </td>
            <td>     <input type="number" class="form-control" id="a_amount4" name="a_amount4" value="${a_amount4}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="a_range5" name="a_range5" value="${a_range5}" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
            <td>    <input type="number" class="form-control" id="a_amount5" name="a_amount5" value="${a_amount5}" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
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
                         	 
		                 <input type="number" class="form-control" id="freecount" name="freecount" value="${freecount}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' >
	              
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
          
            <td>   <input type="number" class="form-control" id="range1" name="range1" value="${range1}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>  <input type="number" class="form-control" id="amount1" name="amount1" value="${amount1}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>     <input type="number" class="form-control" id="range2" name="range2" value="${range2}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            <td>     <input type="number" class="form-control" id="amount2" name="amount2" value="${amount2}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="range3" name="range3" value="${range3}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            <td>    <input type="number" class="form-control" id="amount3" name="amount3" value="${amount3}"  onkeypress='return event.charCode >= 48 && event.charCode <= 57' >  </td>
            </tr>
             <tr>
            <td>   <input type="number" class="form-control" id="range4" name="range4" value="${range4}" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >   </td>
            <td>     <input type="number" class="form-control" id="amount4" name="amount4" value="${amount4}" onkeypress='return event.charCode >= 48 && event.charCode <= 57' > </td>
            </tr>
             <tr>
            <td>    <input type="number" class="form-control" id="range5" name="range5" value="${range5}" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
            <td>    <input type="number" class="form-control" id="amount5" name="amount5" value="${amount5}" onkeypress='return event.charCode >= 48 && event.charCode <= 57'  >  </td>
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
    <table class="head1" class=" table table-bordered table-responsive" cellspacing="0" border=2>
						
						
					  <tr>
						  <th style="text-align:center;background-color:#2B5979;color:#ffffff;padding:5px;">Currency</th>
					
						    </tr>
					</table>
        <div class="inner_table1">		 
			
 <table>
   <c:choose>
 <c:when test="${not empty currency}"> 
					 	 <c:forEach var="screen" items="${currency}">
       
						    <tr >
						   <td style="text-align:center;">
        <input type='text' class='currency1' value="${screen}" id="currency1" style="padding-left:5px;width:100%;" readonly/>   
          
          </td>		  
				</tr>
					
					</c:forEach>
			</c:when>
			</c:choose>
			 </table>
			 </div> 
			 
			 </div>
			 </div>
  </div>
  </div>
		</form>
		<form id = 'form5' class="form-horizontal" action="ChargeDelete" method="post">

   <div class ="table-responsive">
                <table class="table table-bordered col-md-12" cellspacing="0" border=2>
            <thead  >
            <tr style="overflow-x:hidden;background-color:#2B5979;color:white;">
                <th class="col-sm-1" id = "left" scope="col">Auth Status</th>
                 <th class="col-sm-1" id = "left" scope="col">Version</th>
                  <th class="col-sm-1" id = "left" scope="col">Maker</th>
                  <th class="col-sm-1" id = "left" scope="col">Maker Date Stamp</th>
                  <th class="col-sm-1" id = "left" scope="col">Checker</th>
                  <th class="col-sm-1" id = "left" scope="col">Checker Date Stamp</th>
                  
                
                </tr>
            </thead>
            <tbody>
               
                <c:choose>
               <c:when test="${not empty createrid}">
                <tr>                                   
                    <td > ${auth_stat} </td>
                    <td> ${vmno} </td>
                     <td>${createrid}</td> 
                      <td> ${created_date}</td>
                    <td> ${Checker}</td>
                     <td>${authorized_date}</td>
                                                                 
</tr>   
</c:when>
<c:otherwise>

 <tr>                                   
                    <td colspan="6" align = "center" ><b> No data Available </b> </td>
                
                                                                 
</tr> 

</c:otherwise>
</c:choose>
     </tbody>
        </table>
      <!--   <table> -->
 <tr style="border:none !important;">              
   <td style="width:100%;border:none !important;"> 
   <button type="button"  id="First"  name="action" class="btn btn-primary"   value="First" style="margin-left:5px;" ><<</button>
   <button type="button"  id="previous"  name="action" class="btn btn-primary"   value="previous" ><</button>
   <button type="button"  id="next"  name="action" class="btn btn-primary" value="next"   >></button>
   <button type="button"  id="Last"  name="action" class="btn btn-primary"   value="Last" >>></button>
  
                    
                    </td> 
                                                                 
</tr>   
<!--  </table> -->
                  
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
