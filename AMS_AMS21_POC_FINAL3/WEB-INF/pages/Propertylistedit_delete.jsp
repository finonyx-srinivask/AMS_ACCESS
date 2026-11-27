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
table tr th {
padding: 15px;
font-size: 0.85em;
    color: #ffffff;
    text-align:center;
    line-height: 1.42857143;
}
	</style>
 
    <script type="text/javascript">
    
    $(document).ready(function() {
    	var f=$('#property_name2').val();
    	 
    	   	 var select = $('#property_name1');
    	   	 select.find('option').remove();
    		  
        $.post('property.web', {
    		    	
    		    }, function(response) {
    		    	
    		    var select = $('#property_name1');
    		    
    		    select.find('option').remove();
    		      $('<option>').val("").text("--Please Select The Poperty Name--").appendTo(select);
    		      
    			 
    		   $.each(response, function(index, value) {
    			  
    		    	  $('<option>').val(value).text(value).appendTo(select);
    		    	  
    		  });
    		    });
    		       
    		        setTimeout(function(){		document.getElementById("property_name1").value =f;	 }, 1000);
    	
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
    	  	   $("#back1").show();	
    	  	   $("#auth").hide();
    	  	   $("#l_view").hide();
    	  	 $("#l_view").hide();
    	  	 $("#n").hide();
    	  	 
    	  
    	  	
    	  
    	  	   $('#form :input[type="text"]').attr("readonly", true);
    	  	
    		     	
    	  	   $('#form :input[type="number"]').attr("readonly", true);
    	  	   $("#execute_query").hide();
    	
    	 var val=document.getElementById("query1").value;
  	   var p=document.getElementById("copy_val").value;
  	   var p1=document.getElementById("auth_val").value;
  	   var p2=document.getElementById("del").value;
  	   var p3=document.getElementById("update").value;

  	 document.getElementById("record_status").value=document.getElementById("record_status1").value;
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

  	 if(val=="query1"){
  	   	
  	   		  
  	   		   if(p==1){
  	   			 //alert("p loop");
  	   				 $("#back1").show();	
  	   				 $("#copy").show();
  	   			    			 }
  	   		  if(p1==1){
  	   			   //alert("p1 loop");
  	   			  $("#auth").show(); 
  	   		   }
  	   	if(p2==1){
  	   	//	alert("p2 loop");	   
  	   		 $("#delete").show(); 
  	   		   }
  	   	if(p3==1){
  	   		//alert("p3 loop");	     
  	   		 $("#modify").show();
  	   	}
      }
  	 $('#previous').click(function(){
  		 
  		window.location="propertylist_screen_Edit_delete?grplist="+p5;
  		 
  	 });
  	 $('#next').click(function(){
   		window.location="propertylist_screen_Edit_delete?grplist="+p6;
   		 
   	 });
  	 $('#latest').click(function(){
   		window.location="propertylist_screen_Edit_delete?grplist="+p7;
   		 
   	 });
   	 $('#initail').click(function(){
    		window.location="propertylist_screen_Edit_delete?grplist="+p8;
    		 
    	 });
   	 $('#copy').click(function(){
   		// alert("copy");
   		 $("#n").hide();
   		 $("#modify").hide();
   		 $("#delete").hide();
   		 $("#auth").hide();
   		 $("#copy").hide();
   		 $("#save").show();
   		 
   	 
 	  	
 	  	
 	  
 	  	   $('#form :input[type="text"]').attr("readonly", false);
 	  	  
 		     	
 	  	   $('#form :input[type="number"]').attr("readonly", false);
   	 });
   	
   	 $('#delete').click(function(){
  		  alert("Are You Sure to Delete this record");
 	  	window.location="propertydelete_id?searched_id="+$('#searched_id').val();
 	  	$("#loaderHidden").fadeTo(200, 1); 
		document.getElementById('loader').style.display = "block";
 	  	 return true;
   	 }); 
   	 
  	 $('#back1').click(function(){
  		 
  		 
  		window.location="propertylist.html";
  	 });
  	$('#auth').click(function(){
  		// alert("delete");
   		 $("#n").hide();
   		 $("#modify").hide();
   		 $("#delete").hide();
   		 $("#auth").hide();
   		 $("#copy").hide();
   		 $("#save").show();   		 
 	  
 	  	
 	  	
 	  
 	  	   $('#form :input[type="text"]').attr("readonly", false);
 	  	 
 	  	   $('#form :input[type="number"]').attr("readonly", false);
   	 });
	 $('#save').click(function(){
		
	   		 $("#n").hide();
	   		 $("#modify").hide();
	   		 $("#delete").hide();
	   		 $("#auth").hide();
	   		 $("#copy").hide();
	   		 $("#save").show();	   		 
	 	  	  	  
	 	  	   $('#form :input[type="text"]').attr("readonly", false);
	 	  	 
	 		     	
	 	  	   $('#form :input[type="number"]').attr("readonly", false);
	 	  	 var maker=$('#Maker').val();
	  		 
		  		var Authorizer=$('#Authorizer').val();
		  		 
		  		 
		  		if(maker==Authorizer){
		  			alert("Please select Different Maker and Authorizer");

		  	   		// alert("delete");
		  	    		 $("#n").hide();
		  	    		 $("#modify").hide();
		  	    		 $("#delete").hide();
		  	    		 $("#auth").hide();
		  	    		 $("#copy").hide();
		  	    		 $("#save").show();		  	    		 
		  	    	 
		  	  	  	
		  	  	  
		  	  	  	   $('#form :input[type="text"]').attr("readonly", false);
		  	  	   
		  	  		     	
		  	  	  	   $('#form :input[type="number"]').attr("readonly", false);
		  	    	 
		  			return false;
		  		}else{
		  			return true;
		  		}
	   	 });
  	 $('#modify').click(function(){
   		// alert("delete");
    		 $("#n").hide();
    		 $("#modify").hide();
    		 $("#delete").hide();
    		 $("#auth").hide();
    		 $("#copy").hide();
    		 $("#save").show();
    		 	  
  	  	   $('#form :input[type="text"]').attr("readonly", false);
  	  	 
  	  	   $('#form :input[type="number"]').attr("readonly", false);
  	  	
  		 $("#back1").show();
    	 });
    	
    $.post('group.web', {
    	
    }, function(response) {
    	
    var select = $('#grplist');
    $('<option>').val("").text("--Choose Maker List--").appendTo(select);
    $.each(response, function(index, value) {
	   $('<option>').val(value).text(value).appendTo(select);
     });
    });
    });
    
    
    
          	
    </script> 
   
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
  <form class="form-horizontal" action="managerules_edits" method="post" >
  	  <nav class="navbar-static-top screenhead"  >
     <br>
  <h3 style="background-color:#285979;color:#ffffff;">&nbsp;Parameter Details</h3>
 

  <input type="hidden" id="id" name="id" value="${id}" />
  <input type="hidden" value="" name="action" id="AuthType" />
	<input type="hidden" class="form-control" id="record_status1" value="${record_status}" name="record_status1">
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
	   <input type="hidden" class="form-control" id="property_name2" value="${property_name}" name="property_name2">
        
        <input type="hidden" class="form-control" id="previous_c" value="${previous}" name="previous_c">
	  <input type="hidden" class="form-control" id="next_c" value="${next}" name="next_c">
	   <input type="hidden" class="form-control" id="latest_c" value="${latest_id}" name="previous_c">
	  <input type="hidden" class="form-control" id="initial_c" value="${initial_id}" name="next_c">
	  <input type="hidden" class="form-control" id="searched_id" value="${searched_id}" name="searched_id">  
	   
	   		<div class="row ">
		<div class="btn-group col-sm-12">
	
        <!-- <input type="button"  id="previous"  name="previous" class="btn btn-primary" value="Previous">  -->
		 <input type="button"  id="n"  name="n" class="btn btn-primary" value="New" /> 
		  		<input type="button"  id="back1"  name="back" class="btn btn-primary" value="Cancel"  />
		 
 		<input type="button"  id="copy"  name="copy" class="btn btn-primary" value="Copy" style="margin-left:5px;" />

 		<input type="submit" id="save"  name="act"  class="btn btn-primary" value="Save" style="margin-left:5px;" /> 
   		<input type="submit" id="save1"  name="action" class="btn btn-primary" value="Save" style="margin-left:5px;" />
 		<input type="button"  id="delete"  name="act" class="btn btn-primary" value="Delete" style="margin-left:5px;" />
  		<input type="submit"  id="auth"  name="act" class="btn btn-primary" value="Authorize" style="margin-left:5px;" />
 		<input type="button"  id="modify"  name="act" class="btn btn-primary" value="Modify" style="margin-left:5px;" />
 	<!-- 	 <input type="button"  id="next"  name="next" class="btn btn-primary" value="Next">  -->
		<!-- <input type="submit" id="execute_query" class="btn btn-primary" name="action" value="execute_query" onclick="UserAction()" style="margin-left:5px;"/> 
		<input type="button" id="enter_query" class="btn btn-primary" value="enter_query" style="width:30%;margin-left:5px;"/>
		  -->
		 
	    <label style="color:red;padding-top:7px;font-size:16px;" class="control-label">&nbsp;${error}</label>
 		<label style="color:green;padding-top:7px;font-size:16px;" class="control-label">&nbsp;${successmessge}</label>
 		<%-- <label style="color:green;padding-top:7px;font-size:16px;" class="control-label">&nbsp;${success}</label> --%>
 		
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
    <div class="form-group">
  <label class=" control-label col-sm-2">Parameter Name<!-- <label style="color: red;padding-left:10px;">*</label> --></label>
<div class="col-sm-4">
  <select class="form-control" id="property_name1" name="property_name1" disabled >
      
  </select>
  </div>
 </div>
 	
  <div class="form-group">
   <label class=" control-label col-sm-2">Parameter Value<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-4">
<input type="text" class="form-control"  name="property_value" disabled id="property_value"  onkeypress="return AvoidSpace(event)"  required value="${propertyvalue}"> 
    </div> 
 </div>
  <div class="form-group">
   <label class=" control-label col-sm-2">Record Status<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-4">

 <select class="form-control" id="record_status" name="record_status" disabled>
    <option value="">Select the Record Status</option>
   <option value="O" selected>Open</option> 
   <option value="C">Close</option>  
    
     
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
                  <th >Maker</th>
                   <th  >Maker Date Stamp</th>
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
     <br>
   <td colspan="4" align="left"> 
   <button type="button"  id="initail"  name="action" class="btn btn-primary"    value="First" style="margin-left:5px;"  ><<</button>
   <button type="button"  id="previous"  name="previous" class="btn btn-primary"    value="previous" ><</button>
   <button type="button"  id="next"  name="next" class="btn btn-primary" value="next"  >></button>
   <button type="button"  id="latest"  name="action" class="btn btn-primary"    value="Last" >>></button>
<!--    
                      <button> << </button> 
                    &nbsp;<button> < </button> 
                    &nbsp;<button> > </button>
                    &nbsp;<button> >> </button>      -->       
                    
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
	    			
	    		 	$("a.Parameters").addClass('active'); 
	    			$("a.ParametersDetails").addClass('active'); 
	});
	</script>
	 <script type="text/javascript">
$(function () {
 

	   
 });





    </script> 

</body>
</html>
