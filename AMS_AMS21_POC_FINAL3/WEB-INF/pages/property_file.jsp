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
<title>Alert Management System </title>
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
<script>
$(document).ready(function() {
	  $(window).keydown(function(event){
	    if(event.keyCode == 13) {
	      event.preventDefault();
	      return false;
	    }
	  });
	
	  
	  /* added by Deepa for pattern validation */
  $('#property_name').keypress(function (e) {
		 // alert("on press--");
		    var regex = new RegExp("^[a-zA-Z0-9_]*$");
		    var str = String.fromCharCode(!e.charCode ? e.which : e.charCode);
		    if (regex.test(str)) {
		        return true;
		    }

		    e.preventDefault();
		    return false;
		}); 
	  
	  
	});
		function AvoidSpace(event) {
		    var k = event ? event.which : window.event.keyCode;
		    if (k == 32) return false;
		}

 $(document).ready(function(){
	    $("#property_name1").prop('required','required');
	    $("#property_name").prop('required','required');
	    $("#property_value").prop('required','required');
	    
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
	  $('#record_status').prop('disabled', 'disabled');
	 $('#new').click(function(){
		 
		//to clear label values
		  document.getElementById("sl").innerHTML = "";
		 
		 $("#property_name1").prop('required',null);
		
		 document.getElementById("property_name").value ="";
		  	document.getElementById("property_value").value ="";
		 $("#save").show();
		 $("#back1").show();
		 $("#new").hide();
		 $("#enter_query").hide(); 
		 $('#form :input[type="text"]').attr("readonly", false);
	 }); 
	 $('#enter_query').click(function(){
		 
		//to clear label values
		  document.getElementById("sl").innerHTML = "";
		 
		    $.post('property.web', {
		    	
		    }, function(response) {
		    	
		    var select = $('#property_name1');
		    
		    select.find('option').remove();
		      $('<option>').val("").text("--Please Select The Poperty Name--").appendTo(select);
		      
			 
		   $.each(response, function(index, value) {
			  
		    	  $('<option>').val(value).text(value).appendTo(select);
		    	  
		  });
		    });
		  
		 $("#property_name").hide();
		 $("#property_name1").show();
		 $("#save").hide();
		 $("#back1").show();
		 $("#new").hide();
		 $("#enter_query").hide(); 
		 $("#execute_query").show();
		  $("#property_name").prop('required',null);
		    $("#property_value").prop('required',null);
		    $("#property_name1").prop('required','required');
		 $('#form :input[type="text"]').attr("readonly", true);
	 }); 
	 $('#execute_query').click(function(){
 
		 $("#property_name").prop('required',null);
		    $("#property_value").prop('required',null);
		    $("#property_name1").prop('required','required');
		 
	 });
	 $('#back1').click(function(){
		 window.location="propertylist.html";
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
  
  var propertyname=document.getElementById("property_name1").value ;
    if (propertyname!='') {
 	
  
 		  // alert(maker_group);
 		  // alert(transaction);
 	
 		    $.post('propertyname.web', {
 		    	propertyname : propertyname
					}, function(response) {
 		    	if(response!=0){
 		    		//alert(response);
 		   	window.location="property_list_Edit?id="+response;
 		   $("#loaderHidden").fadeTo(200, 1); 
   		document.getElementById('loader').style.display = "block";
 		    	}else{
 		    		alert("Failed to fetch");
 		    	}
});
 } 
    else
    	{
    	alert("Parameter name is mandatory");
    	}
}
 
 $(document).ready(function() {
	  var p=document.getElementById("create").value;	 
	  if(p!=''){
		   
		   $("#new").show();  
		    
		   
	   }else{
		   $("#new").hide(); 
		  
	   }
 });
 
 function validateForm() {
	 
	 
	// alert("form valtn");
	 var test = "^[a-zA-Z0-9_]*$"; //regex
	  var value = String.fromCharCode(e.keyCode); //get the charcode and convert to char
	  if (value.match(test)) { 
	     return false; //dont display key if it is a number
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
      <%--    <div class = "container-fluid">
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
  <form id="form" class="form-horizontal" action="propertylist" method="post" >
    <nav class="navbar-static-top screenhead"  >
     <br>
  <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Parameter Details</h3>
   		 
   	     <input type="hidden" class="form-control" id="create" value="${create}" name="create">
  <input type="hidden" value="" name="action" id="AuthType" />
	 		<input type="hidden" class="form-control" id="new_val" value="${new_id}" name="new_id">
 		<input type="hidden" class="form-control" id="query1" value="${query1}" name="query"> 
	<%--    <b><font color="red">${error}</font></b>
	   <b><font color="green">${success}</font></b>
	   <b><font color="green">${successmessge}</font></b> --%>
	     <div class="row">
    <div class="btn-group col-sm-12">
    <input  class="btn btn-primary"  type="button" id="new"  name="new" value="New" />
      <input  class="btn btn-primary"  type="reset" id="Clear" name="Clear" value="Clear" onclick="my_Clear()" style="margin-left:-15px;" /> 
     <input  class="btn btn-primary"  type="button" id="enter_query"  name="enter_query" value="Enter Query"  style="margin-left:5px;" /> 
    <input type="button"  id="copy"  name="copy" class="btn btn-primary" value="Copy" style="margin-left:5px;"/>
     		<input type="button"  id="back1"  name="back" class="btn btn-primary"  value="Cancel" />
     
  		<input type="submit" onclick="return validateForm();" id="save"  name="act"  class="btn btn-primary" value="Save" style="margin-left:5px;" />
   		 
 <input type="button" id="execute_query" class="btn btn-primary" name="action" value="Execute Query" onclick="return MakerEither();" style="margin-left:5px;"/> 
		
    <input type="submit"  id="delete"  name="act" class="btn btn-primary" value="delete" style="margin-left:5px;"/>
  		<input type="submit"  id="auth"  name="act" class="btn btn-primary" value="Authorize" style="margin-left:5px;"/>
 		<input type="button"  id="modify"  name="act" class="btn btn-primary" value="Modify" style="margin-left:5px;"/>

 		 <label style="color:red;padding-top:7px;font-size:16px;" class="control-label" id="sl">&nbsp;${error}</label>
 		<label style="color:green;padding-top:7px;font-size:16px;" class="control-label" id="sl">&nbsp;${successmessge}</label>
 <%-- 		<label style="color:green;padding-top:7px;font-size:16px;" class="control-label" id="sl">&nbsp;${success}</label> --%>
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
	 
	 
	 <div class="form-group">
  <label class=" control-label col-sm-2">Parameter Name<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-4">
<input type="text" class="form-control"  name="property_name" onkeyup="this.value = this.value.toUpperCase();" id="property_name"   onkeypress="return AvoidSpace(event)"  required> 
    
       <select class="form-control" id="property_name1" onkeyup="this.value = this.value.toUpperCase();" name="property_name1" required>
      
  </select>
  </div>
 </div>
 	
  <div class="form-group">
   <label class=" control-label col-sm-2">Parameter Value<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-4">
<input type="text" class="form-control"  name="property_value"  id="property_value"  onkeypress="return AvoidSpace(event)"  required> 
    </div> 
 </div>
  <div class="form-group">
   <label class=" control-label col-sm-2">Record Status<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-4">

 <select class="form-control" id="record_status" name="record_status" >
    <option value="">Select the Record Status</option>
   <option value="O" selected>Open</option> 
   <option value="C">Close</option>  
    
     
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
	
 	$("a.Parameters").addClass('active'); 
	$("a.ParametersDetails").addClass('active'); 
	});
	</script>
</body>
</html>
