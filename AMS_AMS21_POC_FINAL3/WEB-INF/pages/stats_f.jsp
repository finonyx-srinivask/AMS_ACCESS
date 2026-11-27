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
		var lastPage= ${lastPageNo};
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
		
		$('#select-all').click(function(event) {   
			//alert("hello");
		    if(this.checked) {
		        // Iterate each checkbox
		        $(':checkbox').each(function() {
		            this.checked = true;                        
		        });
		    } else {
		        $(':checkbox').each(function() {
		            this.checked = false;                       
		        });
		    }
		});
		/* $('#select-all').on('click', function(){
			
			alert("hello");
		      // Check/uncheck all checkboxes in the table
		      var rows = table.rows;
		    alert("rows");
		      $('input[type="checkbox"]', rows).prop('checked', this.checked);
		      
		      var rowData = table.rows( rows ).data();
			   alert("rowData"+rowData.length); */
			   
			  // document.getElementById("row_val").value =rowData.length;
		   	
		
		 /* var status2 = document.getElementById("status1").value;
		  
		  var model2 = document.getElementById("model1").value; */
		
		
		    
		
		/*  $('#Search').click(function(){
			  $("#loaderHidden").fadeTo(200, 1); 
				document.getElementById('loader').style.display = "block";
				  $("html").addClass("htmlcss");
		});  */
		/* 
		document.getElementById('Resend').style.visibility = 'hidden';
		 document.getElementById('lable').innerHTML ="Success Count";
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
	   		
	   
	   		
	   	$("#loaderHidden").fadeOut();  
	   	
	   			 
	   	   });
	 
		});
	
	
	
	function getValue(){
		var items=document.getElementsByName('checkbox_val');
		var selectedItems="";
		for(var i=0; i<items.length; i++){
			if(items[i].type=='checkbox' && items[i].checked==true)
				selectedItems+=items[i].value+",";
		}
		
		//alert(selectedItems);
		if(selectedItems==''){
 	   		  alert("Please select at least one record");
 	   		 return false; 
 	   	  }
 	   	 document.getElementById("selectedItems").value =selectedItems;
		
		
	}
	
	 	 
	   /* 	function getValue() {
	   		 alert("hello");
	   		var str1= document.getElementById("checkbox_val").value ;
	   		 alert(str1);
	   	 var size=  document.getElementById("row_val").value;
	   	 //alert(size);
	  /*  	 var checks = document.getElementsByClassName('checks');
	   	 alert(checks); 
	   	  var str = '';
	   	 $("input[name=checkbox_val]").each(function(){
	   		 
	   		 if($(this).is(":checked")){ 
	     		 alert("checked");
	     		str =str + document.getElementById("checkbox_val").value+",";
	     		alert(str);
	         } 
	   	 });
	   	   	  if(str==''){
	   	   		  alert("Please Select the Transaction");
	   	   		 return false; 
	   	   	  }
	   	   	 document.getElementById("checkbox_val").value =str; 
	   	     } */ 
		 
	
	function make(e) {
		 $("#loaderHidden").fadeTo(200, 1); 
			document.getElementById('loader').style.display = "block";
			  $("html").addClass("htmlcss");
	}
/* 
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
	}); */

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
             <!-- Navigation -->
        <div id="page-wrapper">
      <%--    <div class = "container-fluid">
         <div class="row">
            <nav class="navbar-static-top user_login"  style="margin-left:0px;margin-right:0px;">
             <div style="padding-left:3px;padding-right:3px;">
            <p  href="#"> Welcome ${username}<span style="float:right;">Last Login:${last_logging}</span></p>
            </div>
            </nav>
             <div style="border-bottom:3px solid black;margin:5px;"><p> Welcome ${user_id}<span style="float:right">Last Login Date Is :${last_logging}</span></p></div>
       </div>
       </div> --%>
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
 <input type="hidden" name="status1" id="status1" value="${status}">
  <input type="hidden" name="media1" id="media1" value="${media}">
  <input type="hidden" name="lastPageNo" id="lastPageNo" value="${lastPageNo}">
   <input type="hidden" name="no_entries1" id="no_entries1" value="${no_entries}"> 
    <input type="hidden" name="page_id" id="page_id" value="${page_id}">
  <input type="hidden" name="row_val" id="row_val" >
 <!-- text fields div starts here -->
 
 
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
       <label class="control-label col-sm-2" for="pwd" >Date<label style="color: red;padding-left:10px;">*</label></label>
   <div class="col-sm-3">          
    <input  class="form-control" type="text"   id="txtFrom"  readonly name="date" value="${date}" >
      </div>
  
     
      <label class="control-label col-sm-1 col-xs-12" for="pwd" ></label>
        <div class="col-sm-1 col-xs-12" >
        <div id="mybtn" class="row text-center form-group"> 
  <button  class="btn btn-primary" type="submit" name="action" id="search" value="Search"  style="padding-left:29px;padding-right:29px;"> Search</button>
      </div>
      </div> 
        </div> 
      <br>
       <div class="form-group">
      <label class="control-label col-sm-2" for="pwd">Total Count</label>
      <div class="col-sm-3">
      <input class="form-control" type="text" id="t_list" name="t_list"  value="${t_count}"  READONLY>
      </div>
     
       </div> 
       <div class="form-group">
        <label class="control-label col-sm-2" for="pwd" id="lable" > Failure Count
      
        </label>
        <div  class="col-sm-3">
      <input class="form-control" type="text" id="list" name="list" value="${s_count}" READONLY>
      </div>
       <label class="control-label col-sm-1 col-xs-12" for="pwd" ></label>
        <div class="col-sm-1 col-xs-12" >
         <div id="mybtn" class="row text-center form-group"> 
  	<button  class="btn btn-primary" type="submit" name="action" id="Resend" value="Resend"  onclick="return getValue();" style="padding-left:29px;padding-right:29px;" >Resend</button> 
      </div> 
      </div> 
      </div>
      <div class="form-group">
        <label class="control-label col-sm-2" for="pwd" id="lable" > Success Count
      
        </label>
        <div  class="col-sm-3">
      <input class="form-control" type="text" id="list" name="list" value="${f_count}" READONLY>
      </div>
      </div>
      
      <input type="hidden" id="checkbox_val" name="checkbox_val" >
       <input type="hidden" id="selectedItems" name="selectedItems"  >
       
       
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
        <!-- <h2 align="center" class="text-primary"></h2><hr /> 
            
            
            <div> </div> -->
             
            <!-- Table to show the data fetched from the db. -->  
            <div class="table-responsive" >           
           <table id="myTable" class="display" cellspacing="0" border=1  style="text-align:center; vertical-align: middle;width:100%;">
                <thead style="background-color:#2B5979;">
                 <tr style="color:#ffffff;">
                   
                  
                     <th><input class="checks"  name="select-all" id="select-all" type="checkbox" />Select All</th><th>Event</th><th>Ref no</th><th>Acc no</th><th>Date</th><th>Customer no</th><th>Error Message</th>
                  </tr>
                </thead>
                <tbody style="text-align:center; vertical-align: middle;">
                     <c:choose>
                     <c:when test="${m=='SMS'}">
                     <c:forEach var="stats" items="${list1}">
                      <tr height="50">
                        <td><input type="checkbox"  class="checks"  name="checkbox_val" id="checkbox_val" value="${stats.alert_ref_no}"  />&nbsp;</td><td>${stats.operation}</td><td>${stats.reference_no}</td><td>${stats.acc_no}</td><td>${stats.datestamp}</td><td>${stats.customer_no}</td><td>${stats.sms_fail_reason}</td> 
                      </tr>
                    </c:forEach>
                     
                     
                     </c:when>
                     
                      <c:when test="${m=='EMAIL'}">
                     <c:forEach var="stats" items="${list1}">
                      <tr height="50">
                       <td><input type="checkbox"  class="checks"  name="checkbox_val" id="checkbox_val" value="${stats.alert_ref_no}"  />&nbsp;</td> <td>${stats.operation}</td><td>${stats.reference_no}</td><td>${stats.acc_no}</td><td>${stats.datestamp}</td><td>${stats.customer_no}</td><td>${stats.email_fail_reason}</td> 
                      </tr>
                    </c:forEach>
                     
                     
                     </c:when>
                     
                      <c:otherwise>
                       
                        <c:forEach var="stats" items="${list1}">
                      <tr height="50">
                       <td><input type="checkbox"  class="checks"  name="checkbox_val" id="checkbox_val" value="${stats.alert_ref_no}"  />&nbsp;</td> <td>${stats.operation}</td><td>${stats.reference_no}</td><td>${stats.acc_no}</td><td>${stats.datestamp}</td><td>${stats.customer_no}</td><td>${stats.push_fail_reason}</td> 
                      </tr>
                    </c:forEach>
                                             
                      </c:otherwise>
                      
                     </c:choose> 
                       <c:choose>
                        <c:when test="${s_count == 0}">
                         <tr height="50">
                         <td colspan="7">
                         No Data Available
                         </td>
                        </tr>
                        </c:when>
                        </c:choose>
                </tbody>
              </table>
              </div>
              <br>
             <!--   <div id="page-nav"></div>  -->
              <!-- Pagination links in spring mvc. -->             
               <button class="btn btn-primary" id="previous"><a style="color: #ffffff;" href="stats_page?pageNo=${page_id-1}&media=${m }&status=${s }&t_count=${t_count }&action=${action }&no_entries=${no_entries }">&laquo; Previous Page</a></button>  
     <%-- <c:if test="${page_id < 1}">
        <td ><a href="stats_page?pageNo=${page_id - 1}&media=${m }&status=${s }&t_count=${t_count }&no_entries=${no_entries }" onclick="myFunction_page()">Previous</a></td>
    </c:if> --%> 
                
              <!-- Pagination links in spring mvc. -->             
              <ul class="pagination pagination-sm">
              
              <c:forEach var="i" begin="1" end="${lastPageNo}" >
		
               <!--  <li class="page-item"> --><%-- <a  class="page1"  href="stats_page?pageNo=${i }&media=${m }&status=${s }&t_count=${t_count }&action=${action }&no_entries=${no_entries }" >${i }</a> --%>   <!-- </li>            class="page-link" -->
                <a class="page1" id='tablepage${i}' value='${i}'   onclick="colorchange" href="stats_page?pageNo=${i }&media=${m }&status=${s }&t_count=${t_count }&action=${action }&no_entries=${no_entries } ">${i }</a> 
                </c:forEach>
              </ul> 
               <!-- <div id="page-nav"></div>  -->
               
              
                <button class="btn btn-primary" id="next"><a style="color: #ffffff;" href="stats_page?pageNo=${page_id+1}&media=${m }&status=${s }&t_count=${t_count }&action=${action }&no_entries=${no_entries }">Next Page &raquo;</a></button> 
         
      
      
      
      
<!--          <div id="mybtn" class="row text-center form-group"> 
  <input  class="btn btn-primary" type="submit" name="action" id="Resend" value="Resend" onclick="getValue();" style="width:8%;" > 
      </div> -->
 
  
  
  <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
<%-- <jsp:include page="/WEB-INF/views/includes/bodyforstats_f.jsp"/>  --%>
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
	//if($('.page1').length() > 0) load_thankyou();    	
	var perPage =${page_id};
		var a=document.getElementById("page_id").value;
		 /* if(perPage == 1)
		   {
		   document.getElementById("previous").disabled = true;
		   }
		 
		 if(perPage == ${lastPageNo} )
		   {
		   document.getElementById("next").disabled = true;
		   } */
		
				var number = Number(perPage);
				var page = "tablepage"
				var pagef = "'"+page+"'";
			document.getElementById("tablepage"+number).setAttribute("class", "active");	
				/* }  */
        var pageParts = $(".page1");
        var numPages = document.getElementById("lastPageNo").value; 
        var start = document.getElementById("page_id").value; 
        var start1=perPage-10;
        var end1=perPage+10;
       
       if(perPage<10)
    	  {
    	   start1=0;
    	   end1=20;
    	  // alert(perPage);
    	  pageParts.hide()
          .slice(start1, end1).show()
    	  }
        
        
        pageParts.hide()
        .slice(start1, end1).show(); 
	
	$("#side-menu").metisMenu({
	    		   activeClass: 'active'
		});
	    	
	     	$("a.Others").addClass('active'); 
	     	$("a.OthersStatistics").addClass('active'); 
	    		
});





	</script>
	
	
</body>
</html>
