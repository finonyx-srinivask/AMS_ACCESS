<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<%@ page import="javax.servlet.http.HttpSession"%>
<%@page import="java.io.*,java.util.*" %>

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
$(function () {

   	var g=$(screenname).val();
   	 setTimeout(function(){document.getElementById("screen").value =g; }, 600);
   	 

});

 $(document).ready(function(){
	 
	 var p5 = document.getElementById("cr").value;
	 if(p5==1){
		   $("#submit").show();
	   } 
	   else{
		   $("#submit").hide();
	   } 
	  if(document.getElementById("screenname").value=="Groups")
	  {
        
  document.getElementById('group').style.display ="block";
  document.getElementById("group_Name").required =true;
 
	  }
	  else
		  {
	  document.getElementById('group').style.display ="none";
		  }
	 
	  $('input[type="file"]').change(function(e){
          var fileName = e.target.files[0].name;
          var extension=fileName.split('.').pop();
        
      document.getElementById("extension").value=extension;
          
      
      extension = extension.toLowerCase();
        
          if(extension=="csv"||extension=="xls" ||extension=="xlsx"){
         // alert('The file "' + fileName.split('.').pop() +  '" has been selected.');
       
      }else{
      	document.getElementById("file").value = "";
      	  alert('Only csv or xlsx  Files are allowed..');
      	
          }
       
      });
	  
	  $('#screen').change(function(event) {
		  if(document.getElementById("screen").value=="Groups")
			  {
			
		  document.getElementById('group').style.display ="block";
		  document.getElementById("group_Name").required =true;
			  }
		  else
			  {
			  document.getElementById('group').style.display ="none";
			  }
	  
	  });
 }); 
 
 $(function() {		
		
	 $('form').submit(function(e) {
		 
		 $("#loaderHidden").fadeTo(200, 1); 
    		document.getElementById('loader').style.display = "block";
		 
		 
	 });
	 
	 
	 
	 
 });
 
 
 
 
 
 function  check() {
	
		
	var a=document.getElementById("screen").value;
	
	if(a==""){
		 alert("select the screen name ");
		 return false;
	 }

 return true;
	}
</script>

	<style>	.submitLink {
  background-color: transparent;
  /* text-decoration: underline; */
  text-decoration: none;
  border: none;
  color: blue;
  cursor: pointer;
}
submitLink:focus {
  outline: none;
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
    <input type="hidden" id="cr" name="cr"  value="${CR}">
  <form id="form" class="form-horizontal" action="filesave" method="post" enctype="multipart/form-data" >
    <nav class="navbar-static-top screenhead"  >
     <br>
  <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Uploads</h3>
   <div class="row">
		<div class="btn-group col-sm-12">
   	 <input type="Submit"  id="submit" class="btn btn-primary" value="Save" /> 
    <label style="color:red;padding-top:7px;font-size:16px;" class="control-label">&nbsp;${error}</label>
     <label style="color:green;padding-top:7px;font-size:16px;" class="control-label">&nbsp;${save}</label>
     </div></div>
     </nav>
     <br> <br> <br> <br> <br> <br> 
     <div class="TopSpace">
     <div id ="loaderHidden">
<div id ="loader" class="spinner">
  <div class="bounce1"></div>
  <div class="bounce2"></div>
  <div class="bounce3"></div>
</div>
</div>
 <div class="form-group">
<label class=" control-label col-sm-3">Screen Name<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-4">
<select class="form-control" name="screen" id="screen"  required="required"  >
<option value="">Select the Screen</option>
<option value="Customers">Customers</option>
<option value="New Customers">Prospects</option>
<option value="Groups">Groups</option>
</select>
</div></div>
<br>
  <div class="form-group" id="group">
 <label class=" control-label col-sm-3">Group Name<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-4">
<input type="text" class="form-control"  name="group_Name"  id="group_Name"  value="${group_Name}" onkeyup="this.value = this.value.toUpperCase();"> 
    </div> 
 
</div>
<br>
<!--  <input type="file"  id="browse" class="btn btn-primary" value="Browse" /> -->
 
   <div class="form-group">
   <label for="Account_number_to_debit" class="control-label col-sm-4">Note : Please Upload only csv/xlsx Files</label>
    

   </div>
     
 <br>
 <div class="form-group">
   <label for="Account_number_to_debit" class="control-label col-sm-3">Upload File<label style="color: red;padding-left:10px;">*</label></label>
    <div class="col-sm-4">
  <input type="file" id="file" class="btn btn-primary form-control" name="file"  onClick="return check()" required/>
  </div>
 
     </div>
     
    
    <input type="hidden" class="form-control"  name="extension"  id="extension" > 
     <input type="hidden" class="form-control"  name="screenname"  id="screenname"  value="${screenname}" > 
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
	
 	$("a.Uploads").addClass('active'); 
	$("a.UploadsDetails").addClass('active'); 
});
	</script>
</body>
</html>
