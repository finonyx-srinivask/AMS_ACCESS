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
	<script type="text/javascript">
	/*  function myFunction() {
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
 */

	$(document).ready(function(){
		$('#Search').click(function(){
			  $("#loaderHidden").fadeTo(200, 1);
				document.getElementById('loader').style.display = "block";
				  $("html").addClass("htmlcss");
		});

		});
	/* $(document).ready(function(){
		var perPage =${page_id};
		 var lastPage= 3;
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



		}); */
	function make(e) {
		 $("#loaderHidden").fadeTo(200, 1);
			document.getElementById('loader').style.display = "block";
			  $("html").addClass("htmlcss");
	}

 $(function () {

		   	var g=$('#from').val();
		   	 setTimeout(function(){  document.getElementById("RECORD_STAT").value =g; }, 600);

		 	var h=$('#auth').val();
		   	 setTimeout(function(){  document.getElementById("AUTH_STAT").value =h; }, 600);
	 });



 $(document).ready(function() {

		$('#Customer_Number').keypress(function(event) {

			var custno=document.getElementById("Customer_Number").value;
			var accno=document.getElementById("Account_Number").value;

			var RECORD_STAT=document.getElementById("RECORD_STAT").value;
			var AUTH_STAT=document.getElementById("AUTH_STAT").value;

		    var keycode = (event.keyCode ? event.keyCode : event.which);
		    if (keycode == '13') {



		    	if(custno=='' && accno=='' && RECORD_STAT=='' && AUTH_STAT=='')
		    		{

		              $('#Clear').click();
		    		}
		    	else
		    		{


		    		document.getElementById("Clear").value="";

		    		 $('#Search').click();
		    		    return false; //acts as e.preventDefault ie prevent default browser event



		    		}
		    }
		});


$('#Account_Number').keypress(function(event) {



			var accno=document.getElementById("Account_Number").value;
			var custno=document.getElementById("Customer_Number").value;

			var RECORD_STAT=document.getElementById("RECORD_STAT").value;
			var AUTH_STAT=document.getElementById("AUTH_STAT").value;


		    var keycode = (event.keyCode ? event.keyCode : event.which);
		    if (keycode == '13') {



		    	if(accno=='' && custno=='' && RECORD_STAT=='' && AUTH_STAT=='')
		    		{

		              $('#Clear').click();
		    		}
		    	else
		    		{


		    		document.getElementById("Clear").value="";

		    		 $('#Search').click();
		    		    return false; //acts as e.preventDefault ie prevent default browser event



		    		}
		    }
		});


	});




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
       <%--   <div class = "container-fluid">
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
<form class="form-horizontal" method="post" action="custview">
  <nav class="navbar-static-top screenhead"  >
     <br>
     <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Customer Summary</h3>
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
 <div class="form-group ">
      <label class="control-label col-sm-2" for="pwd">Customer NO</label>
      <div class="col-sm-3">
        <input type="text" class="form-control" id="Customer_Number"  name="Customer_Number" value="${cust}"  >
      </div>
       <div class="col-sm-1">
      </div>
      <label class="control-label col-sm-2" for="pwd" >Account NO</label>
       <div class="col-sm-3">
        <input type="text" class="form-control" id="Account_Number"  name="Account_Number" value="${acc}">
      </div>
    </div>
    <div class="form-group">
      <label class="control-label col-sm-2" for="pwd">Record Status</label>
      <div  class="col-sm-3" >
      <select class="form-control" id=RECORD_STAT name="RECORD_STAT">
      <option value="">Select the Status</option>
        <option value="O">Open</option>
          <option value="C">Close</option>
      </select>
      </div>
       <div class="col-sm-1">
      </div>
        <label class="control-label col-sm-2" for="pwd" >Auth Status</label>
      <div  class="col-sm-3" >
      <select class="form-control" id="AUTH_STAT" name="AUTH_STAT" >
      <option value="">Select the Auth Stat</option>
        <option value="A">Auth</option>
          <option value="U">UnAuth</option>
      </select>
      </div>
    </div>


    <div class="row text-center form-group">
    <br>
    <button type = "Submit"  name="action" value="Clear" id="Clear" class = "btn btn-primary"  style="padding-left:29px;padding-right:29px;">Clear</button>
  <button  class="btn btn-primary" id="Search" type="submit" name="action" value="Search"  style="padding-left:29px;padding-right:29px;"> Search</button>
      </div>
 <input type="hidden" name="from" id="from" value="${status}">

  <input type="hidden" name="auth" id="auth" value="${auth}">


    <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
<jsp:include page="/WEB-INF/views/includes/bodyforCustomerSummary.jsp"/>
   <%--  <input type="hidden" name="lastPageNo" id="lastPageNo" value="${lastPageNo}">
     <input type="hidden" name="page_id" id="page_id" value="${page_id}">
           <div  class="form-group">
    <div class="col-sm-9">
    </div>
     <label class=" control-label col-sm-1">Search: </label>
    <div class="col-sm-2">
    <input type="text" id="myInput" class="form-control" onkeyup="myFunction()" title="Type in a name">
          </div>
         <br>
        </div>
 <div class="table-responsive">
<table id="myTable" class="display" cellspacing="0" width="100%" border=1  style="overflow-x:auto;">
    <thead style="overflow-x:auto;background-color:#2B5979;">

            	<tr style="color:#ffffff;">
						<th>Customer NO</th>
                         <th>Name</th>
                         <th>Account NO</th>
                         <th>Language</th>
                         <th>Record Status</th>
                         <th>Auth Status</th>
                         <th>Version</th>

					</tr>

    </thead>
     <tbody>

                        <c:forEach var="stats" items="${summary}">
                      <tr height="50" style="text-align:center;">

                         <td><a onclick="make(event)" href="customer_list_Edit?id=${stats.ID}">${stats.customer_Number}</a></td>
                          <td>${stats.customer_Name}</td>
                           <td>${stats.account_Number}</td>
                            <td>${stats.lang_code}</td>
                             <td>${stats.RECORD_STAT}</td>
                              <td>${stats.AUTH_STAT}</td>
                              <td>${stats.version_No}</td>
                      </tr>
                    </c:forEach>

                </tbody>
</table>
</div>
<br> --%>
  <%-- <div id="pagediv">
               <button class="btn btn-primary" id="previous" value="previous"><a style="color: #ffffff;" href="cust_summary?pageNo=${page_id-1}">&laquo;Previous Page</a></button>

               <c:choose>
                     <c:when test="${lastPageNo >= 20}">
              <c:forEach var="i" begin="1" end="20" >

               <a class="page1" id='tablepage${i}' value='${i}'   onclick="colorchange" href="cust_summary?pageNo=${i}">${i}</a>

                </c:forEach>
                </c:when>
                <c:otherwise>
                 <c:forEach var="i" begin="1" end="3" >

               <a class="page1" id='tablepage${i}' value='${i}'   onclick="colorchange" href="cust_summary?pageNo=${i}">${i}</a>

                </c:forEach>
                </c:otherwise>
                </c:choose>
                 <button class="btn btn-primary" id="next" value="next"><a style="color: #ffffff;" href="cust_summary?pageNo=${page_id+1}">Next Page&raquo;</a></button>
              <!-- </ul> -->
              </div> --%>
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

	 	$("a.Customer").addClass('active');
		$("a.CustomerSummary").addClass('active');
	});
	</script>


</body>
</html>
