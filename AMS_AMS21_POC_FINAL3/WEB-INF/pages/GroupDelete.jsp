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

<style>	
#dynamic tr td
{
padding-left:3px;
}
 .form-group {
   margin-bottom: 2px; 
} 
th {
    padding: 15px;
    text-align:center;
    font-size: 14px;
    font-weight: 400;
    line-height: 1.42857143;
/*     white-space: nowrap; */
    word-wrap: break-word;
}

.wrap {
	min-width: 100%;
	-webkit-box-sizing:border-box;
}

.wrap table {
	min-width: 100%;
	table-layout: fixed;
	-webkit-box-sizing:border-box;
}
 table tbody tr td {
	/*  padding: 2px;  */
	border: 1px solid #aaa;
	word-wrap: break-word;
	align : right;
}  
.inner_table table tr td {
    padding-left: 2px;
	border: 1px solid black;
	-webkit-box-sizing:border-box;
	word-wrap: break-word;
	text-align : center;
} 
.inner_table1 table tr td {
    padding-left: 2px;
	border: 1px solid black;
	word-wrap: break-word;
	text-align : center;
} 
.inner_table {
	min-width: 100%;
	height: 192px;
	-webkit-box-sizing:border-box;
	 overflow-y: auto; 
	 overflow-x:scroll;
	
}
	.wrap1 {
	min-width:100% ;
}

.wrap1 table {
	min-width:100% ;
	table-layout: fixed;
}
	.inner_table1 {
	min-width:100% ;
	height: 192px;
	overflow-x: scroll;
	overflow-y:auto;
}	
</style>
<script type="text/javascript">
$(document).ready(function() {
	
	  $(window).keydown(function(event){
	    if(event.keyCode == 13) {	
	      event.preventDefault();
	      return false;
	    }
	  });
	});
</script>
<script type="text/javascript">
$(document).ready(function(){
	
	
	var grouptype=document.getElementById('grouptype').value;	
	if(grouptype=='P')
		{
		document.getElementById('cust_pros').value="P";	
		
		}
	else
	{
		document.getElementById('cust_pros').value="C";	
	}
	
	
	document.getElementById('cust_pros').disabled=true;
	
	
	$.post('BranchCode', {
        
	}, function(response) {

	var select = $('#Src_Brn_Code');

	select.find('option').remove();

	$('<option>').val("").text("Select The Branch Code").appendTo(select);
	$.each(response, function(index, value) {
	 $('<option>').text(value).appendTo(select);
	});
	
	});

	$("#inputgroupid").keyup(function(){
		var gid = document.getElementById('inputgroupid').value;	
		 $.post('groupid', {      
			   groupid:gid
	       }, function(response) {
	    	   response.forEach(function(data) {
		    	  document.getElementById("availgroup").value = data.group_name;
	    	   });
		       }); 
	});
 	$('#Search_button').click(function(){
		var num=document.getElementById('Src_Brn_Code').value;	
		var num1=document.getElementById('Src_Cust_Num').value;	
		   $.get('brancode', {      
			   branchcode:num,
			   custid:num1
	       }, function(response) {
	    	   var select = $('#mapping');
	    	   	  select.find('tr td').remove();
	    	   if(response=="")
	    	   {
	    		   document.getElementById('mapped').value ="No Data Available";
	    		   document.getElementById('load').style.display ="none";
		    	   document.getElementById('ajax').style.display ="none";
		    	   document.getElementById('ajaxerror').style.display ="block";
	    	   }
	    	      
		       response.forEach(function(data) {
		    	   document.getElementById('load').style.display ="none";
		    	   document.getElementById('ajax').style.display ="block";
		    	   document.getElementById('ajaxerror').style.display ="none";
				 var new_row =
					"<tr><td style='width:25%;'><input class='firstName'  name='firstName' type='number'  value='"+data.CUSTOMER_NUMBER+"' id='firstName' style='padding-left:5px;width:100%;' readonly></td><td style='width:75%;'><input name='firstName1' type='text' value='"+data.CUSTOMER_NAME+"'  id='firstName1' class='firstName1' style='padding-left:5px;width:100%;' readonly /></td></tr>";
					$("#mapping").append(new_row);
					
		    	   });
		       });
		
	 });   
});
$(document).ready(function(){
	 $('#back').click(function(){
  		 
  		 
	  		window.location="GroupCreation?";
	  	 });
	document.getElementById('ajaxerror').style.display ="none";
	var return_back = document.getElementById("Fetch").value;
	 var comp_val4="Fetch";
	   var p2=document.getElementById("del").value;
	   var p5=document.getElementById("previous_c").value;
	   var p6=document.getElementById("next_c").value;
	   var p7=document.getElementById("latest_c").value;
	   var p8=document.getElementById("initial_c").value; 
	   var p9=document.getElementById("id").value; 
	   $("#delete2").hide();
		 if(p2==1)
		 {
		 
		 $("#delete2").show();
		 }
	   $('#previous').click(function(){
			window.location="GroupDeleteFetch?id="+p5;
			 
		 });
		 $('#next').click(function(){
			window.location="GroupDeleteFetch?id="+p6;
			 
		 });
		 $('#Last').click(function(){
			window.location="GroupDeleteFetch?id="+p7;
			 
		 });
		 $('#First').click(function(){
			window.location="GroupDeleteFetch?id="+p8;
			 
		 });	
	 if(return_back == comp_val4){
		  if(p5!=''){
			   $("#previous").removeAttr("disabled")
			    $("#First").removeAttr("disabled")
		  }
			    else{
			    	 $("#previous").attr('disabled','disabled');  
    			    $("#First").attr('disabled','disabled');
			    }
	if(p6!=''){
		$("#next").removeAttr("disabled")
	   $("#Last").removeAttr("disabled")
		   }else{
			   $("#next").attr('disabled','disabled');  
			   $("#Last").attr('disabled','disabled'); 
		   }
	if(p7!=''){
		if(p7==p9){
			 $("#Last").attr('disabled','disabled');  
			 $("#next").attr('disabled','disabled');  
			
		}else{
			$("#next").removeAttr("disabled")
		   $("#Last").removeAttr("disabled")
		}
		   }else{
			   $("#next").attr('disabled','disabled');  
			   $("#Last").attr('disabled','disabled'); 
		   }
	 $("#back").show();
 	 $("#form5").show();
 	
 	document.getElementById("newrow").disabled = true;
 	document.getElementById("deleterow").disabled = true;
	document.getElementById("inputgroupid").disabled = true;
	document.getElementById("record_stat").disabled = true;  
	
	    	
		     
	    	document.getElementById('lov').style.display = "none";
	    	  var size=document.getElementById("size").value;
			   var map=document.getElementById("list6").value;
			   document.getElementById("sAll").disabled = true;
			
			   if(map=="")
				   {
				   document.getElementById('cust').style.display ="none";
					 document.getElementById('pros').style.display ="block";
				   }
			   else
				   {
			 var ib=[];
			  
			   ib = map.split("  ");
			
		
			   var  idsAll_int=1;
				 for(y = 0; y <ib.length; y=y+2)
					 {
				     var idsAll=0;
				 idsAll=idsAll_int;
				    	
				 var new_row="<tr><td style='width:10%;text-align:center;'><div class=''><div class='col-sm-12' style='padding-top:7px;'><input name='ipaddr' type='checkbox' value='checkbox'  id='chk"+idsAll+"'/></div></div></td><td ><div class='row form-group'><div class='col-sm-11 col-xs-10'><input name='Cust_number' class = 'InnerTable form-control' type='text'  id='Cust_number"+idsAll+"'  value='"+ib[y]+"' name='"+"Trans_code_name"+"' required readonly/></div><div class='col-sm-1 col-xs-2 LoVicon' style='margin-left:-25px;'><a style='display:inline-block;padding-top:5px;' class='lov_Data_OFS' ><img src='images/Lov.gif' width='22px' id="+idsAll+" onclick='GetId(this.id);'></img></a></div</div></td><td ><div class='row form-group'><div class='col-sm-12'><input name='Cust_name' class = 'InnerTable form-control' type='text' value='"+ib[y+1]+"' id='Cust_name"+idsAll+"'   required readonly/></div</div></td></tr>";
			    	
			     	$("#dynamic ").append(new_row);
			     	
					 document.getElementById(idsAll).disabled=true;
					 document.getElementById("chk"+idsAll).disabled = true;
			      	idsAll_int++;
			     
					 } 
				   }
			   
			   /*prospects related coding  */
			   
			   var size=document.getElementById("sizep").value;
			   var map1=document.getElementById("list7").value;
			   document.getElementById("sAll").disabled = true;
			   
			   if(map1=="")
			   {
				 //  alert("map1 null");
				   document.getElementById('cust').style.display ="block";
					 document.getElementById('pros').style.display ="none";
			   }
		   else
			   {
		 var ib=[];
		  
		   ib = map1.split("  ");
		
	//alert("else loop");
		   var  idsAll_int=1;
			 for(y = 0; y <ib.length; y=y+2)
				 {
			     var idsAll=0;
			 idsAll=idsAll_int;
	
			 var new_row="<tr><td style='width:10%;text-align:center;'><div class=''><div class='col-sm-12' style='padding-top:7px;'><input name='ipaddr' type='checkbox' value='checkbox'  id='chk"+idsAll+"' /></div></div></td><td ><div class='row form-group'><div class='col-sm-11 col-xs-10'><input name='Pros_number' class = 'InnerTable form-control' type='text' id='Pros_number"+idsAll+"'  value='"+ib[y]+"' name='"+"Trans_code_name"+"' required readonly/></div><div class='col-sm-1 col-xs-2 LoVicon' style='margin-left:-25px;'><a style='display:inline-block;padding-top:5px;' class='lov_Data_OFS' ><img src='images/Lov.gif' width='22px' id="+idsAll+" onclick='GetId_pros(this.id);'></img></a></div</div></td><td ><div class='row form-group'><div class='col-sm-12'><input name='Pros_name' class = 'InnerTable form-control' type='text' value='"+ib[y+1]+"' id='Pros_name"+idsAll+"'   required readonly/></div</div></td></tr>";
			 $("#prospects ").append(new_row);
			 document.getElementById("chk"+idsAll).disabled = true;
				 document.getElementById(idsAll).disabled= true;
		      	idsAll_int++;
		     	
				 } 
			   }
			   
			 			   
			   
				$('#delete2').click(function(){

					$("#back").show();
					 document.getElementById("inputgroupid").disabled = false;			
					 $("#loaderHidden").fadeTo(200, 1); 
						document.getElementById('loader').style.display = "block";
						  $("html").addClass("htmlcss");
				});
	 }

	 else{
	 
		 $("#lov").hide();
		 $("#back").hide();
		 $("#form5").hide();
		document.getElementById("inputgroupid").disabled = true;
		document.getElementById("record_stat").disabled = true; 
		document.getElementById("newrow").disabled = true;
		document.getElementById("deleterow").disabled = true;
		document.getElementById("sAll").disabled = true;
		document.getElementById('ajaxerror').style.display ="none";
		document.getElementById('ajax').style.display ="none";
	 } 

});

</script>
<script type="text/javascript">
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

function GetId(obj)
{
	
	document.getElementById("idAll").value=obj;
	 $("#backhidden").fadeTo(200, 1); 
	document.getElementById('abc').style.display = "block";
	  $("html").addClass("htmlcss");
	return true;
    
}

/* prospects---- */
function GetId_pros(obj)
{
	//alert("GetId_pros---");
	document.getElementById("idAll").value=obj;
	 $("#backhidden_pros").fadeTo(200, 1); 
	document.getElementById('abc_pros').style.display = "block";
	//alert("GetId_pros---");
	$("html").addClass("htmlcss");
	return true;
    
}
function div_close()
{
	 document.getElementById('load').style.display ="block";
	   document.getElementById('ajax').style.display ="none";
	   document.getElementById('ajaxerror').style.display ="none";
	   document.getElementById("Src_Cust_Num").value ="";
	    document.getElementById("Src_Brn_Code").value ="";
	$("#backhidden").fadeOut(200);
	document.getElementById('abc').style.display = "none";
	$("html").removeClass("htmlcss");
	return true;
}
function groupName()
{
	
	$("#backhidden1").fadeTo(200, 1); 
	document.getElementById('abc1').style.display = "block";
	  $("html").addClass("htmlcss");
	return true;
	}
function div_close1()
{
	$("#backhidden1").fadeOut(200);
	document.getElementById('abc1').style.display = "none";
	$("html").removeClass("htmlcss");
	return true;
}
function AvoidSpace(event) {
    var k = event ? event.which : window.event.keyCode;
    if (k == 32) return false;
}

</script>


	
</head>
<body>
<div id="wrapper">
     <!-- Navigation -->
           <jsp:include page="/WEB-INF/pages/head.jsp"/>
             <!-- Navigation -->
        <div id="page-wrapper">
        <%--  <div class = "container-fluid">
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
		<form  method="post" action="GroupDelete" class="form-horizontal" >
		  <nav class="navbar-static-top screenhead"  >
     <br>
 <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Group Details</h3>
          <input type="hidden" class="form-control" id="previous_c" value="${previous}" name="previous_c">
	  <input type="hidden" class="form-control" id="next_c" value="${next}" name="next_c">
	   <input type="hidden" class="form-control" id="latest_c" value="${latest_id}" name="previous_c">
	  <input type="hidden" class="form-control" id="initial_c" value="${initial_id}" name="next_c">
	  <input type="hidden" class="form-control" id="searched_id" value="${searched_id}" name="searched_id">
	  <input type="hidden" id="id" name="id" value="${id}">
	   <input type="hidden" class="form-control" id="del" value="${del}" name="del">
 <input type="hidden" id="Fetch" value="${Fetch}">
<input type="hidden" class="form-control"  name="list6"  id="list6"  value="${list6}">
    <input type="hidden" class="form-control"  name="size"  id="size"  value="${size}">
     <input type="hidden" class="form-control"  name="sizep"  id="sizep"  value="${sizep}">
     <input type="hidden" class="form-control"  name="list7"  id="list7"  value="${list7}">
     <input type="hidden" class="form-control"  name="modify1"  id="modify1">
<input type="hidden" id="Fetch5" value="${Fetch5}">
 <input type="hidden" id="vmno" name="vmno" value="${vmno}">
 
 <input type="hidden" id="grouptype" name="grouptype" value="${grouptype}">
 
 
 <div class="row">
		<div class="btn-group col-sm-12">
     <button type="button"  id="back"   name="action" class="btn btn-primary"  value = "Back" >Cancel</button>
 <button type="submit"  id="delete2"   name="action" class="btn btn-primary"  value="Delete" style="margin-left:5px;">Delete</button> 
<label style="color:green;padding-top:7px;font-size:16px;" id="success" class="control-label">&nbsp;${success}</label>
<label style="color:red;padding-top:7px;font-size:16px;" class="control-label">&nbsp;${error}</label>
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

								<div class="row form-group ">
                      <label class="control-label col-sm-2 col-xs-12" >Group Name</label>
                        <div class="col-sm-3 col-xs-10">    
		                 <input type="text" class="form-control" id="inputgroupid" name="groupid"  value="${groupid}" onkeyup="this.value = this.value.toUpperCase();" onkeypress="return AvoidSpace(event);">
	          
	               </div>
	           <div class="col-sm-1 col-xs-2" style="margin-left:-25px;">  
	                 <a style="display:inline-block;padding-top:5px;" id="lov" class="lov_Data1" ><img src="images/Lov.gif" width="22px" onclick="groupName()" ></img></a>
	                  </div> 
	        
     <c:choose>
   <c:when test="${RecorStat=='C'}">
     
 <label class=" control-label col-sm-2 col-xs-12">Record Status </label>

   <div class="col-sm-3 col-xs-10">
 <select class="form-control" name="record_Stat" id="record_stat" required>
 <option value="C" selected>Close</option>
 <option value="O" >Open</option>


</select>
 </div>
   

   </c:when>
     <c:when test="${RecorStat=='O'}">
     
 <label class=" control-label col-sm-2 col-xs-12">Record Status </label>

   <div class="col-sm-3 col-xs-10">
 <select class="form-control" name="record_Stat" id="record_stat" required>
 <option value="O" selected >Open</option>
<option value="C" >Close</option>

</select>
 </div>
 
   </c:when>    
   <c:otherwise>

 <label class=" control-label col-sm-2 col-xs-12">Record Status </label>

   <div class="col-sm-3 col-xs-10">
 <select class="form-control" name="record_Stat" id="record_stat" required>
 <option value="O"  >Open</option>


</select>
 </div>

     
   </c:otherwise>
</c:choose> 
   
</div>
	           <br>
	           
	           <div id="id_cust_pros" class="form-group">
<label class=" control-label col-sm-2">Customer/Prospect <label style="color: red;padding-left:10px;">*</label></label>

    <div class="col-sm-3">
  <select class="form-control" name="cust_pros" id="cust_pros">
   <option value="" selected >Select the value</option>
  <option value="C" >Customer</option>
<option value="P" >Prospect</option>

</select>
  </div>

</div>	
	           
	    <!--        <div class="form-group">
	           <div class="col-sm-4"> -->
	            <div class="row form-group">
		<div class="btn-group col-sm-12">
   	<input type="hidden" class="" id="idsAll" name="idsAll">
   	  	<input type="hidden" class="" id="idAll" name="idAll" >
   	<input type="hidden" class="" id="idsFile" value="0" >
       		
    	<button type="button" class="add-row btn btn-primary"  id="newrow" value="addrow" >Add Row</button> 
    	<button type="button"  id="deleterow" class="delete-row btn btn-primary" style="margin-left:5px;">Delete Row</button>

 </div>
 </div>
<div id="cust" class="table-responsive" >
    	 <table  id="dynamic"  width="100%" class="table table-bordered col-md-12"  cellspacing="0" border=2 >
    	 <thead>
      <tr style="background-color: #2B5979; color: #ffffff;text-align: center; ">
            <th style="width:10%;"><input type="checkbox" id ="sAll" onchange="checkAll(this)" name="chk[]" style="margin:4px -8px;"/></th>
                <th >Customer Number</th>
                <th >Customer Name</th>
            </tr>
            </thead>
        </table>
    </div>
    
    <div id="pros"  class="table-responsive">
    
     <table id="prospects"  width="100%"  class=" table table-bordered col-md-12"  cellspacing="0" border=2>
    	 <thead>
      <tr style="background-color: #2B5979; color: #ffffff;text-align: center;" >
            <th style="width:10%;"><input type="checkbox" id ="sAll" onchange="checkAll(this)" name="chk_pros[]"/></th>
                <th >Prospects Number</th>
                <th >Prospects Name</th>
            </tr>
            </thead>
        </table>
        </div>
    
 <div id = "backhidden">
  <div id="abc" >
 
<div style="background:white;">
<div class="row " style="padding-left:10px;"> 
<div class="col-xs-12">
<div><div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;"><i class="fa fa-times" ></i></button> </div></div>
<div class="col-xs-6">
    <div class="form-group" style="text-align:left;" >
<label class="col-xs-12">Customer NO</label>
</div>
<div class="form-group" >
<div class="col-xs-12">
<input type="text" id="Src_Cust_Num" name="Src_Cust_Num" class="form-control" />
</div>
</div>
</div>
</div>
</div>
<div class="row" style="padding-left:10px;"> 
<div class="col-xs-12">
<div class="col-xs-6">

<div class="form-group" style="text-align:left;">
<label class="col-xs-12">Branch Code </label>
</div>
<div class="form-group" >
<div class="col-xs-12">
	 <select  name="Src_Brn_Code" id="Src_Brn_Code" class="form-control">
 <option value="">Select The Branch Code</option>
</select>
	</div>
	</div>
	</div>
	<div class="col-xs-6" >
    <br>
	<div class="form-group" >
     <div class="col-xs-12" style="padding-top:5px;text-align:center;">
	<input type="button" value="Search" id="Search_button"  class="btn btn-primary" name="action" class="form-control">
	</div>
	</div>
	</div>
	</div>
	</div>
	</div>
	
<div class="wrap" style="background-color:white;">
    <table class="head"  width="100%" class=" table table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">
						
						<thead>
					  <tr style="background-color: #2B5979; color: #ffffff;text-align: center;">
						  <th width="25%" style="padding:5px;"><font color='white'>Customer NO</font></th>
						  <th  width="75%" style="padding:5px;"><font color='white'>Customer Name</font></th>
						    </tr>
						    </thead>
						    </table>
	<div class="inner_table" style="background-color:white;">
	<div id="load" style="background-color:white;" >
	<div  id="mapping1">
        	<table >
				  <c:forEach var="screen1" items="${Customer}">
						    <tr>
						   <td style="width:25%;"> 
       <input type='text' class='firstName' value="${screen1.customer_Number}" id="firstName" style="padding-left:5px;width:100%;" readonly />   
          
          </td>
						  
						  			   <td style="width:75%;"> 
         <input type='text' class='firstName1' value="${screen1.customer_Name}" id="firstName1" style="padding-left:5px;width:100%;" readonly/> 
          
          </td>
          	
				</tr>
					
					</c:forEach>  
			</table>
			</div>
			</div>
		
			 <div id="ajax" style="background-color:white;">
			 <table id="mapping">
					 </table>
    </div>
    <div id="ajaxerror" style="background-color:white;">
			 <table >
			 <tr>
			 <td>
			 <input type="text"  id="mapped" name="mapped" style="text-align:center;width:100%;color:red;" readonly>
			 </td>
			 </tr>
          </table>
    </div>
    </div>
    </div>
    	
  </div>

  </div>
  
  
   <!-- prospects related -->
  
  <div id="backhidden_pros">
  <div id="abc_pros" >
 <div style="background:white;">
<div class="row " style="padding-left:10px;"> 
<div class="col-xs-12">
<div><div style="background-color:#2B5979;"> <button type="button"  id="close_pros" onclick="div_close_pros()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;border-radius:0px;"><i class="fa fa-times" ></i></button> </div></div>
<div class="col-xs-6">
    <div class="form-group" style="text-align:left;" >
<label class="col-xs-12">Prospect NO</label>
</div>
<div class="form-group" >
<div class="col-xs-12">
<input type="text" id="pros_no" name="pros_no" class="form-control" />
</div>
</div>
</div>
</div>
</div>
<div class="row" style="padding-left:10px;"> 
<div class="col-xs-12">
<div class="col-xs-6">

<div class="form-group" style="text-align:left;">
<label class="col-xs-12">Prospect name </label>
</div>
<div class="form-group" >
<div class="col-xs-12">
	<input type="text" id="pros_name" name="pros_name" class="form-control" />
	</div>
	</div>
	</div>
	<div class="col-xs-6" >
    <br>
	<div class="form-group" >
     <div class="col-xs-12" style="padding-top:5px;text-align:center;">
	<input type="button" value="Search" id="Search_button_pros"  class="btn btn-primary" name="action" class="form-control">
	</div>
	</div>
	</div>
	</div>
	</div>
	</div>
	
<div class="wrap" style="background-color:white;">
    <table class="head"  width="100%" class=" table table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">
						
						<thead>
					  <tr style="background-color: #2B5979; color: #ffffff;text-align: center;">
						  <th width="25%" style="padding:5px;"><font color='white'>Customer NO</font></th>
						  <th  width="75%" style="padding:5px;"><font color='white'>Customer Name</font></th>
						    </tr>
						    </thead>
						    </table>
	<div class="inner_table" style="background-color:white;">
	<div id="load_pros" style="background-color:white;" >
	<div  id="mapping1_pros">
        	<table >
				  <c:forEach var="screen1" items="${prospect}">
						    <tr>
						   <td style="width:25%;"> 
       <input type='text' class='firstName_pros' value="${screen1.custno}" id="firstName_pros" style="padding-left:5px;width:100%;" readonly />   
          
          </td>
						  
						  			   <td style="width:75%;"> 
         <input type='text' class='firstName1_pros' value="${screen1.name}" id="firstName1_pros" style="padding-left:5px;width:100%;" readonly/> 
          
          </td>
          	
				</tr>
					
					</c:forEach>  
			</table>
			</div>
			</div>
		
			 <div id="ajax_pros" style="background-color:white;">
			 <table id="mapping_pros">
					 </table>
    </div>
    <div id="ajaxerror_pros" style="background-color:white;">
			 <table >
			 <tr>
			 <td>
			 <input type="text"  id="mapped_pros" name="mapped_pros" style="text-align:center;width:100%;color:red;" readonly>
			 </td>
			 </tr>
          </table>
    </div>
    </div>
    </div>
  
  </div>
  </div>
  
 	   <input type="hidden" id="versionno" value="${versionno}" name = "versionno" >
       <input type="hidden" id="modno" value="${modno}" name = "modno" >
       <input type="hidden" id="availgroup" value="" name = "availgroup" >
       <br>
       </div>
</form>

 <form id = 'form5' class="form-horizontal" action="GroupDelete" method="post">

   <div class ="table-responsive">
                <table class="table table-bordered col-md-12" cellspacing="0" border=2>
            <thead  >
            <tr style="overflow-x:hidden;background-color:#2B5979;color:white;">
                <th class="col-sm-1" id = "left" scope="col">Auth Status</th>
                 <th class="col-sm-1" id = "left" scope="col">Version</th>
                  <th class="col-sm-1" id = "left" scope="col">Maker</th>
                  <th class="col-sm-1" id = "left" scope="col">Maker Date Stamp</th>
                  <th class="col-sm-1" id = "left" scope="col">Checker</th>
                  <th class="col-sm-1" id = "left" scope="col">Checker Date Stamp</th>
                  
                
                </tr>
            </thead>
            <tbody>
               
                <c:choose>
               <c:when test="${not empty createrid}">
                <tr>                                   
                    <td > ${auth_stat} </td>
                    <td> ${vmno} </td>
                     <td>${createrid}</td> 
                      <td> ${created_date}</td>
                    <td> ${Checker}</td>
                     <td>${authorized_date}</td>
                                                                 
</tr>   
</c:when>
<c:otherwise>

 <tr>                                   
                    <td colspan="6" align = "center" ><b> No data Available </b> </td>
                
                                                                 
</tr> 

</c:otherwise>
</c:choose>
     </tbody>
        </table>
      <!--   <table> -->
 <tr style="border:none !important;">              
   <td style="width:100%;border:none !important;"> 
   <button type="button"  id="First"  name="action" class="btn btn-primary"   value="First" style="margin-left:5px;" ><<</button>
   <button type="button"  id="previous"  name="action" class="btn btn-primary"   value="previous" ><</button>
   <button type="button"  id="next"  name="action" class="btn btn-primary" value="next"   >></button>
   <button type="button"  id="Last"  name="action" class="btn btn-primary"   value="Last" >>></button>
  
                    
                    </td> 
                                                                 
</tr>   
<!--  </table> -->
                  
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
	    		 	$("a.Group").addClass('active'); 
	    			$("a.GroupDetails").addClass('active'); 
});
	</script>
	
	
</body>
</html>
   	