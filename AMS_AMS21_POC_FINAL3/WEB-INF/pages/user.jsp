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
 <meta http-equiv="X-UA-Compatible" content="IE=IE11"> 
<!-- <meta http-equiv="X-UA-Compatible" content="IE=edge">  -->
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
	
function AvoidSpace(event) {
		    var k = event ? event.which : window.event.keyCode;
		    if (k == 32) return false;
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
 $(document).ready(function(){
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
	 $("#execute_query").hide();
	 $("#save").hide();
	 $("#property_name1").hide();
	 
	 $("#back1").hide();
	 $("#modify").hide();
	 $("#copy").hide();
	 $("#delete").hide();
	 $("#Clear").hide();
	 $("#auth").hide();
	 $("#save1").hide();
	 
	 
	 
	 $('#form :input[type="text"]').attr("readonly", true);
	 $('#form :input[type="number"]').attr("readonly", true);
	  $('#ROLE_ID').prop('disabled', 'disabled');
	  $('#user_status').prop('disabled', 'disabled');
	  $('#home_branch').prop('disabled', 'disabled');
	  
	  $('#record_stat').prop('disabled', 'disabled');
	//  $('#auto_auth').attr("readonly", true);
		// $('#auto_auth').prop('disabled', 'disabled');
	  var copy_DB=$('#copy_DB').val();
	
		  var p=document.getElementById("create").value;	 
		  if(p!=''){
			   $("#new").show();  
			    
			   
		   }else{
			   $("#new").hide(); 
			  
		   }
	
	  if(copy_DB=='copy'){
		  document.getElementById("user_status").value ="E";
			 document.getElementById("record_stat").value ="O";
			 if(p!=''){
				 $("#save").show();
				 $("#back1").show(); 
			 }
		//	$('#auto_auth').prop('disabled', false);
			 $("#new").hide();
			 $("#enter_query").hide(); 
			 $('#form :input[type="text"]').attr("readonly", false);
			 $('#form :input[type="number"]').attr("readonly", false);
			 $('#disabled_reason').attr("readonly", true);
			  $('#ROLE_ID').prop('disabled',false);  
			  $('#home_branch').prop('disabled',false);  
	  }
	  
	  
	/*   $('#save').click(function(){
		  $('#auto_auth').prop('disabled', false);
	  });  */
	  
	 $('#new').click(function(){
		//alert("new");
		
		
		//to clear label values
	     document.getElementById("sl").innerHTML = "";
		
		 document.getElementById("user_status").value ="E";
		 document.getElementById("record_stat").value ="O";
		// document.getElementById("auto_auth").value ="N";
		 $("#save").show();
		 $("#back1").show();
		 $("#new").hide();
		 $("#enter_query").hide(); 
		 $('#home_branch').prop('disabled',false); 
		 
		 $('#form :input[type="text"]').attr("readonly", false);
		 $('#form :input[type="number"]').attr("readonly", false);
		 $('#disabled_reason').attr("readonly", true);
		  $('#ROLE_ID').prop('disabled',false);
		 //  $('#auto_auth').prop('disabled', false);
		
	 }); 
	 $('#enter_query').click(function(){
		 
		//to clear label values
			document.getElementById("sl").innerHTML = "";
		 
		 $("#save").hide();
		 $("#back1").show();
		 $("#new").hide();
		 $("#enter_query").hide(); 
		 $("#execute_query").show();
		 
		 $('#form :input[type="text"]').attr("readonly", true);
		 $('#user_id').attr("readonly", false);
	 }); 
	 $('#execute_query').click(function(){
 //	alert("execute_query");
		
		 $('#form :input[type="text"]').prop('required',null);
		 
	 });
	 $('#back1').click(function(){
		 window.location="user_creation";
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
  
  var userids=document.getElementById("user_id").value ;
  //alert(userids);
    if (userids!='') {
 	
  
 		  // alert(maker_group);
 		  // alert(transaction);
 	
 		    $.post('userdetails.web', {
 		    	userids : userids
					}, function(response) {
 		    	if(response!=0){
 		    	//	alert(response);
 		 	window.location="User_details_Edit?id="+response;
 		 	$("#loaderHidden").fadeTo(200, 1); 
    		document.getElementById('loader').style.display = "block";
 		    	}else{
 		    		alert("Failed to fetch");
 		    	}
});
 } else{
	 alert("User ID is mandatory");
	 $('#form :input[type="text"]').prop('required','required');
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
         <form id="form" class="form-horizontal" action="save_user" method="post" >
           <nav class="navbar-static-top screenhead"  >
     <br>
   		<h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;User Details</h3>
   		 
   	     <input type="hidden" class="form-control" id="create" value="${create}" name="create">
  <input type="hidden" value="" name="action" id="AuthType" />
	<input type="hidden" value="${copy_DB}" name="copy_DB" id="copy_DB" />
	 <input type="hidden" class="form-control" id="new_val" value="${new_id}" name="new_id">
 		<input type="hidden" class="form-control" id="query1" value="${query1}" name="query"> 
 		 <input type="hidden" class="form-control" id="role1" value="${role1}" name="role1">
 		 <input type="hidden" class="form-control" id="home_branch1" value="${home_branch}" name="role1">
 		 
	     <div class="row">
    <div class="btn-group col-sm-12">
    <button  class="btn btn-primary"  type="button" id="new"  name="new" value="New"   >New</button>
   <input  class="btn btn-primary"  type="reset" id="Clear" name="Clear" value="Clear" onclick="my_Clear()" style="margin-left:-15px;" >
     <button  class="btn btn-primary"  type="button" id="enter_query"  name="enter_query"style="margin-left:5px;" value="Enter Query">Enter Query</button>
    <input type="button"  id="copy"  name="copy" class="btn btn-primary" value="Copy" style="margin-left:5px;">
     		<input type="button"  id="back1"  name="back" class="btn btn-primary" value="Cancel"  >
     
  		<input type="submit" id="save"  name="act"  class="btn btn-primary" value="Save" style="margin-left:5px;" >
   	  <input type="button" id="execute_query" class="btn btn-primary" name="action" value="Execute Query" onclick="return MakerEither();" style="margin-left:5px;"/> 
	 <input type="submit"  id="delete"  name="act" class="btn btn-primary" value="delete" style="margin-left:5px;">
  		<input type="submit"  id="auth"  name="act" class="btn btn-primary" value="Authorize" style="margin-left:5px;">
 		<input type="button"  id="modify"  name="act" class="btn btn-primary" value="Modify" style="margin-left:5px;">
 		<label style="color:red;padding-top:7px;font-size:16px;" class="control-label" id="sl">&nbsp;${error}</label>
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


	   <div class=" form-group" >
      <label class="control-label col-sm-2" for="pwd">User ID<label style="color: red;padding-left:10px;">*</label></label>
      <div class="col-sm-3" >          
       <%--  <input type="text" class="form-control" id="user_id" onkeyup="this.value = this.value.toUpperCase();" name="user_id" value="${user_id1}"  onkeypress="return AvoidSpace(event)" required> --%>
           <input type="text" class="form-control" id="user_id" onkeyup="this.value = this.value.toUpperCase();" name="user_id" value="${user_id1}"  onkeypress="return AvoidSpace(event)" required>
      </div>
       <div class="col-sm-1">   
      </div>
      <label class="control-label col-sm-2" for="pwd">Name<label style="color: red;padding-left:10px;">*</label></label>
      <div class="col-sm-3" >          
        <input type="text" class="form-control" id="name"  name="name" value="${name}" required>
      </div>
    </div>
     
	   <div class=" form-group" >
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
	
     <div class=" form-group" >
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
    
    <div class=" form-group" >
    
    
    <label class="control-label col-sm-2" for="inputlg">Status</label>
  <div class="col-sm-3">
      <select  name="user_status" id="user_status"  class="form-control"  style=" height:35px;">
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
   
   <div class="form-group">
   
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
   
   <div class="form-group">
     <label class="control-label col-sm-2" for="inputlg">Record Status</label>
  <div class="col-sm-3">
      <select  name="record_stat" id="record_stat"  class="form-control"  style=" height:35px;">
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
        </div>   -->
        <!--  <div class="col-sm-1">   
      </div> -->
        <label class="control-label col-sm-2" for="inputlg">Home Branch<label style="color: red;padding-left:10px;">*</label></label>
  <div class="col-sm-3">
      <select  name="home_branch" id="home_branch"  class="form-control"  style=" height:35px;" required>
         <option value="" >Select the Home Branch</option>
        </select>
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
	
 	$("a.user").addClass('active');
 	$("a.userdetail").addClass('active');
		
	});



	</script>
</body>
</html>
