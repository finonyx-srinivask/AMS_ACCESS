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
		    	
		  		window.location="promotion_fetch_delete?grplist="+p5;
		  		 
		  	 });
		  	 $('#next').click(function(){
		  		
		   		window.location="promotion_fetch_delete?grplist="+p6;
		   		 
		   	 });
		  	 $('#latest').click(function(){
		  		
		   		window.location="promotion_fetch_delete?grplist="+p7;
		   		 
		   	 });
		   	 $('#initail').click(function(){
		   		
		    		window.location="promotion_fetch_delete?grplist="+p8;
		    		 
		    	 }); 
		   	 
		   	var val=document.getElementById("query1").value;
			   
		  	   
		  	   var p2=document.getElementById("del").value;
		  	   
		  	   
			  if(val=="query1"){
			  	  
		   	if(p2==1){
		   		   
		   		 $("#okdelete").show(); 
		   		   }
		   	else
		   		{
		   		$("#okdelete").hide(); 
		   		}
		   	
			}
			  
			  //passing promo_id to controller ie deletion is based on promo_id
			  $('#okdelete').click(function(){
		  		  alert("Are You Sure to Delete this record");
		   		 
		 	  	window.location="promotion_delete?searched_id="+$("#searched_id").val();
		 	  	$("#loaderHidden").fadeTo(200, 1); 
	    		document.getElementById('loader').style.display = "block";
		 	  	 
		   	 }); 
			  
			  
			  
	 });   
	
	
	
		  

</script>
</head>
<body>
<div id="wrapper">
     <!-- Navigation -->
           <jsp:include page="/WEB-INF/pages/head.jsp"/>
             <!-- Navigation -->
        <div id="page-wrapper">
         <%-- <div class = "container-fluid">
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
		<form  method="POST" action="promotions_fetch_delete" class="form-horizontal" onsubmit="return validation();">
   <nav class="navbar-static-top screenhead"  >
     <br>
 <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Promotion Details</h3>
 
      
  <div class="row">
  <div class="btn-group col-sm-12">
  
  <button type="button"  id="back"   name="back"   onclick="location.href='backPromo'"  class="btn btn-primary"  >Cancel</button>
  
<input type="button"  id="okdelete"   name="action" class="btn btn-primary" value="Delete" style="margin-left:5px;"  />
   <label style="color:green;padding-top:7px;font-size:16px;" class="control-label">&nbsp;${save}</label>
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
<!-- <img onclick="div_show()" src="images/Lov.gif" class="img-rounded" width="22px" alt="Cinque Terre"  id="lov"  style="display:inline-block;padding-top:5px;padding-bottom:55px;">  -->
    </div> 

   <label class="control-label checkbox-inline col-sm-2 col-xs-12" >Subject<label style="color: red;padding-left:3px;">*</label></label>
       <div class="col-sm-3 col-xs-10" >
     <textarea   type="text"  class="form-control"  id="subject" name="subject" required>${subject}</textarea>
</div>
</div>

<div class="form-group">
 <label class="control-label checkbox-inline col-sm-2 col-xs-12" for="maturity_date" style="margin-left:1px;">
  SMS Message
</label>

   <div class="col-sm-3 col-xs-10">
     <textarea   type="text"  class="form-control" id="sms_Descp" name="sms_Descp" style="padding-left:10px;" >${sms}</textarea>
      </div>
      
      <div class="col-sm-1 col-xs-2" style="margin-left:-25px;"> 
    </div>  
      <label class="control-label checkbox-inline col-sm-2 col-xs-12" for="maturity_date" >
    Email Message
 </label>
   
        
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

    
  <div class="table-responsive " id="gridd">
			<table class=" table table-bordered col-md-12" cellspacing="0" border=2	width="100%" style="overflow-x: auto;">
				<thead>
					<tr
						style="overflow-x: auto; background-color: #2B5979; color: #ffffff;">
					
						<th>Auth Status</th>
						<th>Version</th>
                         <th>Maker</th>
                         <th>Maker Date Stamp</th>
                          <th>Checker</th>
                           <th>Checker Date Stamp</th>
                         
                        

					</tr>
				</thead>
				<tbody>
				<tr>
				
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
			
			 <tr>                                   
			
			<br>                                
                   <td colspan="4" style="align:right;">
             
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
	   
	   <input type="hidden" class="form-control" id="del" value="${del}" name="del">
	   
	   
	   <input type="hidden" class="form-control" id="searched_id" value="${searched_id}" name="searched_id">
	   
	   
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
