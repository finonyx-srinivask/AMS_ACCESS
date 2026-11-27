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
	
	
	
	
	
	
	
	var sepcheck=document.getElementById("sep_check").value;
	
	  var email_Alert = document.getElementById("email_Alert1").value;
	  
	  var sms_Alert = document.getElementById("sms_Alert1").value;
	  
	  var app_Alert = document.getElementById("app_Alert1").value;
//alert(email_Alert+"email_Alert"+sms_Alert+"sms_Alert"+app_Alert+"app_Alert");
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
		
		 setTimeout(function(){  document.getElementById("freq").value =k; }, 600);
		}
	});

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
	  var chrgtypeT =	document.getElementById("chrgtypeT").value;
	   var chrgtypeS = document.getElementById("chrgtypeS").value;
	   var chrgtypeF =	document.getElementById("F1").value;
	   var chrgtypeP = document.getElementById("P1").value;
	   
	   document.getElementById("separatecharges").disabled = true;
		 document.getElementById("sms_Alert").disabled = true;
		 document.getElementById("email_Alert").disabled = true;
		 document.getElementById("app_Alert").disabled = true;
		 document.getElementById("freq").disabled = true; 
		/*  document.getElementById("F").disabled = true;
		 document.getElementById("P").disabled = true; */
		 document.getElementById("chargebasis").disabled = true;
		 document.getElementById("chargetype").disabled = true;
		

	   if(chrgtypeT != "")
		   {

		   document.getElementById("chargetype").checked = true;
		   }
	   else
		   {

		   document.getElementById("chargetype").checked = true;
		   }
	   
	   if(chrgtypeF != "")
	   {
		   document.getElementById("chargebasis").checked = true;

	   }
   else
	   { 	  
	   document.getElementById("chargebasis").checked = true;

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
	 $('input[type="text"]').attr("readonly", true);
	 $('input[type="number"]').attr("readonly", true);
	 $('select').attr("readonly", true);
	 document.getElementById("chargetype").disabled = true;
	
	 var p=document.getElementById("copy_val").value;
	   var p1=document.getElementById("auth_val").value;
	   var p2=document.getElementById("del").value;
	   var p3=document.getElementById("update").value;
	   var p5=document.getElementById("previous_c").value;
	   var p6=document.getElementById("next_c").value;
	   var p7=document.getElementById("latest_c").value;
	   var p8=document.getElementById("initial_c").value; 
	   var p9=document.getElementById("id").value; 
	   var bshow = document.getElementById("bshow").value;
	   
	   if(p == 1)
		 {
		 $("#copy").show();
		 }
	 else 
	 {
	 $("#copy").hide();
	 }
	 
	 if(p1==1)
		 {
		
		 $("#authorize").show();
		 }
	 else 
		 {
		 $("#authorize").hide();
		 }
	
	 if(p2==1)
	 {
		
	 $("#delete1").show();
	 }
else 
	 {
	 $("#delete1").hide();
	 }
	 
	if(p3==1)
	 {
		
	 $("#modify").show();
	 }
else 
	 {
	 $("#modify").hide();
	 }
	   
	$('#previous').click(function(){
		
	 if(bshow=="backvalue"){
			 window.location="ChargeDetailsFecth?id="+p5+"~0";
		 }
		 else{ 
			 window.location="ChargeDetailsFecth?id="+p5;
		 } 
	 });
	 $('#next').click(function(){
	 if(bshow=="backvalue"){
			 window.location="ChargeDetailsFecth?id="+p6+"~0";
		 }
		 else{ 
			 window.location="ChargeDetailsFecth?id="+p6; 
	 } 
		
		 
	 });
	 $('#Last').click(function(){
	 if(bshow=="backvalue"){
			 window.location="ChargeDetailsFecth?id="+p7+"~0";
		 }
		 else{ 
				window.location="ChargeDetailsFecth?id="+p7;
		  } 
	
		 
	 });
	 
	 $('#First').click(function(){
	 if(bshow=="backvalue"){
			 window.location="ChargeDetailsFecth?id="+p8+"~0";
		 }
		 else{ 
		window.location="ChargeDetailsFecth?id="+p8;
		 }  
	 });	
 var return_back = document.getElementById("Fetch").value;
var comp_val = "Fetch";

if(return_back == comp_val){
            
	 
	    	if(return_back == "Fetch")
		{
	    		document.getElementById('lov').style.display = "none";
	    		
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
		if(p7 == p9){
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
		$("#save").hide();
		 $("#S").hide();
   	 $("#back").show();
    	 $("#form4").show();
		
		document.getElementById("record_stat").disabled = true;    
		$('#modify').click(function(){
			 document.getElementById("success").innerHTML = "";
			 document.getElementById("error").innerHTML = "";
			  $('input[type="text"]').attr("readonly", false);
			 $('input[type="number"]').attr("readonly", false);
			 $('input').attr("onfocusout", false); 
			 $('select').attr("disabled", false);
			 $('select').attr("readonly", false);
		 	 document.getElementById("currency").readOnly = true;
			 document.getElementById("chargeclass").readOnly = true; 
 
			 document.getElementById("chargetype").disabled = false;
			 document.getElementById("chargebasis").disabled = false;
			 document.getElementById("sms_Alert").disabled = false;
			 document.getElementById("email_Alert").disabled = false;
			 document.getElementById("app_Alert").disabled = false;
			 document.getElementById("freq").disabled = false;
			document.getElementById("separatecharges").readOnly = true; 
			  
			 /* $("#lov").show(); */
				$("#save").show();
				$("#back").show();
				$("#back1").hide();
				 $("#qy").hide();
				$("#n").hide();
				$("#q").hide();
				$("#S").hide();
				$("#copy").hide();
				$("#modify").hide();
				$("#authorize").hide();
				$("#delete1").hide();
				$("#delete2").hide();
			 
		 });
		$('#copy').click(function(){
			
		
			$("#chargeclass").focusout(function(){
				var cls = document.getElementById('chargeclass').value;	
		 		/* alert(cls+'.....cls....'); */
		 		var curr = document.getElementById('currency').value;	
		/*  	 	alert(curr+".....curr"); */
			 $.get('chgclscurrency', { 
				 chgcls:cls,
				 chgcur:curr
		       }, function(response) {
		    	   var select = $('#nethu2');
		    	   select.find('td').remove();
		    	   if(response=="Charge class already exists please check Enter Query"){
			    		alert("Charge class already exists");
			    		 document.getElementById('chargeclass').value = '';
			
			    		 $("#backhidden1").fadeOut(200);
			 			document.getElementById('abc1').style.display = "none";
			 			 $("html").removeClass("htmlcss");
			 			 
			
			 			$('#chargeclass').focus(); // Return to same input focus element
			    		 
			    	}
		    	   else if(response=="")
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
			 
			 document.getElementById("success").innerHTML = "";
			 document.getElementById("error").innerHTML = "";
			/*  $('input[type="text"]').attr("readonly", false);  */
			 $('input[type="number"]').attr("readonly", false);
			 $('select').attr("disabled", false);
			 $('select').attr("readonly", false);
			 document.getElementById("chargeclass").readOnly = false; 
		 	 document.getElementById("currency").readOnly = true;
			 /* document.getElementById("Tier").disabled = false;
			 document.getElementById("Slab").disabled = false;
			 document.getElementById("F").disabled = false;
			 document.getElementById("P").disabled = false; */
			 document.getElementById("chargetype").disabled = false;
			 document.getElementById("chargebasis").disabled = false;
			 document.getElementById("sms_Alert").disabled = false;
			 document.getElementById("email_Alert").disabled = false;
			 document.getElementById("app_Alert").disabled = false;
			 document.getElementById("freq").disabled = false;
			 document.getElementById("separatecharges").disabled = false;
			 document.getElementById("chargeclass").value="";
			 
			 $("#record_stat option[value='C']").remove();
			 
			 
			 $("#lov").show();
			 $("#lov1").hide();
			 $("#back1").hide();
			 $("#form4").hide();
			 $("#form5").hide();
				$("#save").hide();
				$("#back").show();
				 $("#qy").hide();
				$("#n").hide();
				$("#q").hide();
				$("#S").show();
				$("#copy").hide();
				$("#modify").hide();
				$("#authorize").hide();
				$("#delete1").hide();
				$("#delete2").hide();
		});
		
		$('#authorize').click(function(){
			$("#save").hide();
			$("#back").show();
			 $("#back1").hide();
			 $("#qy").hide();
			$("#n").hide();
			$("#q").hide();
			$("#S").hide();
			$("#copy").hide();
			$("#modify").hide();
			$("#authorize").hide();
			$("#delete1").hide();
			$("#delete2").hide();
			$("#l_view").hide();	

			 $('select').attr("disabled", false);
		
			 document.getElementById("chargetype").disabled = false;
			 document.getElementById("chargebasis").disabled = false;
			 document.getElementById("sms_Alert").disabled = false;
			 document.getElementById("email_Alert").disabled = false;
			 document.getElementById("app_Alert").disabled = false;
			 document.getElementById("freq").disabled = false;
			 document.getElementById("separatecharges").disabled = false;
			}); 
		
		
		$('#delete1').click(function(){
			
			 var chgclsid = document.getElementById("chargeclass").value;
			 var chgcur = document.getElementById("currency").value;
		  /*   var gid = document.getElementById("groupname").value;		
		    document.getElementById("gid").value = gid; */
	/* 	    alert(chgclsid); */
				$.post('multigrp_del_charge', {
					chgclsid:chgclsid,
					chgcur:chgcur
					}, function(response) {
					var select = $('#multi_del');
					select.find('option').remove();
					$('<option>').val("").text("Select The Version Mod").appendTo(select);
					$.each(response, function(index, value) {
					 $('<option>').text(value).appendTo(select);
					 

					});
					
					
					}); 
			
		
			}); 
		
		 $('#back').click(function(){
	  		 
			 
		  		window.location="Charge";
		  	 });
		   if(bshow=="backvalue"){
			  
				 $("#back1").show();
				  $("#back").hide();
			    }
		   else{
			    $("#back1").hide();
		   }
		
		}
	    	
	 
	  
	    	
	    	
}


$("#OK").click(function(){
   	
	
	var vermod=$("#multi_del").val();
   	var chargename=document.getElementById("chargeclass").value;
   var curr=document.getElementById("currency").value;
   
   
   		
  
  //alert("vermod**"+vermod+"cname***"+chargename+"curr**"+curr);
   	
    if(vermod!=''){
     
   		window.location="charge_fetch_delete?vermod="+vermod+"~"+chargename+"~"+curr;  
    }
    else {
    	alert("Select the Version and Mod for deletion");
    	return false;
    }
});


 
});

$(function() {		
	
	 $('form').submit(function(e) {
		
		 
		 $("#loaderHidden").fadeTo(200, 1); 
   		document.getElementById('loader').style.display = "block";
			 
	 });
	 
	 
	 
	 
});


function chargeCurrency()
{
	
	$("#backhidden1").fadeTo(200, 1); 
	document.getElementById('abc1').style.display = "block";
	  $("html").addClass("htmlcss");
	return true;
	}
	
	
function mySave()
{
	return mySaveChargevalidation();
	}
	
function mySave1()
{
 var result = mySaveChargevalidation();
/* alert(result); */
	if(result === undefined || result == true )
		{
		 document.getElementById("separatecharges").disabled = false;
	return true;
		}
	else{
		return false;
	}
	}
function div_close1()
{
	$("#backhidden1").fadeOut(200);
	document.getElementById('abc1').style.display = "none";
	 $("html").removeClass("htmlcss");
	return true;
}
function div_show() {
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
function alphaOnly(event) {
	  var key = event.keyCode;
	  return ((key >= 65 && key <= 90) || key == 8);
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
	   
	    $('.currency1').click(function(e){
			var val = $(this).closest('tr').find('.currency1').val();
			 document.getElementById("currency").value=val;
			
			$("#backhidden1").fadeOut(200);
			document.getElementById('abc1').style.display = "none";
			 $("html").removeClass("htmlcss");
			 
			});
	   
	});
	
function AvoidSpace(event) {
    var k = event ? event.which : window.event.keyCode;
    if (k == 32) return false;
}

</script>
<script>


function enableTextBox1() {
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
<!-- <script>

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
</script> -->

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
 <%--         <div class = "container-fluid">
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
		<form  method="post" action="ChargeCreationFetch" class="form-horizontal" >
		  <nav class="navbar-static-top screenhead"  >
		     <br>
 <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Charge Details</h3>
  <input type="hidden" id="Fetch" value="${Fetch}">
 <input type="hidden" class="form-control" id="update" value="${update}" name="update">
	        <input type="hidden" class="form-control" id="copy_val" value="${copy}" name="copy_val">
	   <input type="hidden" class="form-control" id="del" value="${del}" name="del">
	   <input type="hidden" class="form-control" id="auth_val" value="${auth}" name="auth_val">
	     <input type="hidden" class="form-control" id="previous_c" value="${previous}" name="previous_c">
	  <input type="hidden" class="form-control" id="next_c" value="${next}" name="next_c">
	   <input type="hidden" class="form-control" id="latest_c" value="${latest_id}" name="previous_c">
	  <input type="hidden" class="form-control" id="initial_c" value="${initial_id}" name="next_c">
	    <input type="hidden" class="form-control" id="chrgtypeT" value="${chrgtypeT}" name="chrgtypeT">
	      <input type="hidden" class="form-control" id="chrgtypeS" value="${chrgtypeS}" name="chrgtypeS">
	      <input type="hidden" class="form-control" id="F1" value="${F1}" name="F1">
	      <input type="hidden" class="form-control" id="P1" value="${P1}" name="P1">
	      
	       <input type="hidden" id="id" name="id" value="${id}">
	       <input type="hidden" id="vmno" name="vmno" value="${vmno}">
	        <input type="hidden" class="form-control" id="bshow" value="${bshow}" name="bshow">
	         <input type="hidden" id="availgroup" value="" name = "availgroup" >
	         <input type="hidden" id="rangevali" value="" name = "rangevali" >
	         <input type="hidden" class="form-control" id="sms_Alert1" value="${sms_alert}" name="sms_Alert1">
	          <input type="hidden" class="form-control" id="email_Alert1" value="${email_alert}" name="email_Alert1">
	         <input type="hidden" class="form-control" id="app_Alert1" value="${app_alert}" name="app_Alert1">
	         <input type="hidden" class="form-control" id="freq1" value="${charge_frequency}" name="freq1">
	         
	         <input type="hidden" class="form-control" id="sep_check" value="${sep_check}" name="sep_check">
	         
	         
	         
		 <div class="row">
		<div class="btn-group col-sm-12">
<button type="button"  id="back"   name="action" class="btn btn-primary"  value = "Back" >Cancel</button> 
     <button type="button"  id="back1"   name="back1"  onclick="location.href='Charge_summary'" class="btn btn-primary" >Back</button>
    <button type="submit"  id="S"   onclick="return mySave();" name="action" class="btn btn-primary" value="Save" style="margin-left:5px;" >Save</button>
   <button type="submit"  id="save"  onclick="return mySave1();"  name="action" class="btn btn-primary"  value="modify"  style="margin-left:5px;">Save</button>
   <button type="button"  id="copy"   name="action" class="btn btn-primary"   style="margin-left:5px;">Copy</button>
  <button type="button"  id="modify"     name="action" class="btn btn-primary"  style="margin-left:5px;">Modify</button>
   <input type="submit"  id="authorize"  name="action" class="btn btn-primary" value="Authorize" style="margin-left:5px;"/>
   <button type="button"  id="delete1" onclick="div_show()"  name="action" class="btn btn-primary"  value="delete" style="margin-left:5px;">Delete</button>
<label style="color:green;padding-top:7px;font-size:16px;" id="success" class="control-label">&nbsp;${success}</label>
<label style="color:red;padding-top:7px;font-size:16px;" id="error" class="control-label">&nbsp;${error}</label>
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
                         <%-- <input type="text" class="form-control" id="chargeclass" name="chargeclass"  onkeyup="this.value = this.value.toUpperCase();" value="${chgcls}"  onfocusout="myFunc()"  onkeypress="return AvoidSpace(event);" required>	 --%> 
		                 <input type="text" class="form-control" id="chargeclass" name="chargeclass"  onkeyup="this.value = this.value.toUpperCase();" value="${chgcls}"  onkeypress="return AvoidSpace(event);" required> 
	               </div>

				 <div class="col-sm-1 col-xs-2  LoVicon" style="margin-left:-25px;" >  
                  <a style="display:inline-block;padding-top:5px;" id="lov1" class="lov_Data1" ><img src="images/Lov.gif" width="22px" onclick="chargeClass()" ></img></a>
 	                  </div> 
                     <%--  <label class="control-label col-sm-2 col-xs-12" >Free Count</label>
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

	               <label class="control-label col-sm-2 col-xs-12" >Frequency<label style="color: red;padding-left:10px;">*</label></label>
	               <div class="col-sm-3 col-xs-10 " > 
	               <select class="form-control" name="freq" id="freq"  >
	                  
                    <option value="D">Daily</option>
                    <option value="M">Monthly</option>
                    <option value="Q">Quarterly</option>
                    <option value="H">Half Yearly</option>
                    <option value="Y">Yearly</option>
                    </select>
	               
	               </div>
	          


<!-- 
                    <div class="col-sm-3 col-xs-10">
 <select class="form-control" name="record_Stat" id="record_stat" required>
 <option value="O"  >Open</option>
</select>
</div> -->
	               </div>
	                    
	
	       <div class="row form-group" >
    
     <div class="col-sm-3 col-xs-10" > 
<label  class="control-label checkbox-inline"><input  type="checkbox"   name="separatecharges" value="separate" id="separatecharges" OnClick="enableTextBox1();"   />Separate Charges </label>
</div>
</div>	

                   <div class="row form-group" >
       <label class="control-label col-sm-2 col-xs-12" >Media</label>
     <div class="col-sm-3 col-xs-10" > 
<label  class="control-label checkbox-inline"><input  type="checkbox" name="sms_Alert" value="S" id="sms_Alert" OnClick="enableTextBox1();"/>SMS</label>
	

<label  class="control-label checkbox-inline"><input type="checkbox" name="email_Alert" value="E" id="email_Alert" OnClick="enableTextBox1();"/>Email</label> 


<label  class="control-label checkbox-inline"><input type="checkbox" name="app_Alert" value="A" id="app_Alert" OnClick="enableTextBox1();"/>App</label>

											</div>	   
	               
	               </div>
	               
	               <div class="row form-group">
	               <label class="control-label col-sm-2 col-xs-12" >Charge Basis</label>
	               <div class="col-sm-3 col-xs-10 " > 
	               <select class="form-control" name="chargebasis"   id="chargebasis">
	                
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
	          
	               <!-- <div class="row form-group">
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
                    <input type="radio" name="TS"  value="T" id="Tier" onclick="document.getElementById('Slab').checked = false" >Tier
                  </label>
                  </div>
                  <div class="col-sm-2 col-xs-10 " > 
                      <label class="control-label radio-inline">
                    <input type="radio" name="TS"  value="S" id="Slab" onclick="document.getElementById('Tier').checked = false">Slab
                  </label>
                  <br>
                  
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
		</form>
		
		<form id = 'form4' class="form-horizontal" action="" method="post"> 
   <div  class ="table-responsive " >
   <table class="table table-bordered col-md-12" width="100%" cellspacing="0" border=2>
            <thead>
            <tr style="overflow-x:hidden;background-color:#2B5979;color:white;">
                <th>Auth Status</th>
                 <th >Version</th>
                  <th >Maker</th>
                  <th >Maker Date Stamp</th>
                  <th >Checker</th>
                  <th >Checker Date Stamp</th>
                
                </tr>
            </thead>
            <tbody>
               <c:choose>
               <c:when test="${not empty createrid}">
                <tr >                                   
                    <td > ${auth_stat} </td> 
                    <td> ${vmno} </td>
                     <td>${createrid}</td> 
                      <td> ${created_date}</td>
                    <td> ${Checker}</td>
                     <td>${authorized_date}</td>
                                                                 
</tr>  
 <tr></tr>
</c:when>
<c:otherwise>

 <tr>                                   
                    <td colspan="6" align = "center" ><b> No data Available </b> </td>
                
                                                                 
</tr> 

</c:otherwise>
</c:choose>
</tbody>
</table>

 <tr style="border:none !important;">             
   <td style="width:100%;border:none !important;"> 
    <br>  
   <button type="button"  id="First"  name="action" class="btn btn-primary"   value="First" style="margin-left:5px;" ><<</button>
   <button type="button"  id="previous"  name="action" class="btn btn-primary"   value="previous" ><</button>
   <button type="button"  id="next"  name="action" class="btn btn-primary" value="next"   >></button>
   <button type="button"  id="Last"  name="action" class="btn btn-primary"   value="Last" >>></button>
  </td> 
                                                                 
</tr>  
        
    </div>

	   </form>  
		
		 <form id = "backhidden4" class="form-horizontal" method="post" action="ChargeCreationFetch">
<div id="abcdefg" >
 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close4()"  name="action" class="btn btn-primary"  value="close" style="float:right;"><i class="fa fa-times" ></i></button> </div>
 <input type="hidden" class="form-control" id="chargeclass5" name="chargeclass"  value="${chgcls}" >
<input type="hidden" class="form-control" id="currency5" name="currency" value="${currency}"  >
  <br>
   <c:choose>
   <c:when test="${vmno != ''}"> 
   
   <div class="row " style="padding-left:50px;padding-right:50px;"> 
    <div class="col-sm-12" >
    <div class="form-group" style = "text-align:center;" >
     
       <label class="" for="pwd" style="color:white;">Version Mod</label>
        </div>
        <div class="form-group" >
      <div class="">          
          <select class="form-control" id="multi_del" name="multi_del" required >
         
      </select>
      </div>
   </div>
     <div class="form-group">
    <div class="" style = "text-align:center;" >
    <br> 
    <button type = "button" id="OK" name="action" value="Ok"  class = "btn btn-primary" style="padding-left:29px;padding-right:29px;">Ok</button> 
      </div>
      </div>
      </div>
   </div>

    </c:when>
     <c:otherwise>
     <div class="row " style="padding-left:50px;padding-right:50px;"> 
    <div class="col-sm-12" >
    <div class="form-group" style = "text-align:center;" >
     
       <label class="" for="pwd" style="color:white;">Version Mod</label>
        </div>
        <div class="form-group" >
      <div class="">          
          <select class="form-control" id="multi_del" name="multi_del" required>
          <option value="">Select the Version Mod</option>    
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
   
       
    
     </c:otherwise>
   </c:choose>
    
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
