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
    font-size: 0.85em;
    line-height: 1.42857143;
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
	/* $(".loader").hide();  */
	  $(window).keydown(function(event){
	    if(event.keyCode == 13) {	
	      event.preventDefault();
	      return false;
	    }
	  });
	  
	  $(function() {		
			
			 $('form').submit(function(e) {
				 
				 $("#loaderHidden").fadeTo(200, 1); 
		   		document.getElementById('loader').style.display = "block";
				 
				 
			 });
			 
			 
			 
			 
		});
	
	  
	  document.getElementById('cust').style.display ="none";
		 document.getElementById('pros').style.display ="none";
		// document.getElementById('backhidden_pros').style.display ="none";
		 
		/*  $("#backhidden_pros").fadeOut(200);
			document.getElementById('abc_pros').style.display = "none"; */
	 $('#cust_pros').change(function(event) {
		
		 
		 $('#sAll').attr('checked', false);
		 $('#sAll_pros').attr('checked', false);
		 
		 /* code to remove table rows on change of drop down values */
		 $("table tbody").find('input[name="ipaddr"]').each(function(){
	                $(this).parents("tr").remove();
	                
	        });
		 $("table tbody").find('input[name="ipaddr_pros"]').each(function(){
             $(this).parents("tr").remove();
             
     });
			
			 var cust_pros = $("#cust_pros").val();
			//alert(cust_pros);
			 
			 if(cust_pros=='C'){
				 //alert(cust_pros);
				 document.getElementById('cust').style.display ="block";
				 document.getElementById('pros').style.display ="none";
				/*  document.getElementById('prospects').style.display ="none";
				 document.getElementById('dynamic').style.display ="block"; */
			 }
			 else{
				// alert("else loop");
				 document.getElementById('pros').style.display ="block";
				 document.getElementById('cust').style.display ="none";
				/*  document.getElementById('prospects').style.display ="block";
				 document.getElementById('dynamic').style.display ="none"; */
			 }
			 
		 }); 
	  
	  
	  
	});
</script>
<script type="text/javascript">
$(document).ready(function(){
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
	    		  // document.getElementById('load').style.display ="none";
		    	   document.getElementById('ajax').style.display ="none";
		    	   document.getElementById('ajaxerror').style.display ="block";
	    	   }
	    	      
		       response.forEach(function(data) {
		    	  // document.getElementById('load').style.display ="none";
		    	   document.getElementById('ajax').style.display ="block";
		    	   document.getElementById('ajaxerror').style.display ="none";
				 var new_row =
					"<tr><td style='width:25%;'><input class='firstName'  name='firstName' type='number'  value='"+data.CUSTOMER_NUMBER+"' id='firstName' style='padding-left:5px;width:100%;' readonly></td><td style='width:75%;'><input name='firstName1' type='text' value='"+data.CUSTOMER_NAME+"'  id='firstName1' class='firstName1' style='padding-left:5px;width:100%;' readonly /></td></tr>";
					$("#mapping").append(new_row);
					
		    	   });
		       });
		
	 });  
 	
 	
 	$('#Search_button_pros').click(function(){
		var num=document.getElementById('pros_name').value;	
		var num1=document.getElementById('pros_no').value;	
		   $.get('prospects_search', {      
			   pros_name:num,
			   pros_no:num1
	       }, function(response) {
	    	   var select = $('#mapping_pros');
	    	   	  select.find('tr td').remove();
	    	   	  
	    	   	  
	    	   if(response=="")
	    	   {
	    		   document.getElementById('mapped_pros').value ="No Data Available";
	    		  // document.getElementById('load_pros').style.display ="none";
		    	   document.getElementById('ajax_pros').style.display ="none";
		    	   document.getElementById('ajaxerror_pros').style.display ="block";
	    	   }
	    	      
		       response.forEach(function(data) {
		    	   //document.getElementById('load_pros').style.display ="none";
		    	   document.getElementById('ajax_pros').style.display ="block";
		    	   document.getElementById('ajaxerror_pros').style.display ="none";
				 var new_row =
					"<tr><td style='width:25%;'><input class='firstName_pros'  name='firstName_pros' type='text'  value='"+data.CUSTNO+"' id='firstName_pros' style='padding-left:5px;width:100%;' readonly></td><td style='width:75%;'><input name='firstName1_pros' type='text' value='"+data.NAME+"'  id='firstName1_pros' class='firstName1_pros' style='padding-left:5px;width:100%;' readonly /></td></tr>";
					$("#mapping_pros").append(new_row);
					
		    	   });
		       });
		
	 }); 
});
$(document).ready(function(){
	 $("#lov").hide();
	 $("#save").hide();
	 $("#S").hide();
	 $("#back").hide();
	 $("#qy").hide();
	var p4=document.getElementById("view").value;
	var p5=document.getElementById("create").value;
	   if(p4==1){
			$("#q").show();   
	   }
	   else{
		   $("#q").hide(); 
	   }
	   if(p5==1){
		   $("#n").show();
	   } 
	   else{
		   $("#n").hide();
	   } 
	
	   document.getElementById("cust_pros").disabled = true;
		document.getElementById("inputgroupid").disabled = true;
		document.getElementById("record_stat").disabled = true; 
		document.getElementById("newrow").disabled = true;
		document.getElementById("deleterow").disabled = true;
		document.getElementById("sAll").disabled = true;
		document.getElementById("sAll_pros").disabled = true;
		document.getElementById('ajaxerror').style.display ="none";
		document.getElementById('ajaxerror_pros').style.display ="none";
		document.getElementById('ajax').style.display ="none";
		
	 $("#S").click(function(){
		 
		 
		 var newrow = document.getElementById("newrow").value;
		var gid = document.getElementById("inputgroupid").value;
			
			var availgroup = document.getElementById("availgroup").value;
			
			 if(gid!='')
				 {
		 if(availgroup === gid)
				{
				document.getElementById("error").innerHTML = "Group already exists";
				return false;
			} 
			
				 }
			 
		 document.getElementById("cust_pros").required = true;
		 
		
		
		 
		 var c=document.getElementById("cust_pros").value;
		var same_values="",same_values1="";
		var empty_value = "",empty_value1 = "";
		if(c!='C'){
			 var check_all_textbox = 0;
	    	 var i=0;
	    	 var take =[];
	    	 var j=0;
	    	
 $('.InnerTable_pros').each(function(){  
 for(;i==check_all_textbox;i=i+2,j++)
 {
	 for(var k=j;k>=0;--k)
		 {
		 	if(take[k]==$(this).val())
		 		{
		 	//	alert("exit1");
		 			same_values="exit";    				 			
		 			  				 			
		 		} 
		 	if($(this).val() == "")
		 		{
		 		empty_value = "empty";
		 		}
		 }
	 
	 take[j]=$(this).val();
 }    		
 check_all_textbox++;
			   });
	 }else{
		 var check_all_textbox = 0;
    	 var i=0;
    	 var take =[];
    	 var j=0;
		 $('.InnerTable ').each(function(){  
		 for(;i==check_all_textbox;i=i+2,j++)
		 {
			 for(var k=j;k>=0;--k)
				 {
				 	if(take[k]==$(this).val())
				 		{
				 			same_values="exit";    				 			
				 			  				 			
				 		} 
				 	if($(this).val() == "")
				 		{
				 		empty_value = "empty";
				 		}
				 }
			 
			 take[j]=$(this).val();
		 }    		
		 check_all_textbox++;
		   });
		 
		 
	 }
		 
		 
		 if(same_values==="exit")
		 {  
    		 alert("Duplicate rows cannot be saved");  
    		 
		 	return false;
		 }
    	 else if(empty_value === "empty")
		 {  
    		 
    		alert("Add row");  
		 	return false;
		 }
    	/*  else
			{
			$("#loaderHidden").fadeTo(200, 1); 
			document.getElementById('loader').style.display = "block";
			  $("html").addClass("htmlcss");
			return true;
			} */
    	 
    	
	 }); 
	 $('#n').click(function(){
		 
		 document.getElementById("success").innerHTML = "";
		 document.getElementById("error").innerHTML = "";
			document.getElementById("newrow").disabled = false;
			document.getElementById("deleterow").disabled = false;
			document.getElementById("cust_pros").disabled = false;
		 $("#lov").hide();
		$("#save").hide();
		$("#S").show();
        $("#ad").show();
		$("#back").show();
		$("#n").hide();
		$("#q").hide();
		
         document.getElementById("inputgroupid").disabled = false;	
         document.getElementById("record_stat").disabled = false;
         $('#record_stat').attr('readonly', true);
 		document.getElementById("sAll").disabled = false;
 		document.getElementById("sAll_pros").disabled = false;
 		  var  idsAll_int=1;
		     var idsAll=0;
		     $(".add-row").click(function(){
		  idsAll=idsAll_int;
		  
		   document.getElementById("idsAll").value=idsAll;		    	 
		   var cust_pros= $("#cust_pros").val();
			  
		   if(cust_pros==""){
			   alert("Please select Customer or Prospect");
			   
		   }else{
		   
			  if(cust_pros=='C'){
				  document.getElementById('cust').style.display ="block";
				  document.getElementById('pros').style.display ="none";
				   var new_row="<tr><td style='width:10%;text-align:center;'><div class=''><div class='col-sm-12' style='padding-top:7px;'><input name='ipaddr' type='checkbox' value='checkbox'  id='chk' /></div</div></td><td ><div class='row form-group'><div class='col-sm-11 col-xs-10'><input name='Cust_number' class = 'InnerTable form-control' type='text' id='Cust_number"+idsAll+"'  value='' name='"+"Trans_code_name"+"' required readonly/></div><div class='col-sm-1 col-xs-2 LoVicon' style='margin-left:-25px;'><a style='display:inline-block;padding-top:5px;' class='lov_Data_OFS' ><img src='images/Lov.gif' width='22px'  id="+idsAll+" onclick='GetId(this.id);' class='Lov'></img></a></div></div></td><td><div class='row form-group'><div class='col-sm-12'><input name='Cust_name' class = 'InnerTable form-control' type='text' value='' id='Cust_name"+idsAll+"' readonly  required/></div></div></td></tr>";
			     	$("#dynamic").append(new_row);
			      	idsAll_int++;
			  }
			  else{
				  document.getElementById('cust').style.display ="none";
				  document.getElementById('pros').style.display ="block";
			//  alert("else loop on add row");
				   var new_row="<tr><td style='width:10%;text-align:center;'><div class=''><div class='col-sm-12' style='padding-top:7px;'><input name='ipaddr_pros' type='checkbox' value='checkbox'  id='chk' /></div</div></td><td ><div class='row form-group'><div class='col-sm-11 col-xs-10'><input name='Pros_number' class = 'InnerTable_pros form-control' type='text' id='Pros_number"+idsAll+"'  value='' name='"+"Trans_code_name"+"' required readonly/></div><div class='col-sm-1 col-xs-2 LoVicon' style='margin-left:-25px;'><a style='display:inline-block;padding-top:5px;' class='lov_Data_OFS' ><img src='images/Lov.gif' width='22px'  id="+idsAll+" onclick='GetId_pros(this.id);' class='Lov'></img></a></div></div></td><td><div class='row form-group'><div class='col-sm-12'><input name='Pros_name' class = 'InnerTable_pros form-control' type='text' value='' id='Pros_name"+idsAll+"' readonly  required/></div></div></td></tr>";
			     	$("#prospects").append(new_row);
			      	idsAll_int++;
			  }
		   }  
	     });  
		     
		     $('.firstName_pros').click(function(e){
					var val = $(this).closest('tr').find('.firstName_pros').val();
					var val1 = $(this).closest('tr').find('.firstName1_pros').val();
					var idaAll= $("#idAll").val();	
					idsAll=idaAll;
					 document.getElementById("Pros_number"+idsAll).value=val;
					 document.getElementById("Pros_name"+idsAll).value=val1;
			
					$("#backhidden_pros").fadeOut(200);
					document.getElementById('abc_pros').style.display = "none";
					$("html").removeClass("htmlcss");
				
					});
		     $('.firstName1_pros').click(function(e){
						var val = $(this).closest('tr').find('.firstName_pros').val();
						var val1 = $(this).closest('tr').find('.firstName1_pros').val();
						var idaAll= $("#idAll").val();	
						idsAll=idaAll;
						 document.getElementById("Pros_number"+idsAll).value=val;
						 document.getElementById("Pros_name"+idsAll).value=val1;
				
						$("#backhidden_pros").fadeOut(200);
						document.getElementById('abc_pros').style.display = "none";
						$("html").removeClass("htmlcss");
					
						}); 
		     
		     $('#mapping_pros').on( 'click', '.firstName_pros', function (e) {
		    		
					var val = $(this).closest('tr').find('.firstName_pros').val();
					var val1 = $(this).closest('tr').find('.firstName1_pros').val();
					var idaAll= $("#idAll").val();	
					idsAll=idaAll;
					 document.getElementById("Pros_number"+idsAll).value=val;
					 document.getElementById("Pros_name"+idsAll).value=val1;
			
					$("#backhidden_pros").fadeOut(200);
					document.getElementById('abc_pros').style.display = "none";
					$("html").removeClass("htmlcss");
					});
	    	 $('#mapping_pros').on( 'click', '.firstName1_pros', function (e) {
					var val = $(this).closest('tr').find('.firstName_pros').val();
					var val1 = $(this).closest('tr').find('.firstName1_pros').val();
					var idaAll= $("#idAll").val();	
					idsAll=idaAll;
					 document.getElementById("Pros_number"+idsAll).value=val;
					 document.getElementById("Pros_name"+idsAll).value=val1;
			
					$("#backhidden_pros").fadeOut(200);
					document.getElementById('abc_pros').style.display = "none";
					$("html").removeClass("htmlcss");
					});
	      

		
		     
		     $('.firstName').click(function(e){
					var val = $(this).closest('tr').find('.firstName').val();
					var val1 = $(this).closest('tr').find('.firstName1').val();
					var idaAll= $("#idAll").val();	
					idsAll=idaAll;
					 document.getElementById("Cust_number"+idsAll).value=val;
					 document.getElementById("Cust_name"+idsAll).value=val1;
			
					$("#backhidden").fadeOut(200);
					document.getElementById('abc').style.display = "none";
					$("html").removeClass("htmlcss");
				
					});
		     $('.firstName1').click(function(e){
						var val = $(this).closest('tr').find('.firstName').val();
						var val1 = $(this).closest('tr').find('.firstName1').val();
						var idaAll= $("#idAll").val();	
						idsAll=idaAll;
						 document.getElementById("Cust_number"+idsAll).value=val;
						 document.getElementById("Cust_name"+idsAll).value=val1;
				
						$("#backhidden").fadeOut(200);
						document.getElementById('abc').style.display = "none";
						$("html").removeClass("htmlcss");
					
						});
		    	 $('#mapping').on( 'click', '.firstName', function (e) {
	
						var val = $(this).closest('tr').find('.firstName').val();
						var val1 = $(this).closest('tr').find('.firstName1').val();
						var idaAll= $("#idAll").val();	
						idsAll=idaAll;
						 document.getElementById("Cust_number"+idsAll).value=val;
						 document.getElementById("Cust_name"+idsAll).value=val1;
				
						$("#backhidden").fadeOut(200);
						document.getElementById('abc').style.display = "none";
						$("html").removeClass("htmlcss");
						});
		    	 $('#mapping').on( 'click', '.firstName1', function (e) {
						var val = $(this).closest('tr').find('.firstName').val();
						var val1 = $(this).closest('tr').find('.firstName1').val();
						var idaAll= $("#idAll").val();	
						idsAll=idaAll;
						 document.getElementById("Cust_number"+idsAll).value=val;
						 document.getElementById("Cust_name"+idsAll).value=val1;
				
						$("#backhidden").fadeOut(200);
						document.getElementById('abc').style.display = "none";
						$("html").removeClass("htmlcss");
						});
		      
	 });


	
	$('#q').click(function(){
		document.getElementById("success").innerHTML = "";
		 document.getElementById("error").innerHTML = "";
		 $("#lov").show();
		$("#save").hide();
		$("#back").show();
		$("#qy").show();
		$("#n").hide();
		$("#q").hide();
		$("#id_cust_pros").hide();
		
		$('#inputgroupid').attr('readonly', true);
		$('#record_stat').attr('readonly', true);
	
		
		
		});
});

	 
$(function() {
	 $('#back').click(function(){
  		 window.location="GroupCreation";
	  	 });
	$(".delete-row").click(function(){
    	 del = "";
        $("table tbody").find('input[name="ipaddr"]').each(function(){

        	if($(this).is(":checked")){
        		var a= document.getElementById("idsAll").value;
        		var b=a-1;
        		 document.getElementById("idsAll").value=b;
        	
                $(this).parents("tr").remove();
                del = "del1";
            }
        });
        $("table tbody").find('input[name="ipaddr_pros"]').each(function(){

        	if($(this).is(":checked")){
        		var a= document.getElementById("idsAll").value;
        		var b=a-1;
        		 document.getElementById("idsAll").value=b;
        	
                $(this).parents("tr").remove();
                del = "del1";
            }
        });
        if(del == "")
		{
		
		alert("Select the row to delete");
		} 
        document.getElementById("sAll").checked = false;
        document.getElementById("sAll_pros").checked = false;
    });
	   
	   
   

   
    $('.GroupName1').click(function(e){
			var val = $(this).closest('tr').find('.GroupName1').val();
			 document.getElementById("inputgroupid").value=val;
			
			$("#backhidden1").fadeOut(200);
			document.getElementById('abc1').style.display = "none";
			$("html").removeClass("htmlcss");
			});
 
});




</script>
<script type="text/javascript">
function mySave1()
{
	document.getElementById("record_stat").disabled = false;
	 document.getElementById("inputgroupid").disabled = false;		
 return true;
}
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

function myFunction()
{ 
	
	
	var gid = document.getElementById("inputgroupid").value;
    if (gid!='') {
 $.post('Groupid.web', {
 		    	gid : gid
					}, function(response) {
 		    	if(response!=0){
 		   	window.location="GroupDetailsFecth?id="+response;
 		   $("#loaderHidden").fadeTo(200, 1); 
			document.getElementById('loader').style.display = "block";
			  $("html").addClass("htmlcss");
 		   return true;
 		    	}else{
 		    		alert("Failed to fetch");
 		    		return false;
 		    	}
});
 } 
     else
    	{
    	
    	alert("Group name is mandatory");
    	return false;
    	} 
	}
/* function mySave()
{
	
	var newrow = document.getElementById("newrow").value;
	var gid = document.getElementById("inputgroupid").value;
	
	var availgroup = document.getElementById("availgroup").value;
	
	if(gid == "")
		{
		alert("Group name is mandatory");
		return false;
		}
	else if(availgroup === gid)
		{
		document.getElementById("error").innerHTML = "Group already exists";
		return false;
	}
	else
		{
		$("#loaderHidden").fadeTo(200, 1); 
		document.getElementById('loader').style.display = "block";
		  $("html").addClass("htmlcss");
		return true;
		}
	} */
function GetId(obj)
{
	
	document.getElementById("idAll").value=obj;
	 $("#backhidden").fadeTo(200, 1); 
	document.getElementById('abc').style.display = "block";
	$("html").addClass("htmlcss");
	return true;
    
}

function GetId_pros(obj)
{
//	alert("GetId_pros---");
	document.getElementById("idAll").value=obj;
	 $("#backhidden_pros").fadeTo(200, 1); 
	document.getElementById('abc_pros').style.display = "block";
	//alert("GetId_pros---");
	$("html").addClass("htmlcss");
	return true;
    
}
function div_close()
{
	// document.getElementById('load').style.display ="block";
	   document.getElementById('ajax').style.display ="none";
	   document.getElementById('ajaxerror').style.display ="none";
	   document.getElementById("Src_Cust_Num").value ="";
	    document.getElementById("Src_Brn_Code").value ="";
		$("#backhidden").fadeOut(200);
		document.getElementById('abc').style.display = "none";
		$("html").removeClass("htmlcss");
		return true;
}

/*prospects related  */
function div_close_pros()
{
	   //document.getElementById('load').style.display ="block";
	   document.getElementById('ajax').style.display ="none";
	   document.getElementById('ajaxerror_pros').style.display ="none";
	   document.getElementById("Src_Cust_Num").value ="";
	    document.getElementById("Src_Brn_Code").value ="";
		$("#backhidden_pros").fadeOut(200);
		document.getElementById('abc_pros').style.display = "none";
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
      
        <div class="graphs">
   <!--main page code starts here -->


  <div class="container-fluid">
		<form  method="post" action="GroupCreation" class="form-horizontal" >
		  <nav class="navbar-static-top screenhead"  >
     <br>
 <h3 style="background-color:#2B5979;padding-left:0px;color:#ffffff">&nbsp;Group Details</h3>
 
         	    <input type="hidden" class="form-control" id="view" value="${view1}" name="view">
	     <input type="hidden" class="form-control" id="create" value="${create}" name="create">
	      <input type="hidden" class="form-control" id="update" value="${update}" name="update">
	        <input type="hidden" class="form-control" id="copy_val" value="${copy}" name="copy_val">
	   <input type="hidden" class="form-control" id="del" value="${del}" name="del">
	   <input type="hidden" class="form-control" id="auth_val" value="${auth}" name="auth_val">
<input type="hidden" class="form-control"  name="list6"  id="list6"  value="${list6}">
    <input type="hidden" class="form-control"  name="size"  id="size"  value="${size}">
     <input type="hidden" class="form-control"  name="modify1"  id="modify1">

 <div class="row">
		<div class="btn-group col-sm-12">
     <button type="button"  id="back"   name="action" class="btn btn-primary"  value = "Back" >Cancel</button>
   <button type="button"  id="n"  name="action" value="new" class="btn btn-primary" >New</button>
 <button type="button"  id="q"  name="action" class="btn btn-primary" value="EnterQuery" style="margin-left:5px;">Enter Query</button>
 <input type="submit"  id="S"    name="action" class="btn btn-primary" value="Save" style="margin-left:5px;" />
   <input type="button"  id="qy"  onclick="return myFunction();"  name="action" class="btn btn-primary" value="Execute Query" style="margin-left:5px;"/>
<label style="color:green;padding-top:7px;font-size:16px;" id="success" class="control-label">&nbsp;${success}</label>
<label style="color:red;padding-top:7px;font-size:16px;" class="control-label" id = "error">&nbsp;${error}</label>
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
						<div class="row form-group">
						
                      <label class="control-label col-sm-2 col-xs-12" >Group Name<label style="color: red;padding-left:10px;">*</label></label>
                        <div class="col-sm-3 col-xs-10 " >  
                         	 
		                 <input type="text" class="form-control" id="inputgroupid" name="groupid"  value="${groupid}" required onkeyup="this.value = this.value.toUpperCase();" onkeypress="return AvoidSpace(event);">
	              
	               </div>
	       <!--         -->
	             <div class="col-sm-1 col-xs-2  LoVicon" style="margin-left:-25px;" >  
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

	           <br>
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

    	 <table id="dynamic"  width="100%"  class=" table table-bordered col-md-12"  cellspacing="0" border=2>
    	 <thead>
      <tr style="background-color: #2B5979; color: #ffffff;text-align: center;" >
            <th style="width:10%;"><input type="checkbox" id ="sAll" onchange="checkAll(this)" name="chk[]"/></th>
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
            <th style="width:10%;"><input type="checkbox" id ="sAll_pros" onchange="checkAll(this)" name="chk_pros[]"/></th>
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
<div><div style="background-color:#2B5979;"> <button type="button"  id="close" onclick="div_close()"  name="action" class="btn btn-primary"  value="close" style="background-color:black;float:right;border-radius:0px;"><i class="fa fa-times" ></i></button> </div></div>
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
	<%-- <div id="load" style="background-color:white;" >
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
			</div> --%>
		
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
						  <th width="25%" style="padding:5px;"><font color='white'>Prospect NO</font></th>
						  <th  width="75%" style="padding:5px;"><font color='white'>Prospect Name</font></th>
						    </tr>
						    </thead>
						    </table>
	<div class="inner_table" style="background-color:white;">
	<%-- <div id="load_pros" style="background-color:white;" >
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
			</div> --%>
		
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
  
  
  <!-- groupnames -->
   <div id = "backhidden1">
   
  <div id="abc1" >
  <div style="background-color:white;">
  <button type="button"  id="close1" onclick="div_close1()"  name="action" class="btn btn-primary"  value="close" style="background-color:#2B5979;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button>
<div class="wrap1">
    <table class="head1" class=" table table-bordered table-responsive" cellspacing="0" border=2>
						
						
					  <tr>
						  <th style="text-align:center;background-color:#2B5979;color:#ffffff;padding:5px;">Group Names</th>
					
						    </tr>
					</table>
        <div class="inner_table1">		 
			
 <table>
   <c:choose>
 <c:when test="${not empty Group}"> 
					 	 <c:forEach var="screen" items="${Group}">
       
						    <tr >
						   <td style="text-align:center;">
        <input type='text' class='GroupName1' value="${screen}" id="GroupName1" style="padding-left:5px;width:100%;" readonly/>   
          
          </td>		  
				</tr>
					
					</c:forEach>
			</c:when>
			</c:choose>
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
		    			//$("a.GroupSummary").addClass('active'); 
	});
	</script>
	
	
</body>
</html>
   	