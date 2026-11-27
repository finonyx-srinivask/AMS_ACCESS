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
$(document).ready(function() {
	var p5 = document.getElementById("cr").value;
	var p6 = document.getElementById("del").value;
	 if(p5==1){
		   $("#Save").show();
	   } 
	   else{
		   $("#Save").hide();
	   } 
	 if(p6 == 1)
	 {
		   $("#Delete").show();
	   } 
	   else{
		   $("#Delete").hide();
	   } 
	  var process_status = document.getElementById("process_stat").value;
	  
	  if(process_status == "H")
		  {
		  $("#Hold").hide();
		  $("#Save").show();
		  $("#Delete").show(); 
		  }
	  if(process_status == "P" || process_status == "N" || process_status == "F")
	  {
		  $("#Hold").hide();
		  $("#Save").hide();
		  $("#Delete").hide(); 
	  }
	  if(process_status == "D")
	  {
		  $("#Hold").hide();
		  $("#Save").hide();
		  $("#Delete").hide();
	  }
	});
	
	
$(function() {		
	
	 $('form').submit(function(e) {
		 
		 $("#loaderHidden").fadeTo(200, 1); 
   		document.getElementById('loader').style.display = "block";
		 
		 
	 });
	 
	 
	 
	 
});
	
	
function save()
{
	alert("dffg");
	var i = 0;
	$('input[name="Fstatus"]').each(function() {
		
		if($(this).val() == "Failure")
			{
			 $(this).css("border", "1px solid red");
			 i = i+1;
			}
		
			
	});
	if(i>0)
	{
		
	return false;
	}
	else
		{
		//alert("helooo");
		 document.getElementById("paymentform").submit();
		return true;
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
  <input type="hidden" id="cr" name="cr"  value="${CR}">
  <input type="hidden" id="del" name="del"  value="${del}">
		<form  id ='paymentform' method="post" action="Payment_Save" class="form-horizontal" >
		  <nav class="navbar-static-top screenhead"  >
     <br>
 <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Payment Uploads</h3>
 
         	    
<!--  <input type="hidden" class="form-control" id="bnostat" name="bnostat" >
 <input type="hidden" class="form-control"  name="extension"  id="extension" >  -->
  <input type="hidden" class="form-control"  name="upload_date"  id="upload_date" value="${upload_date}" >
  <input type="hidden" class="form-control"  name="process_stat"  id="process_stat" value="${process_stat}" >  
  <div class="row">
		<div class="btn-group col-sm-12">
     <button type="submit"  id="Save"   name="action" class="btn btn-primary"  value = "Save" onclick="return save()" >Save</button>
      <button type="submit"  id="Hold"   name="action" class="btn btn-primary"  value = "Hold"  style="margin-left:2px;">Hold</button>
      <button type="submit"  id="Delete"   name="action" class="btn btn-primary"  value = "Delete" style="margin-left:2px;">Delete</button>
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
						<div class="row form-group">
						
                      <label class="control-label col-sm-2 col-xs-12" >Batch NO</label>
                        <div class="col-sm-3 col-xs-10 " >  
                         	 
		                 <input type="number" class="form-control" id="bno" name="bno" value="${batcno}" readonly>
		                 
		                 
	              
	               </div>
	                <label class="control-label col-sm-2 col-xs-12" >Batch Desc</label>
                        <div class="col-sm-3 col-xs-10 " >  
                         	 
		                 <input type="text" class="form-control" id="bdesc" name="bdesc" value="${batchdesc}" readonly>
	              
	               </div>
	</div>
	<br>
	 <div class="form-group">
   <label for="Account_number_to_debit" class="control-label col-sm-4">Note : Please Upload only csv/xlsx Files</label>
    

   </div>
     
 <div class="form-group">
   <label for="Account_number_to_debit" class="control-label col-sm-2">Upload File</label>
    <div class="col-sm-3">
  <input type="text" id="file" class="form-control" name="file" value="${uploadedfile}" readonly/>
  </div>
  <label for="Account_number_to_debit" class="control-label col-sm-2">Status</label>
    <div class="col-sm-3">
  <input type="text" id="stat" class="form-control" name="stat" value="${process_stat1}" readonly/>
  </div>
 </div>
     
     <div class="form-group">
   <label for="Account_number_to_debit" class="control-label col-sm-2">No of Entries</label>
    <div class="col-sm-2">
  <input type="text" id="NE" class="form-control " name="NE" value="${NOE}" readonly/>
  </div>
  <div class="col-sm-1">
  </div>
   <label for="Account_number_to_debit" class="control-label col-sm-2">Balancing</label>
    <div class="col-sm-2">
  <input type="text" id="BI" class="form-control" name="BI" value="${BalIN}" readonly/>
  </div>
  </div>
    <div class="form-group">
    <label for="Account_number_to_debit" class="control-label col-sm-2">Sum of Debits</label>
    <div class="col-sm-2">
  <input type="text" id="SD" class="form-control " name="SD" value="${SOD}" readonly/>
  </div>
  <div class="col-sm-1">
  </div>
   <label for="Account_number_to_debit" class="control-label col-sm-2">Sum of credits</label>
    <div class="col-sm-2">
  <input type="text" id="SE" class="form-control " name="SE" value="${SOC}" readonly/>
  </div>
   
     </div>
     <div class="table-responsive" >

    	 <table id="dynamic"  width="100%"  class=" table table-bordered col-md-12"  cellspacing="0" border=2>
    	 <thead>
      <tr style="background-color: #2B5979; color: #ffffff;text-align: center;" >
         <!--    <th style="width:10%;"><input type="checkbox" id ="sAll" onchange="checkAll(this)" name="chk[]"/></th> -->
                <th >Account Number</th>
                <th >Account Name</th>
                <th >Error Message</th>
                 <th >Status</th>
            </tr>
            </thead>
            <tbody>
             <c:forEach var="map" items="${Customer}">
                      <c:choose>
                    
   <c:when test="${(map.ERR_MSG == 'EMPTY') || (map.ERR_MSG == 'UPLOADED INTO DETB TABLES!!')}">       
                  <tr>              
             <td><input type="text" class="form-control" id="Acno" name="Acno" value="${map.ACCOUNT_NO}" readonly></td>
            <td><input type="text" class="form-control" id="acdesc" name="acdesc"   value="${map.ACC_DESC}" readonly></td>
             <td><input type="text" class="form-control" id="errmsg" name="errmsg"  value="" readonly></td>
              <td><input type="text" class="form-control" id="Sstatus" name="Sstatus"  value="Success" readonly></td>  
             </tr>
             </c:when>
             <c:otherwise>
             <tr>              
             <td><input type="text" class="form-control" id="Acno" name="Acno" value="${map.ACCOUNT_NO}" readonly></td>
            <td><input type="text" class="form-control" id="acdesc" name="acdesc"   value="${map.ACC_DESC}" readonly></td>
             <td><input type="text" class="form-control" id="errmsg" name="errmsg"  value="${map.ERR_MSG}" readonly></td>
              <td><input type="text" class="form-control" id="Fstatus" name="Fstatus"  value="Failure" readonly></td>  
             </tr>
             </c:otherwise>
             </c:choose>
              </c:forEach>
              
            </tbody>
        </table>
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
	    	   	 $("#side-menu").metisMenu({
	    	   	    				   activeClass: 'active'
	    	   		 });
	    	   	    		 	$("a.paym").addClass('active'); 
	    	   	    			$("a.Payment_Details").addClass('active'); 
	    	   });
	</script>
	
	
</body>
</html>
   	