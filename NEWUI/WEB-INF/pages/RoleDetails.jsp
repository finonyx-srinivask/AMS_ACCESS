<%@ page language="java" contentType="text/html; charset=utf-8"
	pageEncoding="utf-8"%>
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
<link rel="icon" href="images/logo.png" type="image/png" size="16x16">
	<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />

	<script src="https://ajax.googleapis.com/ajax/libs/jquery/1.6.2/jquery.min.js"></script>
	

	<title>Alert Management System</title>
	
	<link href="css/modern.css" rel="stylesheet">  
	
	<script src="js/settings.js"></script>
 
 <script src="js/app.js"></script> 
	
	
	<!-- Custom CSS -->
 <link href="css/style.css" rel='stylesheet' type='text/css' />
 
 
	
	<!-- END SETTINGS -->
	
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
	
	$("#lov").hide();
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





$(document).ready(function(){
	

	
		$('#n').click(function(){
			
			
			//to clear label values
			document.getElementById("sl").innerHTML = "";
			document.getElementById("el").innerHTML = "";
		
			document.getElementById('id').readOnly = false;		
         document.getElementById('description').readOnly = false;	
 
		$("#status1").attr('disabled',false);
		$('#admin').find('input, textarea').attr('disabled',false);    
            
			    document.getElementById('S').style.display ="block";
				document.getElementById('n').style.display ="none";
				
				document.getElementById('q').style.display ="none";
				document.getElementById('qy').style.display ="none";
				
				
				 document.getElementById('back').style.display ="block";
				
			});	
				$('#q').click(function(){
					
					$("#lov").show();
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
	            
	             $("#lov").click(function(){


	        		 document.getElementById('mapping1').style.display = "block";
	          		  $.get('roleajaxfetch1', {

	        	       }, function(response) {
	        	    	   var select = $('#nethu2');
	        	    	   select.find('td').remove();
	        	    	   if(response=="")
	        	    		   {
	        	    		   document.getElementById('mapped9').value ="No data available";

	        	    		   document.getElementById('error').style.display="block";
	        	    		   document.getElementById('nethu2').style.display = "none";
	        	    		   }

	        		       response.forEach(function(data) {

	        		    	   document.getElementById('error').style.display="none";
	        		    	   document.getElementById('mapping1').style.display = "block";
	        		    	   if(data.description != undefined)
	    		    		   {
	        				   var new_row=
	        					   "<table><tr><td style='width:50%;'><input class='roleid1'  name='' type='text'  value='"+data.role_id+"' style='padding-left:5px;width:100%;' readonly></td><td style='width:50%;'><input class='roledesc'  name='' type='text'  value='"+data.description+"' style='padding-left:5px;width:100%;' readonly></td></tr></table>";
	    		    		   }
	        		    	   else{
	        		    		   var new_row=
		        					   "<table><tr><td style='width:50%;'><input class='roleid1'  name='' type='text'  value='"+data.role_id+"' style='padding-left:5px;width:100%;' readonly></td><td style='width:50%;'><input class='roledesc'  name='' type='text'  value='' style='padding-left:5px;width:100%;' readonly></td></tr></table>";
	        		    	   }
	        					$("#nethu2").append(new_row);


	        		    	   });
	        		       });
	        	 });
	             
	             
	        	 $('#nethu2').on( 'click', '.roleid1', function (e) {
	     			var val = $(this).closest('tr').find('.roleid1').val();
	     			 document.getElementById("id").value=val;
	     			$("#backhidden1").fadeOut(200);
	     			document.getElementById('abc1').style.display = "none";
	     			 $("html").removeClass("htmlcss");

	     			});
	        	 $('#nethu2').on( 'click', '.roledesc', function (e) {
		     			var val = $(this).closest('tr').find('.roleid1').val();
		     			 document.getElementById("id").value=val;
		     			$("#backhidden1").fadeOut(200);
		     			document.getElementById('abc1').style.display = "none";
		     			 $("html").removeClass("htmlcss");

		     			});
	});

function MakerEither()
{
	document.getElementById('el').innerHTML ="";
 var role_id=document.getElementById("id").value ;
   if (role_id!='') {
	 	 
		    $.post('role_id.web', {
		    	role_id : role_id
					}, function(response) {
		    	if(response!=0){
		   	window.location="fetch?id="+response;

		    	}else{
		    		
		 		   	$("html").removeClass("htmlcss");
		    		document.getElementById('el').innerHTML = "No data available";
		    	}
});
} 
   else
	{
	alert("Role ID is mandatory");
	}
}
function div_close1()
{
	$("#backhidden1").fadeOut(200);
	document.getElementById('abc1').style.display = "none";
	 $("html").removeClass("htmlcss");
	return true;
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
function roleid()
{

	$("#backhidden1").fadeTo(200, 1);
	document.getElementById('abc1').style.display = "block";
	 $("html").addClass("htmlcss");
	return true;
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
 #admin td {
    padding: 15px;
    text-align:center;
word-wrap: break-word;
} 
 #admin table tr th {
 border: 1px solid #ddd;
    padding: 15px;
    text-align:center;
word-wrap: break-word;
} 

.inner_table  tr,td {    
    border: 1px solid #ddd;
 text-align : center;
	vertical-align: middle;
    position: relative;
    bottom: 1px;
}

.inner_table {
	width:950px;
	height: 162px;
	 overflow-y: auto; 
	 overflow-x:hidden;
}
 .inner_table table tr td {
    padding-left: 2px;
	word-wrap: break-word;
	text-align : center;
} 
.wrap {
	width: 950px;
}

.wrap table {
	width: 950px;
	table-layout: fixed;
	color:black;
	margin-bottom:0px;
}
	.wrap1 {
	min-width:100% ;
}

.wrap1 table {
	min-width:100% ;
	table-layout: fixed;
}
.inner_table1{
	min-width:100% ;
	height: 192px;
	overflow-x: scroll;
	overflow-y:auto;
}
table tr th {
    text-align:center;
    color:black;
}
.inner_table1 table tr td {
    padding-left: 2px;
	border: 1px solid black;
	word-wrap: break-word;
	text-align : left;
}
/*  @media screen and (min-device-width: 768px) and (max-device-width: 1024px) {
.inner_table {
	width:770px;
	overflow-x:scroll;
	
}
.wrap {
	width: 770px;
}

.wrap table {
	width: 770px;
}
}  */
 @media screen and (min-device-width: 1366px)
{
.inner_table {
	width:1024px;
}
.wrap {
	width: 1024px;
}

.wrap table {
	width: 1024px;
}
} 

#box {
  height: 6px;
  text-align: center;
}

</style>	
	
	
</head>

<body>
	<div class="splash active">
		<div class="splash-icon"></div>
	</div>
	

	<div class="wrapper">
		<nav id="sidebar" class="sidebar">
		
	      <a class="sidebar-brand" href="index">
          <svg>
            <use xlink:href="#ion-ios-pulse-strong"></use>
          </svg>
          Finonyx
        </a>
			<div class="sidebar-content">
				<div class="sidebar-user">
					<img src="images/avatar.png" class="img-fluid rounded-circle mb-2" alt="Linda Miller" />
					<div class="font-weight-bold"> Welcome ${username}</div>
					<small>Last Login:${last_logging}</small>
				</div>

				<ul class="sidebar-nav">
					<!-- <li class="sidebar-header">
						Main
					</li> -->
					 <c:choose>
                        <c:when test="${not empty Sidemenulist}">
                        <c:forEach var="screen" items="${Sidemenulist}">
                      <c:if test="${screen.SCREEN_ID == 'CGM' && screen.has_Read_Permission == true}">
					<li class="sidebar-item ">
						<a href="#Charg" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Charge</span>
              </a>
						<ul id="Charg" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item "><a class="sidebar-link" href="Charge">Details</a></li>
							<li class="sidebar-item "><a class="sidebar-link" href="Charge_summary">Summary</a></li>
							
						</ul>
					</li>
					</c:if>
					 <c:if test="${screen.SCREEN_ID == 'CGS' && screen.has_Read_Permission == true}"> 
					<li  class="sidebar-item">
						<a href="#ChargeStatement" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Charge Statement</span>
              </a>
						<ul id="ChargeStatement" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="ChargeStatement">Statement</a></li>
							
						</ul>
					</li>
					</c:if>
					  <c:if test="${screen.SCREEN_ID == 'CPS' && screen.has_Read_Permission == true}">
					<li class="sidebar-item">
						<a href="#ProfileSummary" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Profile Summary</span>
              </a>
						<ul id="ProfileSummary" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="ProfileSummary">Summary</a></li>
							
						</ul>
					</li>
					</c:if>
					   <c:if test="${screen.SCREEN_ID == 'CRM' && screen.has_Read_Permission == true}">
					<li class="sidebar-item">
						<a href="#Customer" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Default Profile</span>
              </a>
						<ul id="Customer" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="customermaintenance">Details</a></li>
							<li class="sidebar-item"><a class="sidebar-link" href="cust_summary">Summary</a></li>
						</ul>
					</li>
					</c:if>
					  <c:if test="${screen.SCREEN_ID == 'CRMA' && screen.has_Read_Permission == true}">
					<li class="sidebar-item">
						<a href="#Customeradd" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Additional Profile</span>
              </a>
						<ul id="Customeradd" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="customermaintenanceadd">Details</a></li>
							<li class="sidebar-item"><a class="sidebar-link" href="cust_summaryadd">Summary</a></li>
						</ul>
					</li>
					</c:if>
					 <c:if test="${screen.SCREEN_ID == 'GPM' && screen.has_Read_Permission == true}">
					<li class="sidebar-item">
						<a  href="#Group" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Group</span>
              </a>
						<ul id="Group" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="GroupCreation">Details</a></li>
							<li class="sidebar-item"><a class="sidebar-link" href="GroupSummary">Summary</a></li>
						</ul>
					</li>
					</c:if>
					 <c:if test="${screen.SCREEN_ID == 'MSM' && screen.has_Read_Permission == true}">
					<li class="sidebar-item">
						<a href="#Message" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Message</span>
              </a>
						<ul id="Message" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="messagemaintenance">Details</a></li>
							<li class="sidebar-item"><a class="sidebar-link" href="message_summary">Summary</a></li>
						</ul>
					</li>
					</c:if>
					<c:if test="${screen.SCREEN_ID == 'PMT' && screen.has_Read_Permission == true}">
					<li class="sidebar-item">
						<a href="#Promotions" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Promotions</span>
              </a>
						<ul id="Promotions" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="promotions">Details</a></li>
							<li class="sidebar-item"><a class="sidebar-link" href="promotion_summary">Summary</a></li>
						</ul>
					</li>
					</c:if>
					<c:if test="${screen.SCREEN_ID == 'PRS' && screen.has_Read_Permission == true}">
					<li class="sidebar-item">
						<a href="#NonCustomers" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Prospects</span>
              </a>
						<ul id="NonCustomers" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="noncustomers">Details</a></li>
							<li class="sidebar-item"><a class="sidebar-link" href="noncustomer_summary">Summary</a></li>
						</ul>
					</li>
					</c:if>
					  <c:if test="${screen.SCREEN_ID == 'RLM' && screen.has_Read_Permission == true}">
					<li class="sidebar-item active">
						<a href="#Role" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Role</span>
              </a>
						<ul id="Role" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item active"><a class="sidebar-link" href="Roles">Details</a></li>
							<li class="sidebar-item"><a class="sidebar-link" href="summary">Summary</a></li>
						</ul>
					</li>
					</c:if>
					  <c:if test="${screen.SCREEN_ID == 'URM' && screen.has_Read_Permission == true}">
					<li class="sidebar-item">
						<a href="#user" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">User</span>
              </a>
						<ul id="user" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="user_creation">Details</a></li>
							<li class="sidebar-item"><a class="sidebar-link" href="user_summary">Summary</a></li>
						</ul>
					</li>
					</c:if>
					 <c:if test="${screen.SCREEN_ID == 'UPD' && screen.has_Read_Permission == true}">
					<li class="sidebar-item">
						<a href="#Uploads" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Uploads</span>
              </a>
						<ul id="Uploads" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="uploads">Details</a></li>
							<li class="sidebar-item"><a class="sidebar-link" href="uploadserror">Summary</a></li>
						</ul>
					</li>
					</c:if>
					
					</c:forEach>
					</c:when>
					</c:choose>

					<!-- <li class="sidebar-header">
						Extras
					</li> -->
					 <c:choose>
                        <c:when test="${not empty Sidemenulist}">
                        
					<li class="sidebar-item">
						<a href="#Others" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Others</span>
              </a>
						<ul id="Others" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
						<c:forEach var="screen" items="${Sidemenulist}">
						 <c:if test="${screen.SCREEN_ID == 'CPD' && screen.has_Read_Permission == true}">
							<li class="sidebar-item"><a class="sidebar-link" href="changepassword">Change Password</a></li>
							</c:if>
							  <c:if test="${screen.SCREEN_ID == 'TMN' && screen.has_Read_Permission == true}">
							<li class="sidebar-item"><a class="sidebar-link" href="session_terminatn">Terminate User</a></li>
							</c:if>
							  <c:if test="${screen.SCREEN_ID == 'ADT' && screen.has_Read_Permission == true}">
							<li class="sidebar-item"><a class="sidebar-link" href="AuditScreen">Application Audit</a></li>
							</c:if>
							 <c:if test="${screen.SCREEN_ID == 'JOB' && screen.has_Read_Permission == true}">
							 <li class="sidebar-item"><a class="sidebar-link" href="Jobs">Jobs</a></li>
							 </c:if>
							  <c:if test="${screen.SCREEN_ID == 'STA' && screen.has_Read_Permission == true}">
							  <li class="sidebar-item"><a class="sidebar-link" href="Stats">Status</a></li>
							  </c:if>
							  </c:forEach>
						</ul>
						
					</li>
					</c:when>
					</c:choose>
					
					
				</ul>
			</div>
			 
					</nav>
		<div class="main">
			<nav class="navbar navbar-expand navbar-theme" style="height:64px;">
			
			<div class="navbar-collapse collapse">
					<ul class="navbar-nav ml-auto">
						
							<li class="nav-item dropdown ml-lg-2">
							<a class="nav-link dropdown-toggle position-relative" href="#" id="userDropdown" data-toggle="dropdown">
                <i class="align-middle fas fa-cog"></i>
              </a>
							<div class="dropdown-menu dropdown-menu-right" aria-labelledby="userDropdown">
								
								 <c:set var="contextPath" value="${pageContext.request.contextPath}"/>
								<a class="dropdown-item" href="${contextPath}/account/logout"><i class="align-middle mr-1 fas fa-fw fa-arrow-alt-circle-right"></i> Sign out</a>
							</div>
						</li>
					</ul>
				</div>
			
			</nav>
			<main class="content">
				<div class="container-fluid">
				
				

					<div class="header">
						<h1 class="header-title">
							Role Details
						</h1>
						<nav aria-label="breadcrumb">
							<ol class="breadcrumb">
								<li class="breadcrumb-item"><a href="#">Role</a></li>
								<li class="breadcrumb-item active" aria-current="page">Role Details</li>
							</ol>
						</nav>
					</div>
					<div class="row">
						<div class="col-12 col-xl-12">
							<div class="card">
								<div class="card-header">
									<h5 class="card-title">Role Details</h5>
									
								</div>
								
								<div class="card-body">
								
								<form  method="POST" action="Rolecreate" id="roleform"  >	
								
								 <div class="row">
					
								<button type="button"  id="n"  name="action"  class="btn btn-primary" style="margin-left:10px;">New</button>

 <button type="button"  id="q"  name="action" class="btn btn-primary"  style="margin-left:10px;" >Enter Query</button>

 <button type="button"  id="back"   name="back"  onclick="location.href='backRole'" class="btn btn-primary"  style="margin-left:10px;">Cancel</button>

 <input type="submit"  id="S"   name="action" class="btn btn-primary" value="Save" style="margin-left:10px;" onclick="return save();"/>

   <input type="button"  id="qy"    name="action" class="btn btn-primary" value="Execute Query" onclick="return MakerEither();" style="margin-left:10px;"  />
 <label style="color:green;padding-top:7px;" class="control-label" id="sl">&nbsp;${save}</label>
<label style="color:red;padding-top:7px;" class="control-label" id="el">&nbsp;${error}</label>

 </div>
						
									 		<br>
									<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Role ID</label><label style="color: red;padding-left:10px;">*</label>
											
											 <input type="text" class="form-control"  name="id"  id="id"  value="${id}" required onkeyup="this.value = this.value.toUpperCase();"> 
												
											
											
				                     	</div>				
										</div>
										  <div class="col-sm-1 col-xs-2  LoVicon"  >
	                 <a style="display:inline-block;padding-top:30px;" id="lov" class="lov_Data" ><img src="images/Lov.gif" width="22px" onclick="roleid()" style="margin-left:-20px;"></img></a>
	                  </div>
										
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Role Description</label>
											
											<input type="text" class="form-control"  name="description"  id="description" value="${des}"> 
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
										 </div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Record Status</label>
											
											 <select class="form-control" name="status1" id="status1">
                                             <option value="O" selected >Open</option>
                                             <!-- <option value="C" >Close</option> -->

                                               </select>
											
											
										</div>
										</div>
																			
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
    
    <br>
 

												
										<div  id="admin">
  <div class="table-responsive">
 <div class="wrap ">
 
		
 
 <table class="head" width="100%" class=" table " cellspacing="0" border=0  >
						 <tr>

          
          <td colspan="7" style="text-align:center;background-color:#336BBD;color:#ffffff">
            <h3 id="box" style="color:white;padding-bottom:2%;">Permissions</h3>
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
         <h6>   ${screen.screen_name}</h6>
          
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
     
    <div id = "backhidden1">

  <div id="abc1" >
  <div style="background-color:white;">
  <button type="button"  id="close1" onclick="div_close1()"  name="action" class="btn btn-primary"  value="close" style="background-color:#3177b4;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button>
<div class="wrap1">
<div id="nethu3">
	<div  id="mapping1">
      <table class="head"    width="100%" class="table  table-bordered table-responsive" cellspacing="0" border=3  style="border-left: 0px solid black;border-right : 0px solid black;">

						<thead>
					  <tr style="background-color: #3177b4; color: #ffffff;text-align: center;">
						  
						  <th   width="50%" style="padding:5px;"><font color='white'>ROLE</font></th>
						  <th   width="50%" style="padding:5px;"><font color='white'>DESCRIPTION</font></th>
						    </tr>
						    </thead>
					</table>
					<div class="inner_table1" style="background-color:white;" id="nethu2"  >
					<!-- <div id="load" style="background-color:white;" > -->
				  <table >

				  </table>
				 </div>
				 <div class="inner_table1" style="background-color:white;" id="error"  >
				 <table>
				 <input type="text"  id="mapped9" name="mapped9" style="text-align:center;width:100%;color:red;" readonly>
				 </table>
				 </div>
			 </div>
			 </div>
			 </div>
			 </div>
			 </div>
  </div>  
    
   										
									</form>
									
								</div>
							</div>
						</div>
						
						
					</div>

				</div>
			</main>
			
		</div>

	</div>

	 <svg width="0" height="0" style="position:absolute">
    <defs>
      <symbol viewBox="0 0 512 512" id="ion-ios-pulse-strong">
        <path
          d="M448 273.001c-21.27 0-39.296 13.999-45.596 32.999h-38.857l-28.361-85.417a15.999 15.999 0 0 0-15.183-10.956c-.112 0-.224 0-.335.004a15.997 15.997 0 0 0-15.049 11.588l-44.484 155.262-52.353-314.108C206.535 54.893 200.333 48 192 48s-13.693 5.776-15.525 13.135L115.496 306H16v31.999h112c7.348 0 13.75-5.003 15.525-12.134l45.368-182.177 51.324 307.94c1.229 7.377 7.397 11.92 14.864 12.344.308.018.614.028.919.028 7.097 0 13.406-3.701 15.381-10.594l49.744-173.617 15.689 47.252A16.001 16.001 0 0 0 352 337.999h51.108C409.973 355.999 427.477 369 448 369c26.511 0 48-22.492 48-49 0-26.509-21.489-46.999-48-46.999z">
        </path>
      </symbol>
    </defs>
  </svg>	  	
	

</body>

</html>