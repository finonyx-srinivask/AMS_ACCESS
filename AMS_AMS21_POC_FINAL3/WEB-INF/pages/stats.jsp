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
<!-- <script type="text/javascript" src="//code.jquery.com/ui/1.10.4/jquery-ui.js"></script>
 <link rel="stylesheet" href="//code.jquery.com/ui/1.10.4/themes/smoothness/jquery-ui.css"> -->
 <link rel="stylesheet" href="//code.jquery.com/ui/1.12.1/themes/base/jquery-ui.css"> 
  <script src="https://code.jquery.com/ui/1.12.1/jquery-ui.js"></script>  
      
	<script type="text/javascript">
	 $(function () {
		
		 
		  $("#txtFrom").datepicker({
		         numberOfMonths: 2,
		         maxDate: 0
	 });
 
	 });
 $(function () {
	/* 	document.getElementById('Resend').style.visibility = 'hidden';
	 document.getElementById('lable').innerHTML ="Success Count";
	 document.getElementById('pagination1').style.display ="none";
	 var g=$('#status1').val();
   	 setTimeout(function(){  document.getElementById("status").value =g; }, 600);
   	 
 	var h=$('#media1').val();
   	 setTimeout(function(){  document.getElementById("media").value =h; }, 600); */
   	 
   	 $('#search').on("click",function(){
   		// $("#example td").remove();
   	var media=$('#media').val();
   	var status=$('#status').val();
   	if(media==''){	 
   		alert("Media is mandatory");	 
   		
   		return false;
   		}
   	if(status==''){
   			alert("Status is mandatory");
   			return false;
   		}
  /*  	else{
   		$("#loaderHidden").fadeTo(200, 1); 
   		document.getElementById('loader').style.display = "block";
   			 
   		}
   	$("#loaderHidden").fadeOut();  */
   	
   			 
   	   });
	 });
		
		
		
		
 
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
        <nav class="top1 navbar navbar-default navbar-fixed-top" role="navigation" style="margin-bottom: 0">
            <div class="navbar-header">
                <button type="button" class="navbar-toggle" data-toggle="collapse" data-target=".navbar-collapse">
                    <span class="sr-only">Toggle navigation</span>
                    <span class="icon-bar"></span>
                    <span class="icon-bar"></span>
                    <span class="icon-bar"></span>
                </button>
				 <a  href="index"><img src="images/logo.png" width="150px" align="top" style="float:left;"/> </a> 
              <!-- <a class="navbar-brand" href="index"> WelCome To Finonyx Admin Panel</a> -->
            </div>
            <!-- /.navbar-header -->
            <ul class="nav navbar-nav navbar-right">
			    <li class="dropdown">
			    <br>
	        			<a href="#" class="dropdown-toggle" data-toggle="dropdown"><img width="30px" src="images/logout.png"></a>
	        		<ul class="dropdown-menu">	
					<li class="dropdown-menu-header text-center">
							<strong></strong>
						</li> 
						 <c:set var="contextPath" value="${pageContext.request.contextPath}"/>
						<li class="m_2"><a href="${contextPath}/account/logout.html"><i class="fa fa-lock"></i> Logout</a></li>	
	        		</ul>
	      		</li>
			</ul>
			<!-- <form class="navbar-form navbar-right">
              <input type="text" class="form-control" value="Search..." onfocus="this.value = '';" onblur="if (this.value == '') {this.value = 'Search...';}">
            </form> -->
			<br>
           <div class="navbar-default sidebar" role="navigation">
                 <div class="sidebar-nav navbar-collapse">
                      <ul class="nav" id="side-menu">
                      
                     
                         <li>
                            <a href="#" class="Charg"><i class="fa fa-check-square-o nav_icon"></i>Charge<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                              <li>
                                    <a href="Charge" class="Charge_Details">Details</a>
                                </li>
                             
								 <li>
                                    <a href="Charge_summary" class="ChargeSummary" >Summary</a>
                                </li>
                                
                           
                            </ul>
                            <!-- /.nav-second-level -->
                        </li>
                        <li>
                            <a href="#"><i class="fa fa-check-square-o nav_icon"></i>Customer<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                                <li>
                                    <a href="customermaintenance">Details</a>
                                  
                                </li>
                                <li>
                                    <a href="cust_summary">Summary</a>
                                  
                                </li>
                             
                            </ul>
                            <!-- /.nav-second-level -->
                        </li>
                         <!-- <li>
                            <a href="#" ><i class="fa fa-check-square-o nav_icon"></i>Group<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                                <li>
                                    <a href="GroupCreation">Details</a>
                                  
                                </li>
                                <li>
                                    <a href="GroupSummary" >Summary</a>
                                  
                                </li>
                             
                            </ul>
                            /.nav-second-level
                        </li> -->
                        <li>
                            <a href="#"><i class="fa fa-check-square-o nav_icon"></i>Message<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                                <li>
                                    <a href="messagemaintenance">Details</a>
                                  
                                </li>
                                <li>
                                    <a href="message_summary">Summary</a>
                                  
                                </li>
                             
                            </ul>
                            <!-- /.nav-second-level -->
                        </li>
                        <!--  <li>
                            <a href="#" class="paym"><i class="fa fa-check-square-o nav_icon"></i>Payment<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                              <li>
                                    <a href="Payment" class="Payment_Details">Details</a>
                                </li>
                             
								 <li>
                                    <a href="Payment_summary" class="PaymentSummary" >Summary</a>
                                </li>
                                
                           
                            </ul>
                            /.nav-second-level
                        </li> -->
                        <!--  <li>
                            <a href="#" ><i class="fa fa-check-square-o nav_icon"></i>Parameters<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                              <li>
                                    <a href="propertylist.html" >Details</a>
                                </li>
                             
								 <li>
                                    <a href="propertylist_summary.html"  >Summary</a>
                                </li>
                                
                           
                            </ul>
                            /.nav-second-level
                        </li> -->
                       <!--  <li>
                            <a href="#"><i class="fa fa-check-square-o nav_icon"></i>Promotions<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                                <li>
                                    <a href="promotions">Details</a>
                                  
                                </li>
                                <li>
                                    <a href="promotion_summary">Summary</a>
                                  
                                </li>
                             
                            </ul>
                            /.nav-second-level
                        </li> -->
                      <!--   <li>
                            <a href="#" ><i class="fa fa-check-square-o nav_icon"></i>Prospects<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                              <li>
                                    <a href="noncustomers"  >Details</a>
                                </li>
                             
								 <li>
                                    <a href="noncustomer_summary" >Summary</a>
                                </li>
                                
                           
                            </ul>
                            /.nav-second-level
                        </li> -->
                        <li>
                            <a href="#" ><i class="fa fa-check-square-o nav_icon"></i>Role<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                                <li>
                                    <a href="Roles" >Details</a>
                                  
                                </li>
                                <li>
                                    <a href="summary" class="side">Summary</a>
                                  
                                </li>
                             
                            </ul>
                            <!-- /.nav-second-level -->
                        </li>
             
                           <li>
                             <a href="#" ><i class="fa fa-check-square-o nav_icon"></i>User<span class="fa arrow"></span></a>
                           <ul class="nav nav-second-level">
                               
                                <li>
                                    <a href="user_creation" >Details</a>
                                  
                                </li>
                                <li>
                                    <a href="user_summary">Summary</a>
                                  
                                </li>
                                
                             
                            </ul>
                            <!-- /.nav-second-level -->
                        </li>
                        <!-- <li>
                            <a href="#" ><i class="fa fa-check-square-o nav_icon"></i>Uploads<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                                <li>
                                    <a href="uploads" >Details</a>
                                  
                                </li>
                               <li>
                                    <a href="uploadserror">Error</a>
                                  
                                </li>
                             
                            </ul>
                            /.nav-second-level
                        </li> -->
                          <li>
                            <a href="#"  class="side"><i class="fa fa-check-square-o nav_icon"></i>Others<span class="fa arrow"></span></a>
                            <ul class="nav nav-second-level">
                               
                              <li>
                                    <a href="changepassword">Change Password</a>
                                </li>
                             <li>
                                    <a href="session_terminatn">Terminate Session</a>
                                </li>
								 <li>
                                    <a href="AuditScreen" class=" ">Application Audit</a>
                                </li>
                                              <li>
                      <a href="Jobs">Jobs</a>
                      </li>
                        <li>
                      <a href="Stats" class="side">Statistics</a>
                      </li>
                            </ul>
                            <!-- /.nav-second-level -->
                        </li>
                      
                            </ul>
                            <!-- /.nav-second-level -->
                        
                </div>
                <!-- /.sidebar-collapse -->
            </div>
            <!-- /.navbar-static-side -->
        </nav>
        <div id="page-wrapper">
         <div class = "container-fluid">
         <div class="row">
             <nav class="navbar-static-top user_login"  style="margin-left:0px;margin-right:0px;">
             <div style="padding-left:3px;padding-right:3px;">
            <p  href="#"> Welcome ${username}<span style="float:right;">Last Login:${last_logging}</span></p>
            </div>
            </nav>
             <%-- <div style="border-bottom:3px solid black;margin:5px;"><p> Welcome ${user_id}<span style="float:right">Last Login Date Is :${last_logging}</span></p></div> --%>
       </div>
       </div>
        <div class="graphs">
   <!--main page code starts here -->
   
  <div class="container-fluid">


<form class="form-horizontal" method="post" action="Stats">
 <nav class="navbar-static-top screenhead"  >
     <br>
 <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Statistics</h3>
 </nav>
 <br><br><br><br>
 <!-- text fields div starts here -->
  <div class="TopSpacechangepwd">
   <div id ="loaderHidden">
<div id ="loader" class="spinner">
  <div class="bounce1"></div>
  <div class="bounce2"></div>
  <div class="bounce3"></div>
</div>
</div>
    <div class="form-group" id="div1">
      <label class="control-label col-sm-2" for="pwd">Media<label style="color: red;padding-left:10px;">*</label></label>
      <div  class="col-sm-3" >
      <select class="form-control" id=media name="media" required>
      <option value="">Select the Media</option>
      <option value="SMS">SMS</option>
      <option value="EMAIL">EMAIL</option>
      <option value="APP">APP</option>
      </select>
      </div>
      </div>
        
      <div class="form-group" >
        <label class="control-label col-sm-2" for="pwd" >Date<label style="color: red;padding-left:10px;">*</label></label>
   <div class="col-sm-3">          
    <input  class="form-control" type="text"   id="txtFrom"  readonly name="date" value="" >
      </div>
     
      <!-- <div  class="col-sm-3" >
      <select class="form-control" id="status" name="status"  required>
      <option value="">Select the Status</option>
      <option value="Success">Success</option>
      <option value="Failure">Failure</option>
      </select>
      </div> -->
      <label class="control-label col-sm-1 col-xs-12" for="pwd" ></label>
        <div class="col-sm-1 col-xs-12" >
        <div id="mybtn" class="row text-center form-group"> 
  <button  class="btn btn-primary" type="submit" name="action" id="search" value="Search"  style="padding-left:29px;padding-right:29px;"> Search</button>
      </div>
      </div> 
    </div>
    
     <div class="form-group">
        <label  class="control-label col-sm-2" for="pwd">Show </label>
       <div  class="col-sm-3" >
      <select class="form-control"   id="no_entries" name="no_entries" >
  <option value="10" selected >10</option>
  <option value="25">25</option>
  <option value="50">50</option>
  <option value="100">100</option>
  <option value="1000">1000</option>
</select>  
</div>
</div>
     
<!--    <div id="mybtn" class="row text-center form-group"> 
  <button  class="btn btn-primary" type="submit" name="action" id="search" value="Search" onclick="getValue();return true;" style="padding-left:29px;padding-right:29px;"> Search</button>
      </div>  -->
 <br>
 <%-- <div class="form-group">
      <label class="control-label col-sm-2" for="pwd">Total Count</label>
      <div class="col-sm-3">
      <input class="form-control" type="text" id="t_list" name="t_list"  value="${t_list}"  READONLY>
      </div>
     
       </div> 
       <div class="form-group">
        <label class="control-label col-sm-2" for="pwd" id="lable" >
      
        </label>
        <div  class="col-sm-3">
      <input class="form-control" type="text" id="list" name="list" value="${list}" READONLY>
      </div>--%>
       <label class="control-label col-sm-1 col-xs-12" for="pwd" ></label>
        <div class="col-sm-1 col-xs-12" >
        <!-- <div id="mybtn" class="row text-center form-group"> 
  	<button  class="btn btn-primary" type="submit" name="action" id="Resend" value="Resend" onclick="return getValue();" style="padding-left:29px;padding-right:29px;" >Resend</button> 
      </div> -->
      </div> 
      </div>
  <%-- <input type="hidden" name="status1" id="status1" value="${status}">
  <input type="hidden" name="media1" id="media1" value="${media}">
  <input type="hidden" name="row_val" id="row_val" > --%>
  
  <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
<%-- <jsp:include page="/WEB-INF/views/includes/bodyforstats.jsp"/> --%> 
<!-- <div class="table-responsive">
 <div id="pagination">
<table id="example" class="display" cellspacing="0" width="100%" border=1  style="overflow-x:auto;background-color:#2B5979;">
				<thead>
					<tr style="color:#ffffff;">
						<th>Operation ID</th>
                         <th>Ref no</th>
                         <th>Acc no</th>
                         <th>Date</th>
                          <th>Customer no</th>
                         <th>Message</th>
                        
					</tr>
				</thead>
			</table>
			</div>
			</div>
			<div class="table-responsive">
			 <div id="pagination1">
			   <input type="hidden" id="checkbox_val" name="checkbox_val" >
			<table id="example1" class="display" cellspacing="0" border=1  width="100%" style="text-align:center; vertical-align: middle;background-color:#2B5979;">
				<thead>
					<tr style="color:#ffffff;">
					  <th><input name="select_all" class="checks" id="example-select-all" type="checkbox" /></th>
						<th>Operation ID</th>
                         <th>Ref no</th>
                         <th>Acc no</th>
                         <th>Date</th>
                          <th>Customer no</th>
                         <th>Error Message</th>
                        
					</tr>
				</thead>
			</table>
			</div>
			</div> -->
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
    $(".nav a").click(function(){
		  $("a").removeClass("side");
		  $(this).addClass("side");
		});
});
	</script>
<script type="text/javascript">
/* $(document).ready(function(){
	var data =eval('${summary}');
	//alert(data);
	var table = $('#example').DataTable( {
		 "data": data,
		  "columns": [
		    { "mData": "operation" },
		    { "mData": "ref_no",sDefaultContent: ''},
		    { "mData": "acc_no"},
		    { "mData": "date"},
		    { "mData": "cust_no"},
		    { "mData": "msg"}
		    
		  ],
		  "paging":true
		});
	
	 
}); */


</script>	
	<script type="text/javascript">
$(document).ready(function(){
	
	
	
	 // Handle click on "Select all" control
	  
	 
	 
});

 function getValue() {
	 
	 document.getElementById("checkbox_val").value =str; 
	
    var size=  document.getElementById("row_val").value;
    var checks = document.getElementsByClassName('checks');
     var str = '';
             var oTable = $('#example1').dataTable();
      	   var rowcollection = oTable.$(".checks:checked", {"page": "all"});
      	   rowcollection.each(function(index,elem){
      	   var checkbox_value = $(elem).val();
      	 str += checkbox_value + ",";
      	
      	   });
      	  if(str==''){
      		  alert("Please Select the Transaction");
      		 return false; 
      	  }
      	 document.getElementById("checkbox_val").value =str; 
        } 
    

</script>
</body>
</html>
