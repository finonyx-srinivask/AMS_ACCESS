 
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
	
	$(document).ready(function() {
		
		  $(window).keydown(function(event){
		    if(event.keyCode == 13) {	
		      event.preventDefault();
		      return false;
		    }
		  });
		  
		});
	
	
$(document).ready(function(){
	
    	
			document.getElementById('qy').style.display ="none";
			document.getElementById('admin').style.display ="block";
	
			
		  var a2 = document.getElementById("cr").value;
			 var a5 = document.getElementById("vi").value;
			
			
			 if(a2=="CR")
			 {
	    		 document.getElementById('n').style.display ="block";
			 }
	    	 else
	    		 {
	    		 document.getElementById('n').style.display ="none";
	    		 }
			 
			 if(a5=="VI")
			 {
	    		 document.getElementById('q').style.display ="block";
			 }
	    	 else
	    		 {
	    		 document.getElementById('q').style.display ="none";
	    		 } 
			
		 document.getElementById('S').style.display ="none";
		 document.getElementById('back').style.display ="none";
		 document.getElementById('id').readOnly = true;		
		 document.getElementById('description').readOnly = true;
			$("#status1").attr('disabled',true);
		 
				$('#admin').find('input, textarea').attr('disabled',true);
	
});


$(function() {		
	
	 $('form').submit(function(e) {
		 
		 $("#loaderHidden").fadeTo(200, 1); 
   		document.getElementById('loader').style.display = "block";
		 
		 
	 });
	 
	 
	 
	 
});



$(document).ready(function(){
	

	
		$('#n').click(function(){
			
			
			//to clear label values
			document.getElementById("sl").innerHTML = "";
			document.getElementById("el").innerHTML = "";
		
			document.getElementById('id').readOnly = false;		
         document.getElementById('description').readOnly = false;	
 
		$("#status1").attr('disabled',true);
		$('#admin').find('input, textarea').attr('disabled',false);    
            
			    document.getElementById('S').style.display ="block";
				document.getElementById('n').style.display ="none";
				
				document.getElementById('q').style.display ="none";
				document.getElementById('qy').style.display ="none";
				
				
				 document.getElementById('back').style.display ="block";
				
			});	
				$('#q').click(function(){
					
					
					//to clear label values
					document.getElementById("sl").innerHTML = "";
					document.getElementById("el").innerHTML = "";
					
			document.getElementById('id').readOnly = false;		
         document.getElementById('description').readOnly = true;		
             
			   document.getElementById('qy').style.display ="block";
			   document.getElementById('S').style.display ="none";
			   	document.getElementById('n').style.display ="none";
				document.getElementById('q').style.display ="none";
				 document.getElementById('back').style.display ="block";
			   
					$("#status1").attr('disabled',true);
			});	
				
				
	             $("#S").click(function(){
	            	 
	           
					var checks = document.getElementsByClassName('hasCopyPermission');
					
					
			          var checks2 = document.getElementsByClassName('hasReadPermission');
			            var checks3 = document.getElementsByClassName('hasCreatePermission');
			            var checks4= document.getElementsByClassName('hasAuthorizePermission');
			            var checks5 = document.getElementsByClassName('hasUpdatePermission');
			            var checks6= document.getElementsByClassName('hasDeletePermission');
			            
			         
					
	                var str = '';
	                var uncheck = '';
	            	var size=document.getElementById('adminsize').value;
	            	
	                for ( i = 0; i <size; i++) {
		                
	                    if ( checks[i].checked === true ) {
	                    	
	                        str += checks[i].value + " ";
	                      
	                       
	                    }
	                    else
	                    	{
	                    	
	                    	uncheck += checks[i].value + " ";
	                    	}

		                document.getElementById("checkadmin_c").value =str;
		                document.getElementById("uncheckadmin_c").value =uncheck;
		               
	                }
	              
	                var str = ''; 
               for ( i = 0; i <size; i++) {
		                
	                    if ( checks2[i].checked === true ) {
	                 
	                        str += checks2[i].value + " ";
	                       /* alert(str+"string");
	                       return false; */
	                    }
	                    else
	                    	{
	                    	uncheck += checks2[i].value + " ";
	                    	}

		                document.getElementById("checkadmin_v").value =str;
		               
	                }
               var str = '';
               for ( i = 0; i <size; i++) {
	                
                   if ( checks3[i].checked === true ) {
                       str += checks3[i].value + " ";
                      
                   }
	                document.getElementById("checkadmin_cr").value =str;
	               
               }
	              
               var str = ''; 
               for ( i = 0; i <size; i++) {
	                
                   if ( checks4[i].checked === true ) {
                       str += checks4[i].value + " ";
                      
                   }
	                document.getElementById("checkadmin_a").value =str;
	               
               }
               var str = '';
               for ( i = 0; i <size; i++) {
	                
                   if ( checks5[i].checked === true ) {
                       str += checks5[i].value + " ";
                      
                   }
	                document.getElementById("checkadmin_u").value =str;
	               
               }
               var str = '';
               for ( i = 0; i <size; i++) {
	                
                   if ( checks6[i].checked === true ) {
                       str += checks6[i].value + " ";
                      
                   }

	                document.getElementById("checkadmin_d").value =str;
	               
               }
				  
               document.getElementById("lastchance").value=document.getElementById("checkadmin_c").value
               +"&"+document.getElementById("checkadmin_v").value
               +"&"+document.getElementById("checkadmin_cr").value
               +"&"+document.getElementById("checkadmin_a").value
               +"&"+document.getElementById("checkadmin_u").value
               +"&"+document.getElementById("checkadmin_d").value;
               
              
	             });
	            
	       
	});

function MakerEither()
{
 
 var role_id=document.getElementById("id").value ;
   if (role_id!='') {
		
		    $.post('role_id.web', {
		    	role_id : role_id
					}, function(response) {
		    	if(response!=0){
		   	window.location="fetch?id="+response;
		   	$("#loaderHidden").fadeTo(200, 1); 
    		document.getElementById('loader').style.display = "block";
		    	}else{
		    		alert("Failed to fetch");
		    	}
});
} 
   else
	{
	alert("Role ID is mandatory");
	}
}

function save(){
 var status = "false";
 var status1 ="false"; 
 var count = 0;
 var index=1;
 var count1 = 0;
 var index1=1;
 var size1=document.getElementById('adminsize').value;
 size1=Number(size1)+1;
 
  	 $("input[name=hasReadPermission]").each(function(){
  		index++;
  		//alert(size1);
  		
  		if(status=="false")    
  			{
     	 if($(this).is(":checked")){
     		 //alert("read permis");
     		//alert($(this).val());
         } 
     	 else
     		 {
     		// alert("else block");
     		var read1 = $(this).val();
     		
     		// alert("else block read1"+ read1);
     		 $("input[name=hasCopyPermission]").each(function(){
     			if($(this).is(":checked"))
     				{
     				//alert("else block $(this).val()"+ $(this).val());
     				if(read1 === $(this).val())
     					{
     					//alert("123");
     					status = true;
     					return false;
     					}
     				
     				}
     		 });
     		 $("input[name=hasCreatePermission]").each(function(){
      			if($(this).is(":checked"))
      				{
      			//	alert("else block create"+ $(this).val());
      				if(read1 == $(this).val())
      					{
      				//	alert("true");
      					status = "true";
      					return false;
      					}
      				
      				}
      		 });
     		 $("input[name=hasAuthorizePermission]").each(function(){
       			if($(this).is(":checked"))
       				{
       			// alert("hello.........");
       				//alert("else block create"+ $(this).val());
       				if(read1 == $(this).val())
       					{
       					
       					status = true;
       					return false;
       					}
       				
       				}
       		 });
     		 $("input[name=hasUpdatePermission]").each(function(){
       			if($(this).is(":checked"))
       				{
       				//alert("else block create"+ $(this).val());
       				if(read1 == $(this).val())
       					{
       					
       					status = true;
       					return false;
       					}
       				
       				}
       		 });
     		$("input[name=hasDeletePermission]").each(function(){
       			if($(this).is(":checked"))
       				{
       				//alert("else block create"+ $(this).val());
       				if(read1 == $(this).val())
       					{
       					
       					status = true;
       					return false;
       					}
       				//alert("brahma....."+status);
       				
       				}
       		 });
     		 }
     	
  			} 
  			
  		
  		else{
  			count = 1;
  			alert("Please select View if any other actions selected");
  			 return false;
  		}
  			
     		
     }); 
  
  	 

  	$("input[name=hasCopyPermission]").each(function(){
  		index1++;
  		//alert("hello");
  		if(status1 == "false")
			{
			if($(this).is(":checked"))
				{
				var read3 = $(this).val();
				//alert("hello");
				$("input[name=hasCreatePermission]").each(function(){
					if($(this).is(":checked"))
						{
						
						}
					else
						{
						if(read3 == $(this).val())
						{
						status1 = true;
						return false;
						}
						}
				 });
				
				
				}
			}
  		else
  			{
  			alert("Please select Create if Copy action is selected");
  			return false;
  			}
  		
		 });
  	
	 if(index==size1 && count == 0 && status !="false")
		 {
		alert("Please Make Sure View permission To Be Checked");
		if(index1==size1 && count1 == 0 && status1 !="false")
		 {
		alert("Please Make Sure Create permission To Be Checked");
		 //return false;
		 }
		 return false;
		 } 
  	
  	
  	if(status == "false" && status1 == "false")
  		{
  		return true;
  		}
  	else{
  		return false;
  	} 
  return false;	
} 
</script>
	

	

<style>	
input[type=checkbox].awesome::after {
    content: "";
    position: absolute;
    top: 0;
    left: 0;
    height: 100%;
    width: 100%;
    background-color: red;
}
 th, td {
    padding: 15px;
    text-align:center;
word-wrap: break-word;
} 


table, td, th {    
    border: 1px solid #ddd;
 text-align : center;
	vertical-align: middle;
    position: relative;
    bottom: 1px;
}

.inner_table {
	min-width:101.65%;
	height: 175px;
	 overflow-y: auto; 
	 overflow-x:auto;
}
 .inner_table table tr td {
    padding-left: 2px;
	word-wrap: break-word;
	text-align : center;
	vertical-align: middle;
    position: relative;
    bottom: 1px;
} 
.wrap {
	width: 100%;
}

.wrap table {
	width: 100%;
	table-layout: fixed;
}


 @media screen and (max-width: 767px) {
.inner_table {
	min-width:106%;
	
}
} 


#box {
  height: 6px;
  text-align: center;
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
		<form  method="POST" action="Rolecreate" class="form-horizontal" id="roleform"  >
  <nav class="navbar-static-top screenhead"  >
     <br>
<h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Role Details</h3>
   
  <div class="row">
  <div class="btn-group col-sm-12">
  
 <button type="button"  id="n"  name="action"  class="btn btn-primary" style="border-radius:5px;">New</button>

 <button type="button"  id="q"  name="action" class="btn btn-primary"  style="margin-left:5px;border-radius:5px;" >Enter Query</button>

 <button type="button"  id="back"   name="back"  onclick="location.href='backRole'" class="btn btn-primary"  style="border-radius:5px;">Cancel</button>

 <input type="submit"  id="S"   name="action" class="btn btn-primary" value="Save" style="margin-left:5px;border-radius:5px;" onclick="return save();"/>

   <input type="button"  id="qy"    name="action" class="btn btn-primary" value="Execute Query" onclick="return MakerEither();" style="margin-left:5px;border-radius:5px;"  />
 <label style="color:green;padding-top:7px;font-size:16px;" class="control-label" id="sl">&nbsp;${save}</label>
<label style="color:red;padding-top:7px;font-size:16px;" class="control-label" id="el">&nbsp;${save1}</label>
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
  <div id="all">
 <div class="form-group">
  <label class=" control-label col-sm-2">Role ID<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-3">
<input type="text" class="form-control"  name="id"  id="id"  value="${id}" required onkeyup="this.value = this.value.toUpperCase();"> 
    </div> 
    
     <label class=" control-label col-sm-2">Role Description</label>
<div class="col-sm-3">
<input type="text" class="form-control"  name="description"  id="description" value="${des}"> 
    </div> 
 </div>

 <!--  <div class="form-group">
  
 </div> -->


 <c:choose>
    <c:when test="${status=='Close'}">
      <div class="form-group">
  <label class=" control-label col-sm-2">Record Status </label>

    <div class="col-sm-3">
  <select class="form-control" name="status1" id="status1">
  <option value="Open" >Open</option>
<option value="Close" selected>Close</option>

</select>
  </div>
    
 </div>
        <br />
    </c:when>
      <c:when test="${status=='Open'}">
      <div class="form-group">
  <label class=" control-label col-sm-2">Record Status </label>

    <div class="col-sm-3">
  <select class="form-control" name="status1" id="status1">
  <option value="Open" selected >Open</option>
<option value="Close" >Close</option>

</select>
  </div>
    
 </div>
        <br />
    </c:when>    
    <c:otherwise>
       <div class="form-group">
  <label class=" control-label col-sm-2">Record Status </label>

    <div class="col-sm-3">
  <select class="form-control" name="status1" id="status1">
  <option value="Open" selected >Open</option>
<option value="Close" >Close</option>

</select>
  </div>
    
 </div>
        <br />
    </c:otherwise>
</c:choose> 
 
 </div>
 
 <input type="hidden"   id="type" name="type" value="${type}"> 
 
 
 <input type="hidden" class="form-control"  name="modify1"  id="modify1"> 
 <input type="hidden" class="form-control"  name="authorize1"  id="authorize1" value="${authorize1}"> 
 <input type="hidden" class="form-control"  name="delete"  id="delete" value="${delete}"> 
 <input type="hidden" class="form-control"  name="fetch"  id="fetch"  value="${fetch}">
 
 
  <input type="hidden" class="form-control"  name="upid"  id="upid"  value="${upid}">
   <input type="hidden" class="form-control"  name="rpid"  id="rpid"  value="${rpid}">
  
  
  <input type="hidden" class="form-control"  name="user_id"  id="user_id"  value="${user_id}">
 
  <input type="hidden" name="status" id="status" value="${status}"> 
  

   <input type="hidden" name="summary" id="summary" value="${summary}">
   
   
   <input type="hidden" id="adminsize" name="adminsize"  value="${adminsize}" >
 
   <input type="hidden" id="checkadmin_c" name="checkadmin_c" value="${list1}"  >
   <input type="hidden" id="uncheckadmin_c" name="uncheckadmin_c" > 
   
   <input type="hidden" id="checkadmin_v" name="checkadmin_v" value="${list2}"   >
   
   <!--list of sizes of each function  -->
  <input type="hidden" id="copy_list_size" name="copy_list_size" value="${copy_list_size}"  > 
  <input type="hidden" id="vw_list_size" name="vw_list_size" value="${vw_list_size}">
  <input type="hidden" id="cr_list_size" name="cr_list_size" value="${cr_list_size}">
  <input type="hidden" id="up_list_size" name="up_list_size" value="${up_list_size}">
  <input type="hidden" id="auth_list_size" name="auth_list_size" value="${auth_list_size}">
  <input type="hidden" id="del_list_size" name="del_list_size" value="${del_list_size}">
   
   <input type="hidden" id="checkadmin_cr" name="checkadmin_cr"  value="${list6}"  >
   
   
   <input type="hidden" id="checkadmin_a" name="checkadmin_a"  value="${list4}" >
   <input type="hidden" id="uncheckadmin_a" name="uncheckadmin_a" > 
   
   <input type="hidden" id="checkadmin_u" name="checkadmin_u" value="${list3}"  >
   <input type="hidden" id="uncheckadmin_u" name="uncheckadmin_u"  > 
   
   <input type="hidden" id="checkadmin_d" name="checkadmin_d"  value="${list5}" >
 <input type="hidden" id="uncheckadmin_d" name="uncheckadmin_d" >
   
 
    <input type="hidden" id="userssize" name="userssize" value="${userssize}">
   <input type="hidden" id="rolessize" name="rolessize" value="${rolessize}">
   
   <input type="hidden" id="Copy1" name="Copy1">
   
   <input type="hidden" id="Copyid" name="Copyid"  value="${id}">
   
   
      <input type="hidden" id="auth_stat" name="auth_stat" value="${auth_stat}" >
   
   <input type="hidden" id="mod" name="mod"  value="${mode}">
      <input type="hidden" id="version" name="version" value="${version}">
   
   <input type="hidden" id="once_auth" name="once_auth"  value="${once_auth}">
   
   
   <input type="hidden" id="a" name="a"  value="${AT}">
   <input type="hidden" id="c" name="c"  value="${CP1}">
   <input type="hidden" id="cr" name="cr"  value="${CR}">
   <input type="hidden" id="up" name="up"  value="${UP}">
   <input type="hidden" id="de" name="de"  value="${DE}">
   <input type="hidden" id="vi" name="vi"  value="${VI}">
   
   
    <input type="hidden" id="checkssize" name="checkssize"  value="${checkssize}">
    <input type="hidden" id="checkssizemb" name="checkssizemb"  value="${checkssizemb}">
   
     <input type="hidden" id="okdelete11" name="okdelete11"  value="${okdelete}">
      <input type="hidden" id="Blur" name="Blur"  value="${Blur}">
   
    <input type="hidden" id="BlurPreviour" name="BlurPreviour"  value="${BlurPreviour}">
     <input type="hidden" id="All" name="All"  value="${All}">
   
    <input type="hidden" id="lastchance" name="lastchance">
 
<br><br>
 
  <div  id="admin">
 <div class="wrap table-responsive">
 
		
 
 <table class="head" width="100%" class=" table " cellspacing="0" border=3  >
						 <tr>

          
          <td colspan="7" style="text-align:center;background-color:#2B5979;color:#ffffff">
            <h3 id="box">Admin Permissions</h3>
          </td>
        </tr>
        
     <!--    <tr> -->
         			   <tr>
			  <th>Screen Names</th>			   
          <th>Copy</th>
          <th>View</th>
          <th>Create</th>
          <th>Authorize</th>
          <th>Modify</th>
          <th>Delete</th>
        </tr>
        
         </table>
         
         <div class="inner_table">
          <table>
        <c:forEach var="screen" items="${Admin}" >
        
			<tr >
			
          <td style="text-align:center;">
         <h5>   ${screen.screen_name}</h5>
          
          </td>
          <td>
         <input type="checkbox"  class="hasCopyPermission" name="hasCopyPermission" value=" ${screen.screen_Id}">
         
          </td>
          <td>
           <input type="checkbox" id ="hasReadPermission" class="hasReadPermission" name="hasReadPermission"  value=" ${screen.screen_Id}">
          </td>
          <td>
            <input type="checkbox" class="hasCreatePermission" name="hasCreatePermission" value=" ${screen.screen_Id}">
          </td>
          <td>
       <input type="checkbox" class="hasAuthorizePermission" name="hasAuthorizePermission" value=" ${screen.screen_Id}">
          </td>
          <td>
           <input type="checkbox" class="hasUpdatePermission" name="hasUpdatePermission" value=" ${screen.screen_Id}">
          </td>
          <td>
       <input type="checkbox" class="hasDeletePermission" name="hasDeletePermission" value=" ${screen.screen_Id}">
          </td>
        </tr>
        </c:forEach>
       
				
          </table>
			
		 </div>	 
			 </div>	 
			 
			</div>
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
	    			
	    		 	$("a.Role").addClass('active'); 
	    			$("a.RoleDetails").addClass('active'); 
	});
	</script>
	
	
</body>
</html>
