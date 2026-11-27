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

<style>	
	
</style>
<script type="text/javascript">


	$(function(){
	    $("#bno").keyup(function(){
	    	
	    	//alert("hello");
	        var uname = $('#bno').val(); 
	        if(uname != ""){
	        if(uname.length == 4)
	        	{
	             $.ajax({            	
	                type: "POST",
	                url: "exist",
	                data: "uname="+ uname,
	                success: function(msg){
	                    document.getElementById('bnostat').value = msg; 

	                    }
	                });
	        	}
	        }
	            });
	        

	    });
	$(document).ready(function(){
		
	  $('input[type="file"]').change(function(e){
		  document.getElementById("bdesc").style.borderColor = "";
		  var a=document.getElementById("bno").value;
			var a1=document.getElementById("bnostat").value;
			//alert("hi");
			var a3 = document.getElementById("bdesc").value;
			var a2=  $('#bno').val().length; 
			if(a == ""){
				 alert("Select The Batch No");
				 document.getElementById("file").value = "";
				 return false;
			 }
			if(a2 != 4)
				{
				alert("Batch No Length Should Be Four Characters");
				document.getElementById("file").value = "";
				 return false;
				}
			if(a3 == "")
			{
				//alert("hello");
				document.getElementById("bdesc").style.borderColor = "red";
				document.getElementById("file").value = "";
				return false;
			}
			  if(a1=="Batch Exists"){
			 alert("Batch No Is Already Exists");
			 document.getElementById("file").value = "";
			 return false;
		 }  
          var fileName = e.target.files[0].name;
          var extension=fileName.split('.').pop();
        
      document.getElementById("extension").value=extension;
          
      
      extension = extension.toLowerCase();
        
          if(extension=="csv"||extension=="xls" ||extension=="xlsx"){
         // alert('The file "' + fileName.split('.').pop() +  '" has been selected.');
       
      }else{
      	document.getElementById("file").value = "";
      	  alert('Only csv or xlsx  Files are allowed..');
      	return false;
          }
      
          var ch = document.getElementById("file").value;
           if(ch.includes("PYPayements.xlsx")){
        	   $("#submit").show();
        	   return true;
          }
         
      
      });
	});
	
	
	$(function() {		
		
		 $('form').submit(function(e) {
			 
			 $("#loaderHidden").fadeTo(200, 1); 
	    		document.getElementById('loader').style.display = "block";
			 
			 
		 });
		 
		 
		 
		 
	 });
	$(function(){
		 $("#submit").hide();
	});
			
	
	
	
</script>
<script type="text/javascript">
 function checkNumberFieldLength(elem){
	 if(elem.value.length>4){
		 elem.value=elem.value.slice(0,4);
	 }
 }
</script>


	
</head>
<body>
<div id="wrapper">
     <!-- Navigation -->
           <jsp:include page="/WEB-INF/pages/head.jsp"/>
             <!-- Navigation -->
        <div id="page-wrapper">
   
        <div class="graphs">
   <!--main page code starts here -->


  <div class="container-fluid">
		<form  id ='paymentform' method="post" action="Payment" class="form-horizontal" enctype="multipart/form-data" >
		   <nav class="navbar-static-top screenhead"  >
			     <br>
			 <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Payment Uploads</h3>
			 
			         	    
			 <input type="hidden" class="form-control" id="bnostat" name="bnostat">
			 <input type="hidden" class="form-control"  name="extension"  id="extension" > 
			  <label class="control-label " style="color:green;">${success}</label>
			  <label class="control-label  "  style="color:red;">${error}</label>

           </nav> 

 <br><br><br>
<br><br><br>	
   <div id="entry">	
       <button type="submit"  id="submit"   name="action" class="btn btn-primary"  value = "submit" >Submit</button>
       </div>
       <br>
<div class="TopSpace">
<div id ="loaderHidden">
<div id ="loader" class="spinner">
  <div class="bounce1"></div>
  <div class="bounce2"></div>
  <div class="bounce3"></div>
</div>
</div>
						<div class="row form-group">
						
                      <label class="control-label col-sm-2 col-xs-12" >Batch NO<label style="color: red;padding-left:10px;">*</label></label>
                        <div class="col-sm-3 col-xs-10 " >  
                         	 
		                 <input type="number" class="form-control" oninput="checkNumberFieldLength(this);" id="bno" name="bno"  onkeypress="return event.charCode >= 48 && event.charCode <= 57"  onkeyup="search_func(this.value);"  >
		                 
		                 
	              
	               </div>
	                <label class="control-label col-sm-2 col-xs-12" >Batch Desc</label>
                        <div class="col-sm-3 col-xs-10 " >  
                         	 
		                 <input type="text" class="form-control" id="bdesc" name="bdesc" >
	              
	               </div>
	</div>
	<br>
	 <div class="form-group">
   <label for="Account_number_to_debit" class="control-label col-sm-4">Note : Please Upload only csv/xlsx Files</label>
    

   </div>
     
 <div class="form-group">
   <label for="Account_number_to_debit" class="control-label col-sm-3">Upload File<label style="color: red;padding-left:10px;">*</label></label>
    <div class="col-sm-4">
  <input type="file" id="file" class="btn btn-primary form-control" name="file"  onClick="check()"/>
  </div>
 
     </div>
	</div>
    
 
</form>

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
	   	    		 	$("a.paym").addClass('active'); 
	   	    			$("a.Payment_Details").addClass('active'); 
	   	    			$("a.PaymentSummary").removeClass('active'); 
	   });
	</script>
	
	
</body>
</html>
   	