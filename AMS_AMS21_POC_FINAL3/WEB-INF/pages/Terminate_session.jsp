<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
 <%@ page import="java.util.List" %>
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
<title>Finonyx Admin Internet Banking </title>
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
     $(document).ready(function(){
    	 
    	 var p5 = document.getElementById("cr").value;
    	 if(p5==1){
    		   $("#submit").show();
    	   } 
    	   else{
    		   $("#submit").hide();
    	   } 
     });
    function checkAll(ele) {
         var checkboxes = document.getElementsByTagName('input');
         if (ele.checked) {
             for (var i = 0; i < checkboxes.length; i++) {
                 if (checkboxes[i].type == 'checkbox') {
                     checkboxes[i].checked = true;
                 }
             }
         } else {
             for (var i = 0; i < checkboxes.length; i++) {
                 console.log(i)
                 if (checkboxes[i].type == 'checkbox') {
                     checkboxes[i].checked = false;
                 }
             }
         }
     } 
     
     
            function getValue() {
               var size=  document.getElementById("size").value;
               var checks = document.getElementsByClassName('checks');
                var str = '';
                 var i;
                for ( i = 0; i <size; i++) {
                     
                    if ( checks[i].checked === true ) {
                        str += checks[i].value + " ";
                       
                    }
                }
                document.getElementById("val").value =str; 
            }
                         
        </script>
       <style>
       th{
    padding: 15px;
    text-align:center;
}
table{
    width:400px;
    border-collapse: collapse;
}
 table tr td {
	padding: 1px;
	width: 50px;
	word-wrap: break-word;
	 text-align:center;
} 
       </style>
</head>
<body>
<div id="wrapper">
     <!-- Navigation -->
           <jsp:include page="/WEB-INF/pages/head.jsp"/>
             <!-- Navigation -->
        <div id="page-wrapper">
   <%--       <div class = "container-fluid">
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
   <form method="POST" action="terminate_session" class="form-horizontal">
     <nav class="navbar-static-top screenhead"  >
     <br>
    <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Terminate session</h3>
          <div class="row ">
  <div class="btn-group col-sm-12">
      <button  type="Submit" class="btn btn-primary" id="submit" name="submit" Value="Terminate" onclick="getValue();return true;">Terminate</button>
</div>
</div>
    </nav>
    <br><br><br><br><br><br>
     <div class="TopSpacechangepwd">
     <div class="table-responsive" style="border:none;">
<table  border="1" width="100%" >
<tr style="background-color:#2B5979;padding-left:0px;color:#ffffff">
			<th> <input   type="checkbox" class="allchecks" name="chk[]" onchange="checkAll(this)"  ></th>
			<th>User ID</th>
		</tr>
    <tr>
    
   
  <% 
 List<String> ben= (List<String>)request.getAttribute("login_list");
 List<String>  loblist=ben;
 int size=loblist.size();
  String data = null;
for(int j=0;j<loblist.size();j++){

data =(String) loblist.get(j);
//session.setAttribute("data",data);
System.out.println("print the data value"+data);


%>
<tr>
 <td>
  <input   type="checkbox" class="checks" value="<%=data%>" >
  <input type="hidden" id="size" value="<%=size%>" >
 
</td>
<td style="text-align:center;">
<div class="form-group" style="margin-bottom:0px;">
<div class="col-sm-12" style="text-align:center;padding:5px;padding-left:15px;">
 <input style="border:none;width:90%;"  type="text" readonly value="<%=data%>" >
 </div>
 </div>
 </td>
</tr>
<%}%> 

 </tr> 
      </table> 
      </div>
         <input type="hidden" id="val" name="val" />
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
<!--       	<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.2.1/jquery.min.js"></script> -->
    	    <script type="text/javascript">
$(document).ready(function(){
	$("#side-menu").metisMenu({
    	    		   activeClass: 'active'
		 });
    	    	
    	     	$("a.Others").addClass('active'); 
    	     	$("a.OthersTerminateSession").addClass('active'); 
    	    		
	});
	</script>
</body>
</html>
