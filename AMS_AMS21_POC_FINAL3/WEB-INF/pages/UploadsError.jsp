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
<meta name="viewport" conten
t="width=device-width, initial-scale=1">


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
 <link rel="stylesheet" href="//code.jquery.com/ui/1.12.1/themes/base/jquery-ui.css"> 
  <script src="https://code.jquery.com/ui/1.12.1/jquery-ui.js"></script>  
<script>

 $( function() {

    $( "#date" ).datepicker({
    numberOfMonths: 2,dateFormat:'dd/mm/yy',
    autoclose: true
  } );

} ); 
 $(document).ready(function(){
	
	 
	if(document.getElementById("error").value=="error")
		{
		//alert("block");
		 document.getElementById('pagination').style.display ="block";
		}
	else
		{ 
	//	alert("none");
		document.getElementById('pagination').style.display ="none";
		
		}

	
	
		var screenname =$('#screen1').val();
		if(screenname != "" && screenname!= null)
		{
		
	    $.get('onload', {
	    	 screen:screenname
	     	
	     }, function(response) {

	     var select = $('#maker');
	     select.find('option').remove();
	     $('<option>').val("").text("Select The maker").appendTo(select);
	       $.each(response, function(index, value) {
	      	   $('<option>').text(value).appendTo(select);
	   });
	     });
		}
	 
	 
	  $('#screen').change(function(event) {
	  var screenname = $("select#screen").val();
     $.get('onload', {
    	 screen:screenname
     	
     }, function(response) {

     var select = $('#maker');
     select.find('option').remove();
     $('<option>').val("").text("Select The maker").appendTo(select);
       $.each(response, function(index, value) {
      	   $('<option>').text(value).appendTo(select);
   });
     });
	   });
	
 }); 
 
 
 
 
 
 
 
 
 
 $(function () {
	 

	   	var g=$('#screen1').val();
	   	 setTimeout(function(){  document.getElementById("screen").value =g;},600 );
	   	 
	 	var h=$('#maker1').val();
	   	 setTimeout(function(){  document.getElementById("maker").value =h;},600);
	   	 
	});

</script>

	<style>
	.right
	{
	color:black;
	background-color:white;
	}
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
  <form id="form" class="form-horizontal" action="errorlink" method="post" autocomplete="off" >
    <nav class="navbar-static-top screenhead"  >
     <br>
  <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;UploadsError</h3>
   <div class="row">
		<div class="btn-group col-sm-12">
  <input type="button"  id="submit" class="btn btn-primary" value="Generate" /> 
  
    <label style="color:red;padding-top:7px;font-size:16px;" class="control-label">&nbsp;${error1}</label>
     <label style="color:green;padding-top:7px;font-size:16px;" class="control-label">&nbsp;${save}</label> 
     </div>
     </div>
  </nav>
  <br><br><br><br>
  
     <div class="TopSpace">
     <div id ="loaderHidden">
<div id ="loader" class="spinner">
  <div class="bounce1"></div>
  <div class="bounce2"></div>
  <div class="bounce3"></div>
</div>
</div>
     <br> <br>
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
      <div class="form-group">
 <label class=" control-label col-sm-3">Date</label>
 <div class="col-sm-4">          
        <input type="text" class="form-control"  id="date"  name="date"   value="${date}"  >
      </div>
 
</div>
 <div class="form-group">
<label class=" control-label col-sm-3">Maker</label>
<div class="col-sm-4">
<select class="form-control" name="maker" id="maker">

</select>
</div></div>
<!--  <input type="file"  id="browse" class="btn btn-primary" value="Browse" /> -->
 
 </div>
   
    <br> <br>
     <div id="pagination">
   <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
<%-- <jsp:include page="/WEB-INF/views/includes/bodyforErrorUpload.jsp"/>  --%>
<div class="table-responsive">
<table id="example" class="display" cellspacing="0" width="100%" border=1  style="overflow-x:auto;background-color:#2B5979;">
    <thead>
    
            	<tr style="color:#ffffff;">
						<th>File Name</th>
                         <th>Link For Download</th>
                        
                      
					</tr>
       
    </thead>
</table>
</div>
<!-- <table  style="overflow-x:auto">
<tr>
<td style="padding-left:50px;">

<br>

    
 </td>
     </tr>
</table> -->
	


 <script type="text/javascript">
 $(document).ready(function(){
	 var response="";
	 
 $('#submit').on("click",function(){
	// $("#example td").remove();
var screenname=$('#screen').val();
var date=$('#date').val();
var maker=$('#maker').val();

	if(screenname==''){	 
	alert("Please select the Screen Name");	 
	}else{
		
		
	 	
		$("#loaderHidden").fadeTo(200, 1); 
		document.getElementById('loader').style.display = "block";
		
		
		
		 document.getElementById('pagination').style.display ="block";
		  $.post('errorlink', {
		    	 screen:screenname,date:date,maker:maker
		     	
		     }, function(response) {
		    	 var data =eval(response);
		       $.each(response, function(index, value) {
		    	 //  var data =eval(response);	 
		    	
		  		 $('#example').dataTable({
		  			  destroy: true,
		  		     "data": data,
		  		   
		  		     "columns": [
		  		                 
		  		  {   "data":"FILE_NAME",
		  		      
		  		      "render": function(data, type, row, meta){
		  		         if(type === 'display'){
		  		        
		  		      	   data ='<p style="color:black;">'+data+'</p>';
		  		         }
		  		    
		  		         return data;
		  		      }

		  		   },
		  		        {  
		  		      	         "data":"FILE_NAME",
		  		      	        
		  		      	         "render": function(data, type, row, meta){
		  		      	            if(type === 'display'){
		  		      	          
		  		          	                data = '<a href="' + "download?id="+row.MAKER_ID+"~"+row.FILE_NAME+"~"+row.MAKER_DT_STAMP+'">' + data + '</a>';
		  		      	            }
		  		      	       
		  		      	            return data;
		  		      	         }
		  		     
		  		      	      } 
		  		        
		  		       
		  		     ]
		  		  });
		    	  
		   });
		       $('#example').dataTable({
		  			  destroy: true,
		  		     "data": data,
		  		   
		  		     "columns": [
		  		                 
		  		  {   "data":"FILE_NAME",
		  		      
		  		      "render": function(data, type, row, meta){
		  		         if(type === 'display'){
		  		        
		  		      	   data ='<p style="color:black;">'+data+'</p>';
		  		         }
		  		    
		  		         return data;
		  		      }

		  		   },
		  		        {  
		  		      	         "data":"FILE_NAME",
		  		      	        
		  		      	         "render": function(data, type, row, meta){
		  		      	            if(type === 'display'){
		  		      	          
		  		          	                data = '<a href="' + "download?id="+row.MAKER_ID+"~"+row.FILE_NAME+"~"+row.MAKER_DT_STAMP+'">' + data + '</a>';
		  		      	            }
		  		      	       
		  		      	            return data;
		  		      	         }
		  		     
		  		      	      } 
		  		        
		  		       
		  		     ]
		  		  }); 
		       
		    
		     });
		   
		 // var data =eval([{"CUSTNO":"NC000000297","MOBILE":"4545545","NAME":"NETHRA","MAKER_ID":"NETHRA1","VERSION_NO":1,"MOD_NO":0,"AUTH_STAT":"U","RECORD_STAT":"O","ONCE_AUTH":"N","MAKER_DT_STAMP":"Dec 6, 2018 4:19:10 PM","REMARKS":"account open","FILE_NAME":"NCAMSNewCustomers.xlsx","ERR_DESC":"Invalid Email Id$"}]);
		
		
	}
	
	$("#loaderHidden").fadeOut();
		 
   });
	


 });

 


 </script>
    </div>
    <input type="hidden" class="form-control"  name="error"  id="error" value="${error}" > 
     <input type="hidden" class="form-control"  name="screenname"  id="screenname"  value="${screenname}"> 
      <input type="hidden" class="form-control"  name="screen1"  id="screen1" value="${screen}" > 
       <input type="hidden" class="form-control"  name="date1"  id="date1" value="${date}" > 
        <input type="hidden" class="form-control"  name="maker1"  id="maker1" value="${maker}" > 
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
	$("a.UploadsError").addClass('active'); 
	$("a.UploadsDetails").removeClass('active'); 
	
});
	</script>
</body>
</html>
