<%-- <%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="javax.servlet.http.HttpSession"%>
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
		<form method="post" action="Payment" class="form-horizontal" >
		  <nav class="navbar-static-top screenhead"  >	
     <br>
 <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Payment Uploads</h3>
 
 
  <label class="control-label " style="color:green;">${success}</label>
  <label class="control-label  "  style="color:red;">${error}</label>

</nav> 

 <br><br><br>
<br><br>	
 <button type="submit"  id="submit"   name="action" class="btn btn-primary"  value = "submit" >Save</button>	
<div class="TopSpace">
<div id ="loaderHidden">
<div id ="loader" class="spinner">
  <div class="bounce1"></div>
  <div class="bounce2"></div>
  <div class="bounce3"></div>
</div>
</div>
<br>
<br>
				<div class="row form-group">
						
                      <label class="control-label col-sm-2 col-xs-12" >Batch NO<label style="color: red;padding-left:10px;">*</label></label>
                        <div class="col-sm-3 col-xs-10 " >  
                         	 
		                  <input type="text" class="form-control"  id="bno" name="bno"  value="${bno}" /> 
		                 
		                 
	              
	               </div>
	                <label class="control-label col-sm-2 col-xs-12" >Batch Desc</label>
                        <div class="col-sm-3 col-xs-10 " >  
                         	 
		                 <input type="text" class="form-control" id="bdesc" name="bdesc" value= "${bdesc}" />
	              
	               </div>
	</div>
	
	<br>
	
	  
						<div class="row form-group" style="padding-left:80px;" >
					<!-- <div class="btn-group col-sm-12"> -->
    
      <input type="hidden" id="file" class="btn btn-primary form-control" name="file"  value= "${uploadedfile}" />             
	
   
      <input type="hidden" class="form-control" id="bnostat" name="bnostat"  value="${bnostat}">
      <input type="hidden" class="form-control"  name="extension"  id="extension" value="${extension}" > 
      <input type="hidden" class="form-control" id="filename" name="filename"  value="${filename}">
	</div>
	<br>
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
	
	
</body>
</html>   --%>