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
 <!-- <script type="text/javascript" src="js/jquery.simplePagination.js"></script>  -->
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
<!-- <script type="text/javascript" src="js/jquery-1.12.1.min.js"></script>  -->
<!-- <script src="js/main.js"></script> -->
	<script type="text/javascript">
	 function myFunction() {
		  // Declare variables 
		  var input, filter, table, tr, td, i, txtValue;

		  input = document.getElementById("myInput");
		  filter = input.value.toUpperCase();
		  table = document.querySelector("#myTable tbody");
		  tr = table.getElementsByTagName("tr");

		  // Loop through all table rows, and hide those who don't match the search query
		  for (i = 0; i < tr.length; i++) {
		    tds = tr[i].querySelectorAll("td");

		    if (tds.length) {
		      txtValue = tr[i].innerText.trim();

		      if (txtValue.toUpperCase().indexOf(filter) > -1) {
		        tr[i].style.display = "";
		      } else {
		        tr[i].style.display = "none";
		      }
		    }
		  }
		} 
	
	
	$(document).ready(function(){
		var perPage =${page_id};
		var lastPage= ${lastPageNo}
		 if(perPage == 1)
		   {
		   document.getElementById("previous").disabled = true;
		   }
		 else
			 {
			 
			 }
		 
		 if(Number(lastPage) <= Number(perPage))
		   {
		   document.getElementById("next").disabled = true;
		   }
		 
		 else
		 {
		 
		 }
		/* $.post('count', {
			action:'Search',media:media,status:status
		     	
		     }, function(response) {
		   $.each(response, function(index, value) {
			   document.getElementById('lable').innerHTML ="Success Count";
				 document.getElementById('t_list').value=response[index].t_list; 
				 document.getElementById('list').value =response[index].list; */
			   
			   /* if(status=='Failure'){
				 document.getElementById('lable').innerHTML ="Failure Count";
				 document.getElementById('t_list').value =response[index].t_list;
				 document.getElementById('list').value =response[index].list;
			   }else{
				 
				 
			   } */
			   
			   
		 /*   });
		     }); */
		
		$('#Search').click(function(){
			  $("#loaderHidden").fadeTo(200, 1); 
				document.getElementById('loader').style.display = "block";
				  $("html").addClass("htmlcss");
		});
	 
		});
	
	
	 $(function () {
			
		 /* document.getElementById('lable').innerHTML ="Success Count";
		 document.getElementById('pagination1').style.display ="none"; */
		/*  var g=$('#status1').val();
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
	   	
	   	
	   			 
	   	   });
		 });
	
	function make(e) {
		 $("#loaderHidden").fadeTo(200, 1); 
			document.getElementById('loader').style.display = "block";
			  $("html").addClass("htmlcss");
	}

	 $(function () {

	   	var g=$('#auth_stat1').val();
	   	if(g != "" && g != null)
	   		{
	   	 setTimeout(function(){  document.getElementById("AUTH_STAT").value =g; }, 600);
	   		}
	   	
	});
	$(function () {

		var l=$('#chargeclass1').val();
		if(l != "" && l != null)
	{
		 setTimeout(function(){  document.getElementById("chargeclass").value =l; }, 600);
	}
	});
	$(function () {

		var d=$('#Currency1').val();
		if(d != "" && d != null)
	{
		 setTimeout(function(){  document.getElementById("Currency").value =d; }, 600);
	}
	});
	$(function () {

		var j=$('#Chargetype1').val();
		if(j != "" && j != null)
	{
		 setTimeout(function(){  document.getElementById("Chargetype").value =j; }, 600);
	}
	});
	$(function () {

		var k=$('#record').val();
		if(k != "" && k != null)
		{
		 setTimeout(function(){  document.getElementById("RECORD_STAT").value =k; }, 600);
		}
	});

	 function alphaOnly(event) {
		  var key = event.keyCode;
		  return ((key >= 65 && key <= 90) || key == 8);
		};
		$(function () {
		   $('#chargeclass').bind('keypress', function (e) {
			    if ($('#chargeclass').val().length == 0) {
			        if (e.which == 32) { //space bar
			            e.preventDefault();
			        }
			        var valid = (e.which >= 48 && e.which <= 57) || (e.which >= 65 && e.which <= 90) || (e.which >= 97 && e.which <= 122);
			        if (!valid) {
			            e.preventDefault();
			        }
			    } else {
			        var valid = (e.which >= 48 && e.which <= 57) || (e.which >= 65 && e.which <= 90) || (e.which >= 97 && e.which <= 122 || e.which == 32 || e.which == 95 || e.which == 8);
			        if (!valid) {
			            e.preventDefault();
			        }
			    }
			});
		});
		function AvoidSpace(event) {
		    var k = event ? event.which : window.event.keyCode;
		    if (k == 32) return false;
		}
	
	
	
	
    </script>
<style>

/* .democlass ul, .democlass ul li, .democlass ul li a { color: black; }  */
/*  a {
  color: black;
}  */

table {
 
 
}

 .active {
  background-color: black;
  color:white;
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
      
       <div id="page-wrapper">
       
      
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
 <input type="hidden" name="status1" id="status1" value="${s}">
  <input type="hidden" name="media1" id="media1" value="${m}">
   <input type="hidden" name="size1" id="size1" value="${size1}">
    <input type="hidden" name="lastPageNo" id="lastPageNo" value="${lastPageNo}">
     <input type="hidden" name="page_id" id="page_id" value="${page_id}">
     <input type="hidden" name="no_entries1" id="no_entries1" value="${no_entries}"> 
    
  <input type="hidden" name="row_val" id="row_val" >

    <div class="form-group" id="div1">
      <c:choose>
   <c:when test="${m=='SMS'}">
     
   <label class="control-label col-sm-2" for="pwd">Media<label style="color: red;padding-left:10px;">*</label></label>
      <div  class="col-sm-3" >
      <select class="form-control" id=media name="media" >
      <option value="">Select the Media</option>
      <option value="SMS" selected>SMS</option>
      <option value="EMAIL">EMAIL</option>
      <option value="APP">APP</option>
      </select>
      </div>
   

   </c:when>
     <c:when test="${m=='EMAIL'}">
     
 <label class="control-label col-sm-2" for="pwd">Media<label style="color: red;padding-left:10px;">*</label></label>
      <div  class="col-sm-3" >
      <select class="form-control" id=media name="media" >
      <option value="">Select the Media</option>
      <option value="SMS" >SMS</option>
      <option value="EMAIL" selected>EMAIL</option>
      <option value="APP">APP</option>
      </select>
      </div>
   </c:when>    
   <c:otherwise>
<label class="control-label col-sm-2" for="pwd">Media<label style="color: red;padding-left:10px;">*</label></label>
      <div  class="col-sm-3" >
      <select class="form-control" id=media name="media" >
      <option value="">Select the Media</option>
      <option value="SMS" >SMS</option>
      <option value="EMAIL" >EMAIL</option>
      <option value="APP"  selected>APP</option>
      </select>
      </div>


   </c:otherwise>
</c:choose>
      </div>
        
      <div class="form-group" id="div2">
       <c:choose>
   <c:when test="${s=='Success'}">
     
    <label class="control-label col-sm-2" for="pwd" >Status<label style="color: red;padding-left:10px;">*</label></label>
      <div  class="col-sm-3" >
      <select class="form-control" id="status" name="status" >
      <option value="">Select the Status</option>
      <option value="Success" selected>Success</option>
      <option value="Failure">Failure</option>
      </select>
      </div>
   </c:when> 

   
   <c:otherwise>
<label class="control-label col-sm-2" for="pwd" >Status<label style="color: red;padding-left:10px;">*</label></label>
      <div  class="col-sm-3" >
      <select class="form-control" id="status" name="status" >
      <option value="">Select the Status</option>
      <option value="Success" >Success</option>
      <option value="Failure" selected>Failure</option>
      </select>
      </div>


   </c:otherwise>
</c:choose> 
      <label class="control-label col-sm-1 col-xs-12" for="pwd" ></label>
        <div class="col-sm-1 col-xs-12" >
        <div id="mybtn" class="row text-center form-group"> 
  <button  class="btn btn-primary" type="submit" name="action" id="search" value="Search"  style="padding-left:29px;padding-right:29px;"> Search</button>
      </div>
      </div> 
    </div>
     
<!--    <div id="mybtn" class="row text-center form-group"> 
  <button  class="btn btn-primary" type="submit" name="action" id="search" value="Search" onclick="getValue();return true;" style="padding-left:29px;padding-right:29px;"> Search</button>
      </div>  -->
 <br>
  <div class="form-group">
      <label class="control-label col-sm-2" for="pwd">Total Count</label>
      <div class="col-sm-3">
      <input class="form-control" type="text" id="t_list" name="t_list"  value="${t_count}"  READONLY>
      </div>
     
       </div> 
       <div class="form-group">
        <label class="control-label col-sm-2" for="pwd" id="lable" > Success Count
      
        </label>
        <div  class="col-sm-3">
      <input class="form-control" type="text" id="list" name="list" value="${s_count}" READONLY>
      </div>
       <label class="control-label col-sm-1 col-xs-12" for="pwd" ></label>
        <div class="col-sm-1 col-xs-12" >
        <!-- <div id="mybtn" class="row text-center form-group"> 
  	<button  class="btn btn-primary" type="submit" name="action" id="Resend" value="Resend" onclick="return getValue();" style="padding-left:29px;padding-right:29px;" >Resend</button> 
      </div> -->
      </div> 
      </div>
      <div class="form-group" id="div1">
      <c:choose>
   <c:when test="${no_entries=='10'}">
     
   <label class="control-label col-sm-2" for="pwd">Show</label>
      <div  class="col-sm-3" >
      <select class="form-control" id="no_entries" name="no_entries" >
       <option value="10" selected >10</option>
  <option value="25">25</option>
  <option value="50">50</option>
  <option value="100">100</option>
   <option value="1000" >1000</option>
      </select>
      </div>
   

   </c:when>
     <c:when test="${no_entries=='25'}">
     
   <label class="control-label col-sm-2" for="pwd">Show</label>
      <div  class="col-sm-3" >
      <select class="form-control" id="no_entries" name="no_entries" >
       <option value="10" selected >10</option>
  <option value="25" selected>25</option>
  <option value="50">50</option>
  <option value="100">100</option>
   <option value="1000" >1000</option>
      </select>
      </div>
   </c:when>    
   
   <c:when test="${no_entries=='50'}">
     
   <label class="control-label col-sm-2" for="pwd">Show</label>
      <div  class="col-sm-3" >
      <select class="form-control" id="no_entries" name="no_entries" >
       <option value="10" selected >10</option>
  <option value="25" >25</option>
  <option value="50" selected>50</option>
  <option value="100">100</option>
  <option value="1000" >1000</option>
      </select>
      </div>
   </c:when>
   
   <c:when test="${no_entries=='100'}">
     
   <label class="control-label col-sm-2" for="pwd">Show</label>
      <div  class="col-sm-3" >
      <select class="form-control" id="no_entries" name="no_entries" >
       <option value="10" selected >10</option>
  <option value="25" >25</option>
  <option value="50" >50</option>
  <option value="100" selected>100</option>
  <option value="1000" >1000</option>      
      </select>
      </div>
   </c:when>
   
   <c:otherwise>
 <label class="control-label col-sm-2" for="pwd">Show</label>
      <div  class="col-sm-3" >
      <select class="form-control" id="no_entries" name="no_entries" >
       <option value="10" selected >10</option>
  <option value="25" >25</option>
  <option value="50" >50</option>
  <option value="100" >100</option>
  <option value="1000" selected>1000</option>
      </select>
      </div>


   </c:otherwise>
</c:choose>
      </div>
      <div  class="form-group">
    <div class="col-sm-9">
    </div>
     <label class=" control-label col-sm-1">Search: </label>
    <div class="col-sm-2">
    <input type="text" id="myInput" class="form-control" onkeyup="myFunction()" title="Type in a name">
          </div>
         <br>
        </div>
               
     <!--  <div class="container">
            <h2 align="center" class="text-primary"></h2>
            <div> </div> -->
             
            <!-- Table to show the data fetched from the db. --> 
              <!-- <div class="table-responsive" >           
            <table id="myTable" cellspacing="0" border=1  style="text-align:center; vertical-align: middle;">  -->          
             <div class="table-responsive" >
            <table id="myTable" class="display"   cellspacing="0" border=1  style="text-align:center; vertical-align: middle;width:100%;"> 
                <thead style="background-color:#2B5979;">
                 <tr style="color:#ffffff;">
                    <th height="50">Event</th><th>Ref No</th><th>Acc No</th><th>Date</th><th>Customer No</th>
                  </tr>
                </thead>
                <tbody>
                     <c:choose>
                     <c:when test="${m=='SMS'}">
                     <c:forEach var="stats" items="${list1}">
                      <tr height="50" >
                        <td>${stats.operation}</td><td>${stats.reference_no}</td><td>${stats.acc_no}</td><td>${stats.datestamp}</td><td>${stats.customer_no}</td> 
                      </tr>
                    </c:forEach>
                     
                     
                     </c:when>
                     
                      <c:when test="${m=='EMAIL'}">
                     <c:forEach var="stats" items="${list1}">
                      <tr height="50">
                        <td>${stats.operation}</td><td>${stats.reference_no}</td><td>${stats.acc_no}</td><td>${stats.datestamp}</td><td>${stats.customer_no}</td> 
                      </tr>
                    </c:forEach>
                     
                     
                     </c:when>
                     
                      <c:otherwise>
                       
                        <c:forEach var="stats" items="${list1}">
                      <tr height="50">
                        <td>${stats.operation}</td><td>${stats.reference_no}</td><td>${stats.acc_no}</td><td>${stats.datestamp}</td><td>${stats.customer_no}</td> 
                      </tr>
                    </c:forEach>
                                             
                      </c:otherwise>
                    
                     </c:choose> 
                       <c:choose>
                        <c:when test="${s_count == 0}">
                         <tr height="50">
                         <td colspan="5">
                         No Data Available
                         </td>
                        </tr>
                        </c:when>
                        </c:choose>
                </tbody>
              </table>
              </div>
            <br>
             
  
                <div id="pagediv">
               <button class="btn btn-primary" id="previous" value="previous"><a style="color: #ffffff;" href="stats_page?pageNo=${page_id-1}&media=${m }&status=${s }&t_count=${t_count }&action=${action }&no_entries=${no_entries }">&laquo; Previous Page</a></button>
   
              
              <c:forEach var="i" begin="1" end="${lastPageNo}" >
		
               <a class="page1" id='tablepage${i}' value='${i}'   onclick="colorchange" href="stats_page?pageNo=${i }&media=${m }&status=${s }&t_count=${t_count }&action=${action }&no_entries=${no_entries } ">${i }</a>   
                
                </c:forEach>
                 <button class="btn btn-primary" id="next" value="next"><a style="color: #ffffff;" href="stats_page?pageNo=${page_id+1}&media=${m }&status=${s }&t_count=${t_count }&action=${action }&no_entries=${no_entries }">Next Page &raquo;</a></button> 
              <!-- </ul> -->
              </div>  
       <!--  </div>   -->      
 
<%--  <jsp:include page="/WEB-INF/pages/statisticsPageId.jsp"/>  --%>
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
       </div>
      <!-- /#page-wrapper -->
   </div> 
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
$(document).ready(function(){
	var perPage =${page_id};
	var a=document.getElementById("page_id").value;
	var number = Number(perPage);
	var page = "tablepage"
	var pagef = "'"+page+"'";
	
			
	document.getElementById("tablepage"+number).setAttribute("class", "active");	
	
		
    var pageParts = $(".page1");
    var start1=perPage-10;
    var end1=perPage+10;
   
   if(perPage<10)
	  {
	   start1=0;
	   end1=20;
	   //alert(perPage);
	  pageParts.hide()
      .slice(start1, end1).show()
	  }
    
    
    pageParts.hide()
    .slice(start1, end1).show(); 
});
	</script>
	
	
</body>
</html>
