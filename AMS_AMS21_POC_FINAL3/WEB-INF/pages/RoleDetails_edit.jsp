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
	
	$(document).ready(function(){
		
		$("#OK").click(function(){
		   	var id_delete=$("#multi_del").val();
		    
		    if(id_delete!=''){
		     
		   		window.location="role_delete?grplist="+id_delete;  
		    }else{
		    	alert("Select the Version and Mod for deletion");
		    	return false;
		    }

		});
		
		
		$('#okd').click(function(){
			document.getElementById("multi_del").required=true; 
		   	 var id=$("#searched_id").val();
		       $.get('delete_popval', {
		    	  id:id
		       	
		       }, function(response) {
		       var select = $('#multi_del');
		       select.find('option').remove();
		       $('<option>').val("").text(" Select The Version Mod ").appendTo(select);
		         $.each(response, function(index, value) {
		        	   $('<option>').val(value.ids).text(value.version).appendTo(select);
		     });
		       });
		  });
		

	});
	
	
	 $(function() {		
			
		 $('form').submit(function(e) {
			 
			 $("#loaderHidden").fadeTo(200, 1); 
	    		document.getElementById('loader').style.display = "block";
			 
			 
		 });
		 
		 
		 
		 
	 });
	
	
	
	
	
$(document).ready(function(){
	
	 $("#authorize").hide(); 
	 $("#okd").hide(); 
	 $("#modify").hide(); 
	
 var return_back=document.getElementById("fetch").value;
 
 var p=document.getElementById("c").value;
 
 
 var p1=document.getElementById("a").value;
/*  alert("bshow"+p1); */
 var p2=document.getElementById("de").value;
 var p3=document.getElementById("up").value;
 
 
 var p5=document.getElementById("previous_c").value;
 var p6=document.getElementById("next_c").value;
 var p7=document.getElementById("latest_c").value;
 var p8=document.getElementById("initial_c").value; 
 var p9=document.getElementById("searched_id").value; 
 
     var comp_val="fetch";
     var comp_val1="Error";
     var comp_val2="Error1";
     var i;
     
     if(return_back==comp_val){
    	 
    	  var strrr=document.getElementById("okdelete11").value;  
    	  var error = document.getElementById("summary").value;
    	  var bshow = document.getElementById("bshow").value;
    	  
    	   if(bshow=="backvalue"){
 				 $("#back1").show();
 				  $("#back").hide();
 			    }
    	   else{
    		   $("#back1").hide();
    	   }
    	  
    	   if(p==1){
	   				 $("#copy").show();
	   			    			 }
    	   else{
    		   $("#copy").hide();
    	   }
    	  
    	  
	   		  if(p1==1){
	   			  $("#authorize").show(); 
	   		   }
	   		 else{
	    		   $("#authorize").hide();
	    	   }
	   	if(p2==1){
	   		 $("#okd").show(); 
	   		   }
	   	else{
 		   $("#okd").hide();
 	   }
	   	if(p3==1){
	   		 $("#modify").show();
	   	}
	   	else{
	 		   $("#modify").hide();
	 	   }
     
  if(p5!=''){
	   
	  $("#prev").show();  
	    $("#prevfirst").show();    
	   
  }else{
	  $("#prev").show(); 
		   $("#prev").attr('disabled','disabled');  
		   $("#prevfirst").show();  
		    $("#prevfirst").attr('disabled','disabled');
  }
if(p6!=''){
	  $("#next").show();     
  }else{
	   $("#next").show(); 
	   $("#next").attr('disabled','disabled');  
  }
if(p7!=''){
if(p7==p9){
	
	
	 $("#nextlast").show();
	   $("#nextlast").attr('disabled','disabled'); 
	
}else{
	 $("#nextlast").show();
}
  }else{
	  $("#nextlast").show();
	   $("#nextlast").attr('disabled','disabled');
  }
  
  
  
  
  
  $('#prev').click(function(){
	  
	  if(bshow=="backvalue"){
		  window.location="fetch?id="+p5+"~0";  
	  }
	  else{
			window.location="fetch?id="+p5; 
	  }
	
		 
	 });
	 $('#next').click(function(){
		 if(bshow=="backvalue"){
			  window.location="fetch?id="+p6+"~0";  
		  }
		  else{
			  window.location="fetch?id="+p6;
		  }
 		
 		 
 	 });
	 $('#nextlast').click(function(){
		 if(bshow=="backvalue"){
			  window.location="fetch?id="+p7+"~0";  
		  }
		  else{
			  window.location="fetch?id="+p7;
		  }
 		 
 	 });
 	 $('#prevfirst').click(function(){
 		 if(bshow=="backvalue"){
			  window.location="fetch?id="+p8+"~0";  
		  }
		  else{
			  window.location="fetch?id="+p8;
		  }
  		 
  	 });
	
 	 
 	
		$('#modify').click(function(){
			
			//to clear label values
			document.getElementById("sl").innerHTML = "";
			
			 var error = document.getElementById("summary").value;
			if(error=="NOT")
				{
				alert("Fetch the latest record");
				}
				
			else
				{
				
			
			document.getElementById('id').readOnly = true;		
      document.getElementById('description').readOnly = false;	

			$("#status1").attr('disabled',false);
            
            document.getElementById('S').style.display ="block";
				 document.getElementById('modify').style.display ="none";
				 document.getElementById('copy').style.display ="none";
				
				 document.getElementById('authorize').style.display ="none";
				
				 $('#admin').find('input, textarea').attr('disabled',false);
				 document.getElementById('okd').style.display ="none";
				 document.getElementById('gridd').style.display ="none";
				
				 document.getElementById("modify1").value = "Modify";
					$("#back1").hide();
					$("#back").show();
				}
		
			});	
		
		
$('#copy').click(function(){
	//to clear label value
	document.getElementById("sl").innerHTML = "";
	
			document.getElementById('id').readOnly = false;		
      document.getElementById('description').readOnly = false;		
      document.getElementById('gridd').style.display ="none";
            
            document.getElementById('S').style.display ="block";
				
				 $('#admin').find('input, textarea').attr('disabled',false);
				 document.getElementById("status1").value ="Open";
				 document.getElementById('modify').style.display ="none";
				 document.getElementById('copy').style.display ="none";
				
				 document.getElementById('authorize').style.display ="none";
			
				 document.getElementById('okd').style.display ="none";
	
				 document.getElementById("id").value = "";
			
				 document.getElementById("Copy1").value = "copy";
				 $("#status1").attr('disabled',true);
					$("#back1").hide();
					$("#back").show();
			});	
 	 
 //added on 19-09-18
$('#authorize').click(function(){
	 $("#status1").attr('disabled',false);
});	
 	 
	 
		//Admin auto click code
		
		//copy
		 var ib=[];
 	 var str1 = document.getElementById("checkadmin_c").value;
 	
 	 ib = str1.split("  ");
 	
 	  var checks = document.getElementsByClassName('hasCopyPermission');
			var size=document.getElementById('adminsize').value;
			var size1=document.getElementById('copy_list_size').value;
		           
		                for(j=0;j<size1;j++)
			    		 {
 	 for(i=0;i<size;i++)
 		 {
 		
 		 if(ib[j].trim()===checks[i].value.trim())
 			 {
 			
 	$("input:checkbox[class=hasCopyPermission][value='"+checks[i].value+"']").prop('checked', true);
 	
 			 }
 		 
 		 }	 }
		                
		      
		                //read
		                var ib=[];
				    	 var str1 = document.getElementById("checkadmin_v").value;
				    	
				    	 ib = str1.split("  ");
				    	  var checks = document.getElementsByClassName('hasReadPermission');
							var size=document.getElementById('adminsize').value;
							var size1=document.getElementById('vw_list_size').value;
						           
						                for(j=0;j<size1;j++)
							    		 {
				    	 for(i=0;i<size;i++)
				    		 {
				    		
				    		 if(ib[j].trim()===checks[i].value.trim())
				    			 {
				    	
				    	$("input:checkbox[class=hasReadPermission][value='"+checks[i].value+"']").prop('checked', true);
				    	
				    			 }
				    		 
				    		 }	 }
						                
						         
						        //create        
						           var ib=[];
								    	 var str1 = document.getElementById("checkadmin_cr").value;
								    	
								    	 ib = str1.split("  ");
								    	
								    	  var checks = document.getElementsByClassName('hasCreatePermission');
											var size=document.getElementById('adminsize').value;
											var size1=document.getElementById('cr_list_size').value;
										    for(j=0;j<size1;j++)
											    		 {
								    	 for(i=0;i<size;i++)
								    		 {
								    		
								    		 if(ib[j].trim()===checks[i].value.trim())
								    			 {
								    			
								    	$("input:checkbox[class=hasCreatePermission][value='"+checks[i].value+"']").prop('checked', true);
								    	
								    			 }
								    		 
								    		 }	 }

										    //authorize
										                var ib=[];
												    	 var str1 = document.getElementById("checkadmin_a").value;
												    	
												    	 ib = str1.split("  ");
												    	  var checks = document.getElementsByClassName('hasAuthorizePermission');
												    	 
															var size=document.getElementById('adminsize').value;
															
															var size1=document.getElementById('auth_list_size').value;
															
														                for(j=0;j<size1;j++)
															    		 {
												    	 for(i=0;i<size;i++)
												    		 {
												    		
												    		 if(ib[j].trim()===checks[i].value.trim())
												    			 {
												    			
												    	$("input:checkbox[class=hasAuthorizePermission][value='"+checks[i].value+"']").prop('checked', true);
												    	
												    			 }
												    		 
												    		 }	 }											                
										                
														                //update
														                var ib=[];
																    	 var str1 = document.getElementById("checkadmin_u").value;
																    	
																    	 ib = str1.split("  ");
																    	  var checks = document.getElementsByClassName('hasUpdatePermission');
																    	 
																			var size=document.getElementById('adminsize').value;
																			
																			var size1=document.getElementById('up_list_size').value;
																			
																		                for(j=0;j<size1;j++)
																			    		 {
																    	 for(i=0;i<size;i++)
																    		 {
																    		
																    		 if(ib[j].trim()===checks[i].value.trim())
																    			 {
																    			
																    	$("input:checkbox[class=hasUpdatePermission][value='"+checks[i].value+"']").prop('checked', true);
																    	
																    			 }
																    		 
																    		 }	 }	
																		                
																		                
																		                //delete
																		                var ib=[];
																				    	 var str1 = document.getElementById("checkadmin_d").value;
																				    	
																				    	 ib = str1.split("  ");
																				    	  var checks = document.getElementsByClassName('hasDeletePermission');
																				    	 
																							var size=document.getElementById('adminsize').value;
																							
																							var size1=document.getElementById('del_list_size').value;
																							
																						                for(j=0;j<size1;j++)
																							    		 {
																				    	 for(i=0;i<size;i++)
																				    		 {
																				    		
																				    		 if(ib[j].trim()===checks[i].value.trim())
																				    			 {
																				    			
																				    	$("input:checkbox[class=hasDeletePermission][value='"+checks[i].value+"']").prop('checked', true);
																				    	
																				    			 }
																				    		 
																				    		 }	 }	
		
	
	
	
	 
	 document.getElementById('S').style.display ="none";
		 document.getElementById('id').readOnly = true;		
		 document.getElementById('description').readOnly = true;	
		 
		 document.getElementById('admin').style.display ="block";
		
		 $('#admin').find('input, textarea').attr('disabled',true);
			$("#status1").attr('disabled',true);
			
			
	
	     	 
     } 
     
     
     
     
     else if(return_back==comp_val1)
    	 {
    	 document.getElementById('okdelete').style.display ="none"; 
    	 document.getElementById('gridd').style.display ="none";
    	 document.getElementById('id').readOnly = false;		
         document.getElementById('description').readOnly =true;
     	$("#status1").attr('disabled',true);
             
			    document.getElementById('S').style.display ="none";
				 document.getElementById('modify').style.display ="none";
				 document.getElementById('copy').style.display ="none";
			
				 document.getElementById('authorize').style.display ="none";
				 document.getElementById('admin').style.display ="none";
				
				
					 document.getElementById('okd').style.display ="none";
					
				
    	 }
     else if(return_back==comp_val2)
	 {
    	 document.getElementById('okdelete').style.display ="none"; 
    	 document.getElementById('gridd').style.display ="none";
	 document.getElementById('id').readOnly = false;		
     document.getElementById('description').readOnly = false;		
 	$("#status1").attr('disabled',true);
		    document.getElementById('S').style.display ="block";
			document.getElementById('admin').style.display ="block";
		
			 document.getElementById('modify').style.display ="none";
			 document.getElementById('copy').style.display ="none";
		
			 document.getElementById('authorize').style.display ="none";
			
		
				 document.getElementById('okd').style.display ="none";
				 
				
	 }
	
});
$(document).ready(function(){
	

	
				
				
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
	



function div_show() {
	$("#backhidden4").fadeTo(200, 1)
	document.getElementById('abcdefg').style.display = "block";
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
function save(){
	 var status = "false";
	 var status1 = "false";
	 var count = 0;
	 var index=1;
	 var count1 = 0;
	 var index1=1;
	 var size1=document.getElementById('adminsize').value;
	 size1=Number(size1)+1;
	 
	 
	  	 $("input[name=hasReadPermission]").each(function(){
	  		index++;
	  		if(status == "false")
	  			{
	     	 if($(this).is(":checked")){ 
	     		
	         } 
	     	 else
	     		 {
	     		
	     		var read1 = $(this).val();
	     		
	     		 $("input[name=hasCopyPermission]").each(function(){
	     			if($(this).is(":checked"))
	     				{
	     			
	     				if(read1 == $(this).val())
	     					{
	     					status = true;
	     					return false;
	     					}
	     				
	     				}
	     		 });
	     		 $("input[name=hasCreatePermission]").each(function(){
	      			if($(this).is(":checked"))
	      				{
	      				
	      				if(read1 == $(this).val())
	      					{
	      					
	      					status = true;
	      					return false;
	      					}
	      				
	      				}
	      		 });
	     		 $("input[name=hasAuthorizePermission]").each(function(){
	       			if($(this).is(":checked"))
	       				{
	       				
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
	       				
	       				if(read1 == $(this).val())
	       					{
	       					
	       					status = true;
	       					return false;
	       					}
	       				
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
							status1 = "true";
							return false;
							}
							}
					 });
					
					
					}
				}
	  		else
	  			{
	  			count1 = 1;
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
	  	
	}
</script>
	

	

<style>	

#box {
  height: 6px;
  text-align: center;
}


 th, td {
    padding: 15px;
    text-align:center;
word-wrap: break-word;
} 


table, td, th {    
    border: 1px solid #ddd;
}

.inner_table {
	min-width:101.65%;
	height: 175px;
	 overflow-y: auto; 
	 overflow-x: auto;
}
 .inner_table table tr td {
    padding-left: 2px;

	word-wrap: break-word;
	text-align : center;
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
</style>

</head>
<body>
<div id="wrapper">
     <!-- Navigation -->
           <jsp:include page="/WEB-INF/pages/head.jsp"/>
             <!-- Navigation -->
        <div id="page-wrapper">
     <%--     <div class = "container-fluid">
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
		<form  method="POST" action="rolesedit" class="form-horizontal">
 <nav class="navbar-static-top screenhead"  >
     <br>
 <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Role Details</h3>
    
  <div class="row">
  <div class="btn-group col-sm-12">
  
 <button type="button"  id="back"   name="back"  onclick="location.href='backRole'" class="btn btn-primary"  style="border-radius:5px;">Cancel</button>
 <button type="button"  id="back1"   name="back1"  onclick="location.href='summary'" class="btn btn-primary"  style="border-radius:5px;">Back</button>

 <input type="submit"  id="S"   name="action" class="btn btn-primary" value="Save" style="margin-left:5px;border-radius:5px;"  onclick="return save();"/>
   <button type="button"  id="copy"   name="action" class="btn btn-primary"  style="margin-left:5px;border-radius:5px;" >Copy</button>
  <button type="button"  id="modify"   name="action" class="btn btn-primary"  style="margin-left:5px;border-radius:5px;" >Modify</button>
   <input type="submit"  id="authorize"   name="action" class="btn btn-primary" value="Authorize" style="margin-left:5px;border-radius:5px;"  />
 <button type="button"  id="okd"  onclick="div_show()"  name="action" class="btn btn-primary" value="Delete" style="margin-left:5px;border-radius:5px;"  >Delete</button>
   
   <label style="color:green;padding-top:7px;font-size:16px;" class="control-label" id="sl">&nbsp;${save}</label>
<label style="color:red;padding-top:7px;font-size:16px;" class="control-label" id="sl">&nbsp;${save1}</label>
   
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
 
<%--  <div class="form-group">
  <label class=" control-label col-sm-2">Role ID<label style="color: red;padding-left:10px;">*</label></label>
<div class="col-sm-3">
<input type="text" class="form-control"  name="id"  id="id"  value="${id}" required onkeyup="this.value = this.value.toUpperCase();"> 
    </div> 
 </div>

  <div class="form-group">
   <label class=" control-label col-sm-2">Role Description</label>
<div class="col-sm-3">
<input type="text" class="form-control"  name="description"  id="description" value="${des}"> 
    </div> 
 </div> --%>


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
 
 
 
 <!--navigations code  -->
 <input type="hidden" class="form-control" id="previous_c" value="${previous}" name="previous_c">
	  <input type="hidden" class="form-control" id="next_c" value="${next}" name="next_c">
	   <input type="hidden" class="form-control" id="latest_c" value="${latest_id}" name="previous_c">
	  <input type="hidden" class="form-control" id="initial_c" value="${initial_id}" name="next_c">
	  
	  
	   <input type="hidden" class="form-control" id="searched_id" value="${searched_id}" name="searched_id">
	   
	    <input type="hidden" class="form-control" id="bshow" value="${bshow}" name="bshow">
 
 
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
			  <th></th>			   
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
        <c:forEach var="screen" items="${Admin}">
        
			<tr>
			
          <td>
         <h5>   ${screen.screen_name}</h5>
          
          </td>
          <td>
         <input type="checkbox"  class="hasCopyPermission" name="hasCopyPermission" value=" ${screen.screen_Id}">
          </td>
          <td>
           <input type="checkbox" class="hasReadPermission" name="hasReadPermission"  value=" ${screen.screen_Id}">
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
<br>
<div class="table-responsive " id="gridd">
			<table class=" table table-bordered col-md-12" cellspacing="0" border=1	width="100%" style="overflow-x: auto;">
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
			<td>${auth_status}</td>
			<td>${version_mod}</td>
				<td>${maker_ids}</td>
					<td>${maker_date_stamp}</td>
					<td>${authorizer}</td>
					<td>${authorizer_date_stamp}</td>
			
			</tr>
			<tr></tr>
				</tbody>
			</table>
			<tr>                                   
                   <td colspan="4" style="align:right;">
                   <br>
             <input type="button"  id="prevfirst" class = "btn btn-primary"   name="action"  value="<<"   style="margin-left:5px;" />  
                    
         <input type="button"  id="prev" class = "btn btn-primary"   name="action"  value="<" style=""  />

   <input type="button"  id="next"  class = "btn btn-primary"   name="action" value=">"  style="" />
   
   <input type="button"  id="nextlast"  class = "btn btn-primary"  name="action" value=">>"  style=""/>
                  
                   
                   </td>
                                                                
</tr>
			</div>



    <div id="backhidden4">
 <div id="abcdefg">
 <div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close4()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;"><i class="fa fa-times" ></i></button> </div>
    <br>
     <div class="row " style="padding-left:50px;padding-right:40px;"> 
    <div class="col-sm-12" >
      <div class="form-group" style = "text-align:center;" >
     
       <label class="" for="pwd" style="color:white;">Version Mod</label>
        </div>
         <div class="form-group" >
      <div class="">          
          <select class="form-control" id="multi_del" name="multi_del" >
      </select>
      </div>
    </div>
    
<div class="form-group">
    <div class="" style = "text-align:center;" >
    <br> 
    <button type = "button"  name="action" value="Ok" id="OK" class = "btn btn-primary" style="padding-left:29px;padding-right:29px;">Ok</button> 
      </div>
      </div>
      
      </div>
     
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
