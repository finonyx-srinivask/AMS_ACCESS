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
 
table tr th {
padding: 15px;
font-size: 0.85em;
    color: #ffffff;
    text-align:center;
    line-height: 1.42857143;
}

table{
    width:100%;
    border-collapse: collapse;
}

  .wrap {
	min-width: 100%;
	padding-bottom:50px;
}

.wrap table {
		min-width: 100%;
	table-layout: fixed;
}

 table tr td {
	padding: 1px;
	border: 1px solid #eee;
	width: 100px;
	word-wrap: break-word;
	align : left;
} 
.inner_table table tr td {
    padding-left: 2px;
	border: 1px solid black;
	word-wrap: break-word;
	text-align : left;
} 
.inner_table {
	min-width: 100%;
	height:205px;
	overflow-y:auto;
	 overflow-x:scroll;
}
	 
		
</style>
	<script type="text/javascript">
	
	$(document).ready(function(){
		
		 $(window).keydown(function(event){
			    if(event.keyCode == 13) {	
			      event.preventDefault();
			      return false;
			    }
			  });
		
		$("#lov").hide();
		$("#S").hide();
		$("#back1").hide();
		
		
		var q1=document.getElementById("nback").value;
		
		if(q1=="backvalue")
			{
			$("#back1").show();
			$("#back").hide();
			
			}
		
		$("#app__sms_Alert").attr('disabled',true);
		
		$('#sms_Descp').attr('readonly', true);
	  	$('#msg_Descp').attr('readonly', true);
	  	$('#app_Descp').attr('readonly', true);
	  	
	  	$('#group_Name').attr('readonly', true);
	  	$('#subject').attr('readonly', true);
	  	
	  	var smsdesc=document.getElementById("sms_Descp").value;
		var appdesc=document.getElementById("app_Descp").value;
		
		    if(smsdesc!='')
			{
		      if(appdesc==smsdesc)
			   {
			     $("input[name='app__sms_Alert']").prop('checked', true);
			    }
			}
	
		  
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
	    
		    
		
		    $('#previous').click(function(){
		    	
		    	if(q1=="backvalue")
		    		{
		    		window.location="promotion_fetch?id="+p5+"~0";
		    		}
		    	else
		    	{
		  		window.location="promotion_fetch?id="+p5;
		    	}
		  	 });
		    
		  	 $('#next').click(function(){
		  		
		  		if(q1=="backvalue")
	    		{
	    		window.location="promotion_fetch?id="+p6+"~0";
	    		}
		  		else
		  	    {
		   		window.location="promotion_fetch?id="+p6;
		  	    }
		   	 });
		  	 
		  	 $('#latest').click(function(){
		  		
		  		if(q1=="backvalue")
	    		{
	    		window.location="promotion_fetch?id="+p7+"~0";
	    		}
		  		else
		  	    {
		   		window.location="promotion_fetch?id="+p7;
		  	    }
		   	 });
		  	 
		   	 $('#initail').click(function(){
		   		
		   		if(q1=="backvalue")
	    		{
	    		window.location="promotion_fetch?id="+p8+"~0";
	    		}
		   		else
		   		{
		    		window.location="promotion_fetch?id="+p8;
		   		}
		    		
		    	 }); 
		   	 
		   	var val=document.getElementById("query1").value;
			   
		  	   var p1=document.getElementById("auth_val").value;
		  	   var p2=document.getElementById("del").value;
		  	   var p3=document.getElementById("update").value;
		  	   
			  if(val=="query1"){
			  	   	
		   		  if(p1==1){
		   			   
		   			  $("#authorize").show(); 
		   		   }else
		   			   {
		   			   
		   			 $("#authorize").hide(); 
		   			   }
		   		  
		   	if(p2==1){
		   		 	   
		   		 $("#okd").show(); 
		   		   }
		   	else
		   		{
		   		$("#okd").hide(); 
		   		}
		   	
		   	if(p3==1){
		   		   
		   		 $("#modify").show();
		   	}
		   	else
		   		{
		   		$("#modify").hide();
		   		}
			}
			  
			  $('#modify').click(function(){
				  
				//to clear label values
				  document.getElementById("sl").innerHTML = "";
			   		
			    		/*  $("#lov").show(); */
			    		 $("#modify").hide();
			    		 $("#delete").hide();
			    		 $("#okd").hide(); 
			    		 $("#authorize").hide();
			    		 $("#back").show();
			    		 $("#S").show();
			    		 $("#back1").hide();
			    		
			    		 
			    		 $("#gridd").hide(); 
			    		 $("#initail").hide(); 
			    		 $("#previous").hide();
			    		 $("#next").hide(); 
			    		 $("#latest").hide(); 
			    		 
			    		 $('#group_Name').attr('readonly', true);
			    		  	$('#subject').attr('readonly', true);
			    		  	
			    		  	$('#app__sms_Alert').attr('disabled',false);
			    		 
			    		 
			    	 	    	$("#msg_Descp").attr('readonly',false);
			    	 	    	$("#sms_Descp").attr('readonly',false);
			    	 	    	$("#app_Descp").attr('readonly',false);
			    	 	   
			    	 });
			  
			  $('.type').click(function(e){
			  		 
			  		
					
					var val = $(this).closest('tr').find('.group_Name2').val();
				
					var val1 = $(this).closest('tr').find('.type').val();
					
					
					 document.getElementById("acctype").value=val1;
				
				
					 document.getElementById("group_Name").value=val;
				
					$("#backhidden").fadeOut(200);
					document.getElementById('abc2').style.display = "none";
					 $("html").removeClass("htmlcss");
					});
			 $('.group_Name2').click(function(e){
		  		 
			  		
					
					var val = $(this).closest('tr').find('.group_Name2').val();
				
					var val1 = $(this).closest('tr').find('.type').val();
					
					
					 document.getElementById("acctype").value=val1;
				
				
					 document.getElementById("group_Name").value=val;
				
					$("#backhidden").fadeOut(200);
					document.getElementById('abc2').style.display = "none";
					 $("html").removeClass("htmlcss");
					});
			 
			 //in popup version.mod num displaying in front end,original_id and promotion_id in back end
			 $('#okd').click(function(){
		    		
		    	
		    		var originalid=document.getElementById("originalid").value;
		    		
		    	   	
		    	       $.get('ver_mod', {
		    	    	  id:originalid
		    	    	
		    	       	
		    	       }, function(response) {
                        
		    	       var select = $('#multi_del');
		    	       select.find('option').remove();
		    	       $('<option>').val("").text("Select The Version Mod").appendTo(select);
		    	       
		    	         $.each(response, function(index, value) {
		    	        	 $('<option>').val(value.original_Id).text(value.version).appendTo(select);
		    	     });
		    	       });
		    	  });
			  
			 
			 //here we are passing original id and promo_id to method ie  var original_id holds original_id value
			 $("#OK").click(function(){
		    	   	var original_id=$("#multi_del").val();
		    	  
		    	  
		    	    if(original_id!=''){
		    	     
		    	   		window.location="promotion_fetch_delete?grplist="+original_id;  
		    	    }
		    	    else {
		    	    	alert("Select the Version and Mod for deletion");
		    	    	return false;
		    	    }
			 });
			 
			  
	 });   
	
	
	 $(function() {		
			
		 $('form').submit(function(e) {
			 var sms_Descp = document.getElementById('sms_Descp').value;
			 var msg_Descp = document.getElementById('msg_Descp').value;
			 var app_Descp = document.getElementById('app_Descp').value;
		/* 	 alert(sms_Descp+"..."); 
			 alert(msg_Descp+"..."); 
			 alert(app_Descp+"...");  */
			 if(sms_Descp != "" || msg_Descp != "" || app_Descp != "")
				 {
				 $("#loaderHidden").fadeTo(200, 1); 
		    		document.getElementById('loader').style.display = "block";	
		    		
				 }
			 else{
				
		    		 alert("SMS message or Email message or App message is mandatory");
					 return false;
			 }
			 
			 
		 });
		 
		 
		 
		 
	 });
		    


function enableTextBox3() {
	
    if (document.getElementById("app__sms_Alert").checked == true)
    	{
    	
    	document.getElementById('app_Descp').value =document.getElementById("sms_Descp").value;
        
    	}
    else
	       {
    	
		 document.getElementById('app_Descp').value = "";
		 
	       }
    
    
}
	
function div_show() {
	
	$("#backhidden").fadeTo(200, 1);
	document.getElementById('abc2').style.display = "block";
	document.getElementById('fetching').style.display = "block";
	   document.getElementById('nethu3').style.display = "none";
	   $("html").addClass("htmlcss");
	return true;

	}
function div_close()
{
	$("#backhidden").fadeOut(200);
	document.getElementById('abc2').style.display = "none";
	 $("html").removeClass("htmlcss");
	return true;
}

function div_show2() {
	
	$("#backhidden2").fadeTo(200, 1);
	document.getElementById('abc3').style.display = "block";
	 $("html").addClass("htmlcss");
	return true;

	}
function div_close4()
{
	
	$("#backhidden4").fadeOut(200);
	document.getElementById('abcdefg').style.display = "none";
	 $("html").removeClass("htmlcss");
	return true;
}
function div_close2()
{
	$("#backhidden2").fadeOut(200);
	document.getElementById('abc3').style.display = "none";
	 $("html").removeClass("htmlcss");
	return true;
}
function div_show4() {
	$("#backhidden4").fadeTo(200, 1); 
	document.getElementById('abcdefg').style.display = "block";
	 $("html").addClass("htmlcss");
	return true;

	}
/* function myFunction(){
    var x = document.getElementById("group_Name");
  
    x.value ="";
} */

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
		<form  method="POST" action="promotions_fetch_save" class="form-horizontal" onsubmit="return validation();">
  <nav class="navbar-static-top screenhead"  >
     <br>
<h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Promotion Details</h3>
  
  <div class="row">
  <div class="btn-group col-sm-12">
  
  <button type="button"  id="back"   name="back"   onclick="location.href='backPromo'"  class="btn btn-primary"  >Cancel</button>
  
  <button type="button"  id="back1"   name="back1"   onclick="location.href='promotion_summary'"  class="btn btn-primary"  >Back</button>

 <input type="submit"  id="S"  onsubmit="greeter()"  name="action" class="btn btn-primary" value="Save" style="margin-left:5px;"/> 

   <button type="button"  id="modify"   name="action" class="btn btn-primary"  style="margin-left:5px;" >Modify</button>
 <input type="submit"  id="authorize"   name="action" class="btn btn-primary" value="Authorize" style="margin-left:5px;" />

 <button type="button"  id="okd"  onclick="div_show4()"  name="action" class="btn btn-primary" value="Delete" style="margin-left:5px;" >Delete</button>

   <label style="color:green;padding-top:7px;font-size:16px;" class="control-label" id="sl">&nbsp;${save}</label>
   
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
 
  <div id="allTextBox" >
 
  <div class="row form-group">						
     <label class="control-label checkbox-inline col-sm-2 col-xs-12" >Promotion Type<label style="color: red;padding-left:3px;">*</label></label>
 <div class="col-sm-3 col-xs-10 " >  
     <input type="text" class="form-control" id="inputgroupid" name="groupid"  value="${groupid}" required onkeyup="myFunc()" readonly>
</div>
<!-- <div class="col-sm-1 col-xs-2  LoVicon" style="margin-left:-25px;" >  
 <a style="display:inline-block;padding-top:5px;" id="lo" class="lov_Data1" ><img src="images/Lov.gif" width="22px" onclick="groupName()" ></img></a>
</div>  -->
</div>
 <div class="form-group">
  <label class=" control-label checkbox-inline  col-sm-2 col-xs-12" >Promotion Value<label style="color: red;padding-left:3px;">*</label></label>
<div class="col-sm-3 col-xs-10">
<input type="text" class="form-control"  name="group_Name"  id="group_Name"  value="${group1}"  required onkeyup="myFunction()" >
</div>
<div class="col-sm-1 col-xs-2 LoVicon" style="margin-left:-25px;">
<img onclick="div_show()" src="images/Lov.gif" class="img-rounded" width="22px" alt="Cinque Terre"  id="lov"  style="display:inline-block;padding-top:5px;padding-bottom:55px;"> 
    </div> 

   <label class="control-label checkbox-inline col-sm-2 col-xs-12" >Subject<label style="color: red;padding-left:3px;">*</label></label>
       <div class="col-sm-3 col-xs-10" >
     <textarea   type="text"  class="form-control"  id="subject" name="subject" required>${subject}</textarea>
</div>
</div>
<div class="form-group">

 <label class=" control-label checkbox-inline col-sm-2 col-xs-12" for="maturity_date" style="margin-left:1px;">
 SMS Message
</label>

   <div class="col-sm-3 col-xs-10">
     <textarea   type="text"  class="form-control" id="sms_Descp" name="sms_Descp" style="padding-left:10px;" >${sms}</textarea>
      </div>
      
      <div class="col-sm-1 col-xs-2" style="margin-left:-25px;"> 
    </div>  
      <label class=" control-label checkbox-inline col-sm-2 col-xs-12" for="maturity_date" >
   Email Message
 </label>
   
        <!-- <label class="control-label col-sm-2" for="maturity_date" style="margin-left:80px;"></label> -->
       <div class="col-sm-3 col-xs-10" >
     <textarea   type="text"   class="form-control"  id="msg_Descp" name="msg_Descp" >${email}</textarea>
     </div>
     
     </div>
    
    <div class="form-group" style="margin-left:0px;">
   <label class="control-label checkbox-inline " for="maturity_date"  >
<input type="checkbox" name="app__sms_Alert" id="app__sms_Alert" OnClick="enableTextBox3();"/>App Message Same As SMS</label>
   </div>
 
 <div class="form-group">
 <label class="control-label checkbox-inline col-sm-2 col-xs-12" for="maturity_date"  >
  App Message</label>

    <div class="col-sm-3 col-xs-10">
     <textarea   type="text"  class="form-control" id="app_Descp" name="app_Descp"  >${app}</textarea>
      </div>
      </div>
   




 
    </div>

<br><br>


 <div id = "backhidden">
<div id="abc2">
 <div style="background:white;">
  <div class="row" style="padding-left:10px;"> 
   <div class="col-xs-12">
 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;"><i class="fa fa-times" ></i></button> </div>
</div>
</div>
<div class="row" style="padding-left:10px;"> 
<div class="col-xs-12">
<div class="col-xs-6">
<div class="form-group" style="text-align:left;margin-bottom: 2px;">
<label class="col-xs-12">GroupName</label>
</div>
<div class="form-group" style="margin-bottom: 2px;" >
<div class="col-xs-12">
<input type="text" id="Src_Cust_Name" name="Src_Cust_Name"  class="form-control" />
	</div>
	</div>
	</div>
	<div class="col-xs-6">
   <div class="form-group"  style="margin-bottom: -12px;">
     <div class="col-xs-12" style="padding-top:25px;text-align:center;">
	<input type="button" value="Search" id="Search_button"  name="Search_button" class="btn btn-primary" class="form-control"> 
	 </div>
	</div> 
	</div>
	</div>
	</div>
	</div>
<div class="wrap">
   <div id="fetching">
					  <table class="head"   width="100%" class="table  table-bordered table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">		
						
						<thead>
					  <tr style="background-color: #2B5979; color: #ffffff;text-align: center;">
						  <th width="75%" style="padding:5px;"><font color='white'></font></th>
						
						
						    </tr>
						    </thead>
					</table>
					
        <div class="inner_table" style="background-color:white;" id="newgroup" >
            	 <table>   
						 <c:forEach var="screen" items="${group}">
						    <tr>
						   <td style="width:75%;">
        <input type='text' class='group_Name2' value="${screen.group_Name}" id="group_Name2"  style="padding-left:5px;width:100%;"   readonly/>   
          
          </td>
				</tr>
					
					</c:forEach>
				
				 </table>
				 </div>
				  
			 </div>
			 <div id="nethu3">
			 
			 
			  <table class="head"    width="100%" class="table  table-bordered table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">		
						
						<thead>
					  <tr style="background-color: #2B5979; color: #ffffff;text-align: center;">
						  <th width="50%" style="padding:5px;"><font color='white'>Group/Account Class/TXN</font></th>
						  <th  width="50%" style="padding:5px;"><font color='white'>Subject</font></th>
						    </tr>
						    </thead>
					</table>
					<div class="inner_table" style="background-color:white;" id="nethu2"  >
				  <table >
				  
				  </table>
				 </div>
				 <div class="inner_table" style="background-color:white;" id="error"  >
				 <table>
				 <input type="text"  id="mapped9" name="mapped9" style="text-align:center;width:100%;color:red;" readonly>
				 </table>
				 </div>
			 </div>
			 </div>
  </div>
  </div>
    </div>
 
  <div id = "backhidden2">
  <div id="abc3">

 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close2()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;"><i class="fa fa-times" ></i></button> </div>
   <div style="background-color:white;">
<div class="wrap">
    		  <table class="head"    width="100%" class="table  table-bordered table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">		
						
						    	<thead>
					  <tr style="background-color: #2B5979; color: #ffffff;font-size: 12px; text-align: center;">
						  <th width="100%"><font color='white'>Subject</font></th>
						
						    </tr>
						    </thead>
					 	
			</table>
					
					 <div class="inner_table" style="background-color:white;">
         <div id="mappingval">
            	 <table class="messages"  id="nethu1" >   
					
				
				 </table>
    </div>
				 
				 <div id="mappingval1" style="text-align:center;color: red;" >
					<input type="text" id="mapped" name="mapped"  readonly>
    </div>
 
  </div>
  </div>
  </div>
  </div>
  </div>
  
    <div id="backhidden4">
  <div id="abcdefg">
 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close4()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;"><i class="fa fa-times" ></i></button> </div>
     <br>
     <div class="row " style="padding-left:50px;padding-right:50px;"> 
    <div class="col-sm-12" >
      <div class="form-group" style = "text-align:center;" >
     
       <label class="" for="pwd" style="color:white;">Version Mod</label>

        </div>
         <div class="form-group" >
      <div class="">          
          <select class="form-control" id="multi_del" name="multi_del" >
          <option></option>
      </select>
      </div>
    </div>
    
<div class="form-group">
    <div class="" style = "text-align:center;" >
    <br> 
    <button type = "button"  name="action" value="Ok" id="OK" class = "btn btn-primary" style="padding-left:29px;padding-right:29px;" >Ok</button> 
      </div>
      </div>
      
      </div>
     
      </div>
      </div>
  </div>
  <div class="table-responsive " id="gridd">
			<table class=" table table-bordered col-md-12" cellspacing="0" border=2	width="100%">
				<thead>
					<tr
						style="overflow-x:hidden; background-color: #2B5979; color: #ffffff;">
					
						<th>Auth Status</th>
						<th>Version</th>
                         <th>Maker</th>
                         <th>Maker Date Stamp</th>
                          <th>Checker</th>
                           <th>Checker Date Stamp</th>
                         
                        

					</tr>
				</thead>
				<tbody>
				   <tr >   
			<td>${auth_stat1}</td>
			<td>${version_mod1}</td>
			<td>${maker}</td>
			<td>${maker1}</td>
			<td>${checker}</td>
			<td>${maker2}</td>
			</tr>
			<tr></tr>
				</tbody>
			</table>
			
		
 <tr style="border:none !important;">  
 <br>             
   <td style="width:100%;border:none !important;"> 
             
   <button type="button"  id="initail"  name="action" class="btn btn-primary"    value="First" style="margin-left:5px;"><<</button>
   <button type="button"  id="previous"  name="previous" class="btn btn-primary"    value="previous" ><</button>
   <button type="button"  id="next"  name="next" class="btn btn-primary" value="next"   >></button>
   <button type="button"  id="latest"  name="action" class="btn btn-primary"    value="Last" >>></button>
                  
                   
                   </td>
                   
                                                             
</tr> 
			</div>
  
  
  <input type="hidden" id="autoclick" name="autoclick"  value="${LOV}">
 <input type="hidden" class="form-control"  name="fetch"  id="fetch"  value="${fetch}">
  <input type="hidden" class="form-control"  name="map"  id="map"  value="${map}">
    <input type="hidden" class="form-control"  name="size"  id="size"  value="${size}">
     <input type="hidden" class="form-control"  name="modify1"  id="modify1">
        <input type="hidden" id="mod" name="mod"  value="${mode}">
      <input type="hidden" id="version" name="version" value="${version}">
       <input type="hidden" id="once_auth" name="once_auth"  value="${once_auth}">
        <input type="hidden" id="auth_stat" name="auth_stat" value="${auth_stat}" >
<input type="hidden" class="form-control"  name="authorize1"  id="authorize1" value="${authorize1}"> 
    <input type="hidden" id="Blur" name="Blur"  value="${Blur}">
     <input type="hidden" id="BlurPreviour" name="BlurPreviour"  value="${BlurPreviour}">
       <input type="hidden" name="summary" id="summary" value="${summary}">
         <input type="hidden" id="okdelete11" name="okdelete11"  value="${okdelete}">
            <input type="hidden" id="All" name="All"  value="${All}">
             <input type="hidden" class="form-control"  name="delete"  id="delete" value="${delete}"> 
             
               <input type="hidden" id="smsalert1" name="smsalert1"  value="${smsalert}"/>
                 <input type="hidden" id="emailalert1" name="emailalert1"  value="${emailalert}"/>
             
              <input type="hidden" id="app1" name="app1"  value="${appalert}"/>
                 
             
             
               <input type="hidden" id="chk11" name="chk11" />
               <input type="hidden" id="chk12" name="chk12" />
              <input type="hidden" id="promoid" name="promoid"  value="${promoid}" />
                  <input type="hidden" id="originalid" name="originalid"  value="${originalid}" />
                    <input type="hidden" id="auth_stat2" name="auth_stat2"  value="${auth_stat2}" />
              
            <input type="hidden" id="acctype" name="acctype"  value="${accountclass}"/>
               
               <input type="hidden" id="grou" name="grou"   value="${group1}"/>
 <input type="hidden" id="a" name="a"  value="${AT}">
   <input type="hidden" id="c" name="c"  value="${CP1}">
   <input type="hidden" id="cr" name="cr"  value="${CR}">
   <input type="hidden" id="up" name="up"  value="${UP}">
   <input type="hidden" id="de" name="de"  value="${DE}">
   <input type="hidden" id="vi" name="vi"  value="${VI}">
   
   
   
      <input type="hidden" class="form-control" id="query1" value="${query1}" name="query">  
       <input type="hidden" class="form-control" id="previous_c" value="${previous}" name="previous_c">
	  <input type="hidden" class="form-control" id="next_c" value="${next}" name="next_c">
	   <input type="hidden" class="form-control" id="latest_c" value="${latest_id}" name="previous_c">
	  <input type="hidden" class="form-control" id="initial_c" value="${initial_id}" name="next_c">     
	  
	  
	   <input type="hidden" id="id" name="id" value="${id}">
	   <input type="hidden" class="form-control" id="query1" value="${query1}" name="query">
	   <input type="hidden" class="form-control" id="auth_val" value="${auth1}" name="auth_val">
	   <input type="hidden" class="form-control" id="del" value="${del}" name="del">
	   <input type="hidden" class="form-control" id="update" value="${update}" name="update">
	   
	   <input type="hidden" class="form-control" id="searched_id" value="${searched_id}" name="searched_id">
	   
	   <input type="hidden" class="form-control" id="nback" value="${bshow}" name="nback">
	   
	   
	    
     </div>          
 </form> 
  
 </div>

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
	    			
	    		 	$("a.Promotions").addClass('active'); 
	    			$("a.PromotionsDetails").addClass('active'); 
	});
	</script>
	
	
</body>
</html>
