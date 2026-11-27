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
<title>Alert Management Systemhello</title>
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
<link rel="stylesheet" href="//code.jquery.com/ui/1.12.1/themes/base/jquery-ui.css"> 
  <script src="https://code.jquery.com/ui/1.12.1/jquery-ui.js"></script>  
<!-- Graph JavaScript -->
<script src="js/d3.v3.js"></script>
<script src="js/rickshaw.js"></script>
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
	min-width: 100%;
}

.wrap table {
		min-width: 100%;
	table-layout: fixed;
}

 table tr td {
	padding: 1px;
	border: 1px solid #eee;
/* 	width: 100px; */
	word-wrap: break-word;
	align : left;
} 
.inner_table table tr td {
    padding-left: 2px;
	border: 1px solid black;
	word-wrap: break-word;
	text-align : left;
} 
.inner_table {
	min-width: 100%;
height: 205px;
	overflow-y:auto;
	 overflow-x:scroll;
}

.ui-datepicker{
        margin-top: 265px;
    }	 
		
</style>
	<script type="text/javascript">
	
	$(document).ready(function(){
		
		 $(window).keydown(function(event){
			    if(event.keyCode == 13) {	
			      event.preventDefault();
			      return false;
			    }
			  });
		
		$("#lov").hide();
		$("#S").hide();
		$("#back1").hide();
		$("#save").hide();
		
		$('#RECORD_STAT').attr('disabled',true);
		
	  var q1=document.getElementById("nback").value;
		
		if(q1=="backvalue")
			{
			$("#back1").show();
			$("#back").hide();
			
			}  
		
			
		
			
		
		$('#allTextBox').find('input, text').attr('readonly',true);
		
		
		$('#TextBox').find('input, text').attr('readonly',true);
		
		document.getElementById("address").readOnly =true;
		
		document.getElementById("next_contact_date").disabled =true;
	  	
		  
		  var p5=document.getElementById("previous_c").value;
		   var p6=document.getElementById("next_c").value;
		   var p7=document.getElementById("latest_c").value;
		   var p8=document.getElementById("initial_c").value; 
		   var p9=document.getElementById("id").value; 
		   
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
	    
		    
		
		    $('#previous').click(function(){
		    	
		    	if(q1=="backvalue")
		    		{
		    		window.location="noncustomerfetch?id="+p5+"~0";
		    		}
		    	else
		    		{
		    	
		  		      window.location="noncustomerfetch?id="+p5;
		    		}
		    	
		  	 });
		    
		  	 $('#next').click(function(){
		  		
		  		 if(q1=="backvalue")
	    		{
	    		window.location="noncustomerfetch?id="+p6+"~0";
	    		}
		  		else
		  	    { 
		   		window.location="noncustomerfetch?id="+p6;
		  	    }
		  	    
		   	 });
		  	 
		  	 $('#latest').click(function(){
		  		
		  		if(q1=="backvalue")
	    		{
	    		window.location="noncustomerfetch?id="+p7+"~0";
	    		}
		  		else
		  	    { 
		   		window.location="noncustomerfetch?id="+p7;
		  	    }
		  	    
		   	 });
		  	 
		   	 $('#initail').click(function(){
		   		
		   		if(q1=="backvalue")
	    		{
	    		window.location="noncustomerfetch?id="+p8+"~0";
	    		}
		   		else
		   		{ 
		    		window.location="noncustomerfetch?id="+p8;
		   		}
		   		
		    		
		    	 }); 
		   	 
		   	var val=document.getElementById("query1").value;
		   	var p=document.getElementById("copy_val").value;
		  	   var p1=document.getElementById("auth_val").value;
		  	   var p2=document.getElementById("del").value;
		  	   var p3=document.getElementById("update").value;
		  	   
			  if(val=="query1"){
				  if(p==1){

	 	   				
	 	   				 $("#copy").show();
	 	   			    			 }
				   else
		   			  {
		   			 $("#copy").hide();
		   			  }
		   		  if(p1==1){
		   			  
		   			   
		   			  $("#authorize").show(); 
		   		   }else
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
			}
			  
			  $('#copy').click(function(){
				 //to clear label values
				  document.getElementById("sl").innerHTML = "";
				 
				  $('#TextBox').find('input, text').attr('readonly',false);
				 
				  $("#back1").hide();
				  $("#save").hide();
				  $("#copy").hide();
				  $("#S").show();
				  $("#back").show();
				  $("#modify").hide();
				  $("#authorize").hide();
		    	  $("#okd").hide();
		    	  $("#gridd").hide();
				  $('#allTextBox').find('input, text').attr('readonly',false); 
				  document.getElementById("address").readOnly =false;
				  $("#custno").attr('readonly',true);
				  document.getElementById("custno").value="";
				  $('#RECORD_STAT').attr('disabled',false);
				  
				  document.getElementById("RECORD_STAT").value="O";
				
				   
				 $('#RECORD_STAT').attr('disabled',true);
				 
				 document.getElementById("next_contact_date").disabled =false;
				 
				 
				  
				  
			  });
			  
			  $('#modify').click(function(){
				  
			   	//to clear label values	
				   document.getElementById("sl").innerHTML = "";
			   	
				   $('#TextBox').find('input, text').attr('readonly',false);
			    		
			    		 $("#modify").hide();
			    		 $("#delete").hide();
			    		 $("#okd").hide(); 
			    		 $("#authorize").hide();
			    		 $("#back").show();
			    		 $("#S").hide();
			    		 $("#save").show();
			    		 $("#back1").hide();
			    		 $("#copy").hide();
			    		 
			    		 $("#gridd").hide(); 
			    		 $("#initail").hide(); 
			    		 $("#previous").hide();
			    		 $("#next").hide(); 
			    		 $("#latest").hide(); 
			    		 
			    		 $('#allTextBox').find('input, text').attr('readonly',false); 
			    		 document.getElementById("address").readOnly =false;
			    		 
			    	 	$("#custno").attr('readonly',true);
			    	 	$("#email").attr('readonly',true);
			    	 	$("#mobile").attr('readonly',true);
			    	 	    	
			    	 	$('#RECORD_STAT').attr('disabled',false);
			    	 	document.getElementById("next_contact_date").disabled =false;
			    	 	
			    	 	   
			    	 });
			  
			  
			
			 
			 //in popup version.mod num displaying in front end,custno in back end
			 $(okd).click(function(){
		    		
		    	
		    		var custno=document.getElementById("custno").value;
		    		
		    	   	 
		    	       $.get('ver_mod1', {
		    	    	  id:custno
		    	    	
		    	       	
		    	       }, function(response) {
                        
		    	       var select = $('#multi_del');
		    	       select.find('option').remove();
		    	       $('<option>').val("").text("Select The Version Mod").appendTo(select);
		    	       
		    	         $.each(response, function(index, value) {
		    	        	 $('<option>').val(value.custno).text(value.version).appendTo(select);
		    	     });
		    	       });
		    	  });
			  
			 
			 //here we are passing custno,mod_no and version_no
			 $("#OK").click(function(){
				 
				 
		    	   	var custno=$("#multi_del").val();
		    	   	
		    	   	
		    	  
		    	  
		    	    if(custno!=''){
		    	     
		    	   		window.location="noncustomer_fetch_delete?grplist="+custno;  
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
	
		    


function div_close4()
{
	
	$("#backhidden4").fadeOut(200);
	document.getElementById('abcdefg').style.display = "none";
	 $("html").removeClass("htmlcss");
	return true;
}

function div_show4() {
	$("#backhidden4").fadeTo(200, 1); 
	document.getElementById('abcdefg').style.display = "block";
	 $("html").addClass("htmlcss");
	return true;

	}
function AvoidSpace(event) {
    var k = event ? event.which : window.event.keyCode;
    if (k == 32) return false;
}

$( function() {

    $( "#next_contact_date" ).datepicker({
    numberOfMonths: 2,dateFormat:'dd/mm/yy',
    autoclose: true
   
   
  } );
    
    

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
         <div class="row">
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
		<form  method="POST" action="noncustomer_fetch_save" class="form-horizontal" onsubmit="return validation();">
  <nav class="navbar-static-top screenhead"  >
     <br>
<h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Prospects Details</h3>
  
  <div class="row">
  <div class="btn-group col-xs-12">
  
  <button type="button"  id="back"   name="back"   onclick="location.href='noncustomers'"  class="btn btn-primary"  style="border-radius:5px;">Cancel</button>
  
  <button type="button"  id="back1"   name="back1"   onclick="location.href='noncustomer_summary'"  class="btn btn-primary"  style="border-radius:5px;">Back</button>

 <input type="submit"  id="S"  onsubmit="greeter()"  name="action" class="btn btn-primary" value="Save" style="margin-left:5px;border-radius:5px;"/> 
 <button type="submit"  id="save"  onclick="return mySave1();"  name="action" class="btn btn-primary"  value="modify"  style="margin-left:5px;">Save</button>
 <button type="button"  id="copy"   name="action" class="btn btn-primary"   style="margin-left:5px;border-radius:5px;">Copy</button>
  <button type="button"  id="modify"   name="action" class="btn btn-primary"  style="margin-left:5px;border-radius:5px;" >Modify</button>
   <input type="submit"  id="authorize"   name="action" class="btn btn-primary" value="Authorize" style="margin-left:5px;border-radius:5px;" />
   <button type="button"  id="okd"  onclick="div_show4()"  name="action" class="btn btn-primary" value="Delete" style="margin-left:5px;border-radius:5px;" >Delete</button>
   
<label style="color:green;padding-top:7px;font-size:16px;" class="control-label" id="sl">&nbsp;${save}</label>   
   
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
 
 <div class="form-group">
  <label class=" control-label col-sm-2 col-xs-12">Prospect ID<label style="color: red;padding-left:3px;"></label></label>
<div class="col-sm-3 col-xs-10">
<input type="text" class="form-control"  name="custno"  id="custno"  value="${custid}"  readonly  >
</div>

<div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;"> 
    </div> 


   <label class="control-label col-sm-2 col-xs-12" >Prospect Name<label style="color: red;padding-left:3px;">*</label></label>
       <div class="col-sm-3 col-xs-10" >
     <input type="text" class="form-control"  name="name"  id="name"  value="${custname}" required onkeyup="this.value = this.value.toUpperCase();" > 
</div>
</div>
<div class="form-group">

 <label class=" control-label  col-sm-2 col-xs-12" for="maturity_date" >
 Email<label style="color: red;padding-left:3px;">*</label>
</label>

   <div class="col-sm-3 col-xs-10">
     <input type="email" class="form-control"  name="email"  id="email"  value="${custemail}" required   >
      </div>
      
      <div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;"> 
    </div>  
      <label class=" control-label col-sm-2 col-xs-12" for="maturity_date"  >
 Mobile NO<label style="color: red;padding-left:3px;">*</label>
 </label>
   
       
       <div class="col-sm-3 col-xs-10" >
     <input type="text" class="form-control"  name="mobile"  id="mobile"  value="${custmobile}" required  >
     </div>
     
     </div>
    
    
 
 <div class="form-group">
 <label class="control-label col-sm-2 col-xs-12" for="maturity_date"   >
 Remarks</label>

    <div class="col-sm-3 col-xs-10">
    <input type="text" class="form-control"  name="remarks"  id="remarks"  value="${custremarks}" >
      </div>
      
   <div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;"> 
    </div>   
   
<c:choose>
    <c:when test="${status=='C'}">
     <!--  <div class="form-group"> -->
  <label class=" control-label col-sm-2 col-xs-12" >Record Status</label>

    <div class="col-sm-3 col-xs-10" >
  <select class="form-control" name="RECORD_STAT" id="RECORD_STAT">
  <option value="O" >Open</option>
<option value="C" selected>Close</option>

</select>
  </div>
    
 <!-- </div> -->
        <br />
    </c:when>
      <c:when test="${status=='O'}">
      <!-- <div class="form-group"> -->
  <label class="control-label col-sm-2 col-xs-12" >Record Status </label>

    <div class="col-sm-3 col-xs-10" >
  <select class="form-control" name="RECORD_STAT" id="RECORD_STAT">
  <option value="O" selected >Open</option>
<option value="C" >Close</option>

</select>
  </div>
    
 <!-- </div> -->
        <br />
    </c:when>    
    <c:otherwise>
      <!--  <div class="form-group"> -->
  <label class="control-label col-sm-2 col-xs-12">Record Status </label>

    <div class="col-sm-3 col-xs-10" >
  <select class="form-control" name="RECORD_STAT" id="RECORD_STAT">
  <option value="O" selected >Open</option>
<option value="C" >Close</option>

</select>
  </div>
    
 <!-- </div> -->
        <br />
    </c:otherwise>
</c:choose> 
</div>
<div class="form-group">
  <label class=" control-label col-sm-2 col-xs-12" for="maturity_date"   >
Address<label style="color: red;padding-left:3px;">*</label></label>

    <div class="col-sm-3 col-xs-10">
     <textarea type="text" class="form-control" id="address" name="address" required>${custaddress}</textarea>
      </div>
 </div>

 
    </div>
</div>
<br><br>
<h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Relationship Manager Details</h3>
  
  <div class="form-group">
 <label class="control-label col-sm-2 col-xs-12" for="maturity_date" >
Relationship Manager<label style="color: red;padding-left:3px;">*</label>
</label>

   <div class="col-sm-3 col-xs-10">
     <input type="text" class="form-control"  name="rm_name"  id="rm_name"  value="${rmname}" required onkeyup="this.value = this.value.toUpperCase();"  >
      </div> 
   <div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;"> 
    </div>  
        <label class="control-label  col-sm-2 col-xs-12 " for="maturity_date"  >
 Mobile NO<label style="color: red;padding-left:3px;">*</label>
 </label>
 
       <div class="col-sm-3 col-xs-10" >
     <input type="number" class="form-control" onkeypress="return event.charCode >= 48 && event.charCode <= 57"  name="rm_mobile"  id="rm_mobile"  value="${rmmobile}" required   >
     </div>
</div> 
   <div class="form-group">
        <label class="control-label  col-sm-2 col-xs-12 " for="maturity_date"  >
 Next Contact Date<label style="color: red;padding-left:3px;"></label>
 </label>
 
  <div class="col-sm-3 col-xs-10">
     <input type="text" class="form-control"  name="next_contact_date"  id="next_contact_date"  value="${rmnd}" onkeypress="return false" autocomplete="off" >
      </div> 
     
      <div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;"> 
    </div>  
 
        <label class="control-label  col-sm-2 col-xs-12 " for="maturity_date"  >
 RM-Email<label style="color: red;padding-left:3px;">*</label>
 </label>
 
        <div class="col-sm-3 col-xs-10">
     <input type="email" class="form-control"  name="rm_email"  id="rm_email"  value="${rmemail}" required  >
      </div> 
    
  </div>
  
  <br><br>

 
 
  
  
    <div id="backhidden4">
  <div id="abcdefg">
 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close4()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;"><i class="fa fa-times" ></i></button> </div>
    
     <div class="row " style="padding-left:50px;padding-right:50px;"> 
    <div class="col-xs-12" >
      <div class="form-group" style = "text-align:center;" >
     
       <label class="" for="pwd" style="color:white;">Version Mod</label>
 <br>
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
    <button type = "button"  name="action" value="Ok" id="OK" class = "btn btn-primary" style="padding-left:29px;padding-right:29px;" >Ok</button> 
      </div>
      </div>
      
      </div>
     
      </div>
      </div>
  </div>
  <div class="table-responsive " id="gridd">
			<table class=" table table-bordered col-md-12" cellspacing="0" border=1	width="100%" style="overflow-x: auto;">
				<thead>
					<tr
						style="overflow-x: auto; background-color: #2B5979; color: #ffffff;">
					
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
			<td>${auth_stat1}</td>
			<td>${version_mod1}</td>
			<td>${maker}</td>
			<td>${maker1}</td>
			<td>${checker}</td>
			<td>${maker2}</td>
			</tr>
			<tr></tr>
				</tbody>
			</table>
			
					<tr>                                   
                   <td colspan="4" style="align:right;">
             <br>
             
   <button type="button"  id="initail"  name="action" class="btn btn-primary"    value="First" ><<</button>
   <button type="button"  id="previous"  name="previous" class="btn btn-primary"    value="previous" ><</button>
   <button type="button"  id="next"  name="next" class="btn btn-primary" value="next"   >></button>
   <button type="button"  id="latest"  name="action" class="btn btn-primary"    value="Last" >>></button>
                  
                   
     </td>
                   
                                                             
</tr> 
			</div>
  
  
  <input type="hidden" id="autoclick" name="autoclick"  value="${LOV}">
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
             
               <input type="hidden" id="smsalert1" name="smsalert1"  value="${smsalert}"/>
                 <input type="hidden" id="emailalert1" name="emailalert1"  value="${emailalert}"/>
             
              <input type="hidden" id="app1" name="app1"  value="${appalert}"/>
              
                 
             
             
               <input type="hidden" id="chk11" name="chk11" />
               <input type="hidden" id="chk12" name="chk12" />
              <input type="hidden" id="promoid" name="promoid"  value="${promoid}" />
                  <input type="hidden" id="originalid" name="originalid"  value="${originalid}" />
                    <input type="hidden" id="auth_stat2" name="auth_stat2"  value="${auth_stat2}" />
              
            <input type="hidden" id="acctype" name="acctype"  value="${accountclass}"/>
               
               <input type="hidden" id="grou" name="grou"   value="${group1}"/>
 <input type="hidden" id="a" name="a"  value="${AT}">
   <input type="hidden" id="c" name="c"  value="${CP1}">
   <input type="hidden" id="cr" name="cr"  value="${CR}">
   <input type="hidden" id="up" name="up"  value="${UP}">
   <input type="hidden" id="de" name="de"  value="${DE}">
   <input type="hidden" id="vi" name="vi"  value="${VI}">
   
   
   
      <input type="hidden" class="form-control" id="query1" value="${query1}" name="query">  
       <input type="hidden" class="form-control" id="previous_c" value="${previous}" name="previous_c">
	  <input type="hidden" class="form-control" id="next_c" value="${next}" name="next_c">
	   <input type="hidden" class="form-control" id="latest_c" value="${latest_id}" name="previous_c">
	  <input type="hidden" class="form-control" id="initial_c" value="${initial_id}" name="next_c">     
	  
	  
	   <input type="hidden" id="id" name="id" value="${id}">
	   <input type="hidden" class="form-control" id="query1" value="${query1}" name="query">
	   <input type="hidden" class="form-control" id="auth_val" value="${auth1}" name="auth_val">
	  <input type="hidden" class="form-control" id="copy_val" value="${copy}" name="copy_val">
	   <input type="hidden" class="form-control" id="del" value="${del}" name="del">
	   <input type="hidden" class="form-control" id="update" value="${update}" name="update">
	   
	   <input type="hidden" class="form-control" id="searched_id" value="${searched_id}" name="searched_id">
	   
	   <input type="hidden" class="form-control" id="nback" value="${bshow}" name="nback">
	   
	   <input type="hidden" class="form-control" id="astat" value="${astat}" name="astat">
	   
	   
	    
               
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
    	    	
    	     	$("a.NonCustomers").addClass('active'); 
    	    	$("a.NonCustomersDetails").addClass('active'); 
	    	    		});
	    	    		</script>
	
	
</body>
</html>
