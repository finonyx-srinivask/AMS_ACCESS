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
	$(document).ready(function(){
		
	  	   $('#form :input[type="text"]').attr("readonly", true);
	  	 
	  	   $('#form :input[type="number"]').attr("readonly", true);
	  	 $('#ROLE_ID').prop('disabled', 'disabled');
		  $('#user_status').prop('disabled', 'disabled');
		  $('#record_stat').prop('disabled', 'disabled');
		  $('#home_branch').prop('disabled', 'disabled');
		$("#OK").click(function(){
    	   	var id_delete=$("#grplist1").val();
    	  //  alert(id_delete);
    	    if(id_delete!=''){
    	     
    	   		window.location="user_details_Edit_delete?user_details_id="+id_delete;  
    	    }else{
    	    	alert("Select the Version and Mod for deletion");
    	    	return false;
    	    }

    	});
	 
			 $("#delete").click(function(){
				 var id=$("#searched_id").val();
				// alert("click");
				 
			    $.post('user_detailsdelete.web', {
		    	    id:id	
		    	    }, function(response) {
		    	    	
		    	    var select = $('#grplist1'); 
		    	    select.find('option').remove();
		    	      $('<option>').val("").text(" Select The Version Mod ").appendTo(select);
		    	      
		    		 
		    	   $.each(response, function(index, value) {
		    		  
		    		  
		    	    	  $('<option>').val(value.ids).text(value.version).appendTo(select);
		    	    	  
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
	
	
		function div_close()
		{
			$("#user").fadeOut(200);
		document.getElementById('abcdefg').style.display = "none";
		$("html").removeClass("htmlcss");
			return true;
		}
    function div_show() {
    	$("#user").fadeTo(200, 1);
    		document.getElementById('abcdefg').style.display = "block";
    		 $("html").addClass("htmlcss");
    		}
    $(document).ready(function() {

    	  $(function() {
    	 $("#delete").click(function() {
    	   $("#backhidden4").fadeTo(200, 1);
    	   $("html").addClass("htmlcss");
    	 });
    	 $("#close").click(function() {
    	   $("#backhidden4").fadeOut(200);
    	 });
    	});
    	$("#Execute").hide();
  
    	
    	  $("#auth").hide(); 
    	  $("#copy").hide();
    		 $("#delete").hide(); 
    		 $("#modify").hide();
    		   $("#align").hide();
    	  	   $("#align1").hide();
    	  	   $("#align2").hide();
    	  	   $("#save1").hide();
    	  	   $("#save").hide();
    	  	   $("#modify").hide();
    	  	   $("#delete").hide();
    	  	   $("#copy").hide();
    	  	   $("#Clear").hide();
    	  	 //  $("#back1").show();	
    	  	   $("#auth").hide();
    	  	   $("#l_view").hide();
    	  	 $("#l_view").hide();
    	  	 $("#n").hide();
    	  	 /* $("#back1").hide(); */
  		   $("#back").hide();
    	  	 
    	   
    	  	$("#Status").prop('disabled', 'disabled');
    	  	
    	  	 /* if(document.getElementById("auto").value=="Y")
    	  	 {
			  $("input[name='auto_auth']").prop('checked', true);
			  }
		   	else
			 {	
			  $("input[name='auto_auth']").prop('checked', false);
			 } */
		//	$('#auto_auth').prop('disabled', true);
    	  	   $("#execute_query").hide();
    	  	 //user_status1
    	  	document.getElementById("record_stat").value= 	document.getElementById("record_status1").value;
    	  	document.getElementById("home_branch").value= 	document.getElementById("home_branch1").value;
    	  	document.getElementById("user_status").value= 	document.getElementById("status1").value;
    	  //	document.getElementById("auto_auth").value= 	document.getElementById("auto").value;
    	 var val=document.getElementById("query1").value;
  	   var p=document.getElementById("copy_val").value;
  	   var p1=document.getElementById("auth_val").value;
  	   var p2=document.getElementById("del").value;
  	   var p3=document.getElementById("update").value;
if(p=='1'){
	
	$("#copy").show();
}else{
	$("#copy").hide();
}
  	   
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
/*    if(p8!=''){
	  // alert(p8);
	   $("#initail").show();   
	   $("#initail").attr('disabled',false);
		 
	   }else{ $("#initail").show();  
		   $("#initail").attr('disabled','disabled'); 
	   }   
	    */
	   
  	   if(val=="query1"){
  	   	
  	   		   
  	   		   if(p==1){
  	   				// alert("p loop");
  	   				// $("#back1").show();
  	   				 $("#copy").show();
  	   			    			 }
  	   		  if(p1==1){
  	   			   //alert("p1 loop");
  	   			  $("#auth").show(); 
  	   		   }
  	   	if(p2==1){
  	   		 //alert("p2 loop");	   
  	   		 $("#delete").show(); 
  	   		   }
  	   	if(p3==1){
  	   		//alert("p3 loop");	     
  	   		 $("#modify").show();
  	   	}
  	   }
	    
		   var q1=document.getElementById("nback").value;
			
			if(q1=="backvalue")
				{
				$("#back").show();
				$("#back1").hide();
				
				}
  	 $('#previous').click(function(){
  		if(q1=="backvalue")
  		window.location="User_details_Edit?id="+p5+"~0";
  		else
  			window.location="User_details_Edit?id="+p5;
  		 
  	 });
  	 $('#next').click(function(){
  		if(q1=="backvalue")
   		window.location="User_details_Edit?id="+p6+"~0";
  		else
  			window.location="User_details_Edit?id="+p6;
   		 
   	 });
  	 $('#latest').click(function(){
  		if(q1=="backvalue")
   		window.location="User_details_Edit?id="+p7+"~0";
  		else
  			window.location="User_details_Edit?id="+p7;
   		 
   	 });
   	 $('#initail').click(function(){
   		if(q1=="backvalue")
    		window.location="User_details_Edit?id="+p8+"~0";
   		else
   			window.location="User_details_Edit?id="+p8;
    		 
    	 });
   	 $('#copy').click(function(){
   		// alert("copy");
   		
   		//to clear label values
	  document.getElementById("sl").innerHTML = "";
   		
   		 $("#n").hide();
   		 $("#modify").hide();
   		 $("#delete").hide();
   		 $("#auth").hide();
   		 $("#copy").hide();
   		 $("#save").hide();
   		 
   		$("#back1").hide();
 	  	 
 	  	//$('#auto_auth').prop('disabled', false);
 	  	$("#Status").prop('disabled', false);
 	  	$("#ROLE_ID").prop('disabled', false);
 	  
 	  	   $('#form :input[type="text"]').attr("readonly", false);
 	   
 		     	
 	  	   $('#form :input[type="number"]').attr("readonly", false);
   	 });
   	
 
  	 $('#back1').click(function(){
  		 
  		 
  		window.location="user_creation";
  	 });
  	$('#auth').click(function(){
  		// alert("AUTH");
   		 $("#n").hide();
   		 $("#modify").hide();
   		 $("#delete").hide();
   		 $("#auth").hide();
   		 $("#copy").hide();
   		 $("#save").show();   		 
   			  
	  	   $('#form :input[type="text"]').attr("readonly", false);
	  	 $('#record_status').prop('disabled', false);
	  	   $('#form :input[type="number"]').attr("readonly", false);
	  
   	 });
	 $('#save').click(function(){
		
	   		 $("#n").hide();
	   		 $("#modify").hide();
	   		 $("#delete").hide();
	   		 $("#auth").hide();
	   		 $("#copy").hide();
	   		 $("#save").show();	 
	   		 $('#record_status').prop('disabled', false);
	   			  
	 	  	   $('#form :input[type="text"]').attr("readonly", false);
	 	 
	 	  	   $('#form :input[type="number"]').attr("readonly", false);
	 	
	 	  	// alert(p10);
		  	
	   	 });
	 
  	 $('#modify').click(function(){
  		 
  		//to clear label values
  		 document.getElementById("sl").innerHTML = "";
  		
  		
  		 	// $('#auto_auth').prop('disabled', false);
  			$("#back1").show();
  			$("#back").hide();
  			
  		 
  		$('#form :input[type="text"]').attr("readonly", false);
  		 $('#user_id').prop('disabled',true);
  		 $('#disabled_reason').attr("readonly", true);
		 $('#form :input[type="number"]').attr("readonly", false);
		
		  $('#ROLE_ID').prop('disabled',false);
		  $('#user_status').prop('disabled', false);
		  $('#record_stat').prop('disabled', false);
		  $('#home_branch').prop('disabled', false);
		  $("#n").hide();
 		 $("#modify").hide();
 		 $("#delete").hide();
 		 $("#auth").hide();
 		 $("#copy").hide();
 		 $("#save").show();
  	  	
  		 
  		// alert("modify");
    	 });
    	
     });
          	
    </script> 
    <script>
function myFunction() {
	//alert("hai");
	 $('#user_id').prop('disabled',false);
}

function emailvalidation(){
	 var user_email=document.getElementById("email").value;
	 var mailformat = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
		+ "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
	   
	   if(!user_email.match(mailformat) && user_email!='')  {
		 alert("Please enter the valid Email Address");
		 document.getElementById("email").value="";
        return false;
	}else{
		 return true;
	}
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
	</style>
</head>
<body>
  
 <div id="wrapper">
     <!-- Navigation -->
           <jsp:include page="/WEB-INF/pages/head.jsp"/>
             <!-- Navigation -->
        <div id="page-wrapper">
     <%--     <div class = "container-fluid">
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
  <form class="form-horizontal" action="User_details_modifying" method="post" id="form" onsubmit="myFunction()">
   <nav class="navbar-static-top screenhead"  >
     <br>
   <h3 style="background-color:#285979;color:#ffffff;">&nbsp;User Details</h3>
 
 <input type="hidden" id="id_delete" name="id_delete" />
 
  <input type="hidden" id="id" name="id" value="${id}">
  <input type="hidden" value="" name="action" id="AuthType" />
	   <input type="hidden" class="form-control" id="query1" value="${query1}" name="query">
	 <input type="hidden" id="t_status"  value="${status}" name="t_status">
  <input type="hidden" id="user_type" name="user_type" value="${user_type}">
   <input type="hidden" class="form-control" id="query" value="${query}" name="query">
	  <input type="hidden" class="form-control" id="copy_val" value="${copy}" name="copy_val">
	   <input type="hidden" class="form-control" id="del" value="${del}" name="del">
	    <input type="hidden" class="form-control" id="auth_val" value="${auth1}" name="auth_val">
	    <input type="hidden" class="form-control" id="view" value="${view}" name="view">
	     <input type="hidden" class="form-control" id="create" value="${create}" name="create">
	  <input type="hidden" class="form-control" id="update" value="${update}" name="update">
	  <input type="hidden" class="form-control" id="role" value="${role_id}" name="role">
         <input type="hidden" class="form-control" id="previous_c" value="${previous}" name="previous_c">
	  <input type="hidden" class="form-control" id="next_c" value="${next}" name="next_c">
	   <input type="hidden" class="form-control" id="latest_c" value="${latest_id}" name="previous_c">
	  <input type="hidden" class="form-control" id="initial_c" value="${initial_id}" name="next_c">
	  <input type="hidden" class="form-control" id="searched_id" value="${searched_id}" name="searched_id">
	  <input type="hidden" class="form-control" id="record_status1" value="${record_status}" name="record_status1">
	   <input type="hidden" class="form-control" id="home_branch1" value="${home_branch1}" name="home_branch1">
	    <input type="hidden" class="form-control" id="status1" value="${user_status1}" name="status1">
	      <input type="hidden" class="form-control" id="role1" value="${role1}" name="role1">
	   
 		
	  <%--  <input type="hidden" class="form-control" id="auto" value="${auto_auth}" name="auto"> --%>
 		
 		<input type="hidden" class="form-control" id="nback" value="${bshow}" name="nback">
	
	   
	   		<div class="row">
		<div class="btn-group col-sm-12">
	
        <button type="button"  id="n"  name="n" class="btn btn-primary" value="New">New</button>
		  		<button type="button"  id="back1"  name="back" class="btn btn-primary" value="Cancel" >Cancel</button>
		   <button type="button"  id="back"  onclick="location.href='user_summary'"    name="back" class="btn btn-primary"  >Back</button>
	<input type="button"  id="Execute"  name="Execute" class="btn btn-primary" value="Execute" style="margin-left:5px;">
 		<input type="submit" id="save"  name="act"  class="btn btn-primary" value="Save" style="margin-left:5px;">
 		<input type="submit" id="copy"  name="act"  class="btn btn-primary" value="Copy" style="margin-left:5px;"> 
<!--    		<input type="submit" id="save1"  name="action" class="btn btn-primary" value="Save" style="margin-left:5px;">
 -->
 <input type="button"  id="modify"  name="act" class="btn btn-primary" value="Modify" style="margin-left:5px;">
  		<input type="submit"  id="auth"  name="act" class="btn btn-primary" value="Authorize" style="margin-left:5px;">
 <input type="button"  id="delete" onclick="div_show()" name="act" class="btn btn-primary" value="Delete" style="margin-left:5px;" />
 		
 		  <%-- <label   style="color:red;padding-top:7px;font-size:16px;" class="control-label" id="sl" >&nbsp;${error}</label> --%> 
 		<label style="color:green;padding-top:7px;padding-right: 150px;font-size:16px;" class="control-label" id="sl">&nbsp;${successmessge}</label>
       
 		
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
       <div id="backhidden4">
             <div id="abcdefg">
 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;"><i class="fa fa-times" ></i></button> </div>
  <br>
        <div class="row " style="padding-left:50px;padding-right:50px;"> 
    <div class="col-sm-12" >
    <div class="form-group" style = "text-align:center;" >
     
       <label class="" for="pwd" style="color:white;">Version Mod</label>
       <br>
        </div>
        <div class="form-group" >
      <div class="">          
          <select class="form-control" id="grplist1" name="grplist1">
      </select>
      </div>
   </div>
     <div class="form-group">
    <div class="" style = "text-align:center;" >
    <br> 
    <button type = "button"  name="action" value="Ok" id="OK"  class = "btn btn-primary" style="padding-left:29px;padding-right:29px;">Ok</button> 
      </div>
      </div>
      </div>
   </div>
  </div>
  </div>
	  	
   <div class="row form-group" >
      <label class="control-label col-sm-2" for="pwd">User ID<label style="color: red;padding-left:10px;">*</label></label>
      <div class="col-sm-3" >          
       <%--  <input type="text" class="form-control" id="user_id" onkeyup="this.value = this.value.toUpperCase();" name="user_id" value="${user_id1}"  onkeypress="return AvoidSpace(event)" required> --%>
           <input type="text" class="form-control" id="user_id"  name="user_id" value="${user_id1}"  onkeypress="return AvoidSpace(event)" required>
      </div>
       <div class="col-sm-1">   
      </div>
      <label class="control-label col-sm-2" for="pwd">Name<label style="color: red;padding-left:10px;">*</label></label>
      <div class="col-sm-3" >          
        <input type="text" class="form-control" id="name"  name="name" value="${name}" required>
      </div>
    </div>
     
	   <div class=" row form-group" >
      <label class="control-label col-sm-2" for="pwd">Email<label style="color: red;padding-left:10px;">*</label></label>
      <div class="col-sm-3" >          
        <input type="text" class="form-control" id="email"  name="user_email" value="${mail}" onblur="emailvalidation()" required>
      </div>
       <div class="col-sm-1">   
      </div>
       <label class="control-label col-sm-2" for="pwd">Mobile Number<label style="color: red;padding-left:10px;">*</label></label>
      <div class="col-sm-3" >          
        <input type="number"  onkeypress="return event.charCode >= 48 && event.charCode <= 57"  class="form-control" id="mobile_no"  name="mobile_no" value="${mbl_no}" required>
      </div>
    </div>
	
     <div class="row form-group" >
      <label class="control-label col-sm-2" for="pwd">Telephone No</label>
      <div class="col-sm-3" >          
        <input type="number" onkeypress="return event.charCode >= 48 && event.charCode <= 57"   class="form-control" id="alt_mobile_no"  name="telephone_no" value="${telpn_no}">
      </div>
       <div class="col-sm-1">   
      </div>
      <label class="control-label col-sm-2" for="inputlg">Address</label>
  <div class="col-sm-3">
      <input type="text"  class="form-control" id="address"  name="address" value="${address}">
        </div>
    </div>
    
    <div class="row form-group" >
    
    
    <label class="control-label col-sm-2" for="inputlg">Status</label>
  <div class="col-sm-3">
      <select  name="user_status" id="user_status" required class="form-control"  style=" height:35px;">
      <option value="" >Select the status</option>
         <option value="E">Enable</option>
          <option value="D">Disable</option>
        </select>
        </div>
         <div class="col-sm-1">   
      </div>
     <label class="control-label col-sm-2" for="pwd">City</label>
      <div class="col-sm-3" >          
        <input type="text" class="form-control" id="city"  name="city" value="${city}">
      </div>
      
    
    </div>
   
   <div class="row form-group">
   
    <label class="control-label col-sm-2" for="inputlg">Role ID<label style="color: red;padding-left:10px;">*</label></label>
  <div class="col-sm-3">
      <select  name="user_role" id="ROLE_ID"  class="form-control"  style=" height:35px;" required>
         <option value="" >Select the Role id</option>
        </select>
        </div>
         <div class="col-sm-1">   
      </div>
     <label class="control-label col-sm-2" for="inputlg">Zipcode</label>
  <div class="col-sm-3">
      <input type="text" class="form-control" id="zipcode"  name="zipcode" value="${zipcode}">
        </div>
   
   </div> 
   
   <div class="row form-group">
     <label class="control-label col-sm-2" for="inputlg">Record Status</label>
  <div class="col-sm-3">
      <select  name="record_stat" id="record_stat" required class="form-control"  style=" height:35px;">
        <option value="" >Select the record status</option>
         <option value="O">Open</option>
          <option value="C">Close</option>
        </select>
        </div> 
   <div class="col-sm-1">   
      </div>
 <label class=" control-label col-sm-2">Disabled Reason</label>
   <div class="col-sm-3">
  <input type="text" class="form-control" id="disabled_reason"  name="disabled_reason" value="${disabled_reasn}">
 </div>
 </div>
 <div class="form-group">
   <!-- <label class=" control-label col-sm-2">Auto Auth</label>
	  <div class="col-sm-3">
      <select  name="auto_auth" id="auto_auth"  class="form-control"  style=" height:35px;">
        <option value="" >Select the auth status</option>
         <option value="Y">Yes</option>
          <option value="N">No</option>
        </select>
        </div>  -->
        <!-- <div class="col-sm-1">   
      </div> -->
         <label class="control-label col-sm-2" for="inputlg">Home Branch<label style="color: red;padding-left:10px;">*</label></label>
  <div class="col-sm-3">
      <select  name="home_branch" id="home_branch"  class="form-control"  style=" height:35px;" required>
         
        </select>
        </div>
	  </div>
   </div>
  </form>
  
  <div class="table-responsive " id="gridd">
<table class=" table table-bordered col-md-12" cellspacing="0" border=1	width="100%" style="overflow-x: auto;">
				<thead>
					<tr
						style="overflow-x: auto; background-color: #2B5979; color: #ffffff;">
                
                <th  >Auth Status</th>
                 <th  >Version</th>
                  <th  >Maker</th>
                   <th >Maker Date Stamp</th>
                  <th  >Checker</th>
                   <th  >Checker Date Stamp</th>
                
                </tr>
            </thead>
            <tbody>
               
               
                 <tr>                                   
                    <td> ${auth_status} </td>
                    <td> ${version_mod} </td>
                    <td > ${maker_ids} </td>
                    <td> ${maker_date_stamp} </td>  
                  <%--  <td> <fmt:formatDate   value = "${maker_date_stamp}" /></td> --%>
                     <td>${authorizer}</td>
                         <td>${authorizer_date_stamp}</td>    
                     <%--    <td>   <fmt:formatDate    value = "${authorizer_date_stamp}" /></td> --%>
                                                                 
</tr>  
         <tr></tr>
            </tbody>
        </table> 
 <tr>              
    
   <td colspan="4" align="left"> 
   <br>
   <button type="button"  id="initail"  name="action" class="btn btn-primary"    value="First" style="margin-left:5px;"><<</button>
   <button type="button"  id="previous"  name="previous" class="btn btn-primary"    value="previous" ><</button>
   <button type="button"  id="next"  name="next" class="btn btn-primary" value="next">></button>
   <button type="button"  id="latest"  name="action" class="btn btn-primary"    value="Last" >>></button>
     
                    
                    </td> 
                  
                                                                 
</tr>   
 
      
 </div>  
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
	    	    	
	    	     	$("a.user").addClass('active'); 
	    	     	$("a.userdetail").addClass('active'); 
	    	     	
	    	    		
	});
	    	    
	</script>
	 <script type="text/javascript">
$(function () {

	  	var f=$('#role1').val();
		var f1=$('#home_branch1').val();

		  
	   	 $.post('role_id', {

			}, function(response) {

			var select = $('#ROLE_ID');

			select.find('option').remove();

			$('<option>').val("").text("Select The Role Id").appendTo(select);
			$.each(response, function(index, value) {

			 $('<option>').val(value).text(value).appendTo(select);
			 

			});
			
			});
		 
		 $.post('home_branch', {

			}, function(response) {

			var select = $('#home_branch');

			select.find('option').remove();

			$('<option>').val("").text("Select The Home Branch").appendTo(select);
			$.each(response, function(index, value) {

			 $('<option>').val(value).text(value).appendTo(select);
			 

			});
			
			});
		       
		        setTimeout(function(){		document.getElementById("ROLE_ID").value =f;	 }, 1000);
		        setTimeout(function(){		document.getElementById("home_branch").value =f1;	 }, 1000);
 });





    </script>

    
</body>
</html>
