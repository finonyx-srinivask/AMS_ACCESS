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
	
	<style>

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

	  $(window).keydown(function(event){
	    if(event.keyCode == 13) {
	      event.preventDefault();
	      return false;
	    }
	  });
	});



$(document).ready(function() {

	$("#Ok").click(function(){

		document.getElementById("multi_del").required=true;
		/* var accountno = document.getElementById("Account_Number").value; */
	   	var id_delete=$("#multi_del").val();

	    if(id_delete!=''){

	   		window.location="GroupDeleteFetch?id="+id_delete;
	    }
	    else{
	    	alert("Select the Version and Mod for deletion");
	    	return false;
	    }

	});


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

	$('<option>').val("").text("Select").appendTo(select);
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
		    	 //  document.getElementById('load').style.display ="none";
		    	   document.getElementById('ajax').style.display ="block";
		    	   document.getElementById('ajaxerror').style.display ="none";

		    	   if(data.CUSTOMER_FULL_NAME != undefined)
	    		   {
				 var new_row =
					"<tr><td style='width:25%;'><input class='firstName'  name='firstName' type='number'  value='"+data.CUSTOMER_NUMBER+"' id='firstName' style='padding-left:5px;width:100%;' readonly></td><td style='width:75%;'><input name='firstName1' type='text' value='"+data.CUSTOMER_FULL_NAME+"'  id='firstName1' class='firstName1' style='padding-left:5px;width:100%;' readonly /></td></tr>";
	    		   }
		    	   else
		    		   {
		    		   var new_row =
							"<tr><td style='width:25%;'><input class='firstName'  name='firstName' type='number'  value='"+data.CUSTOMER_NUMBER+"' id='firstName' style='padding-left:5px;width:100%;' readonly></td><td style='width:75%;'><input name='firstName1' type='text' value=''  id='firstName1' class='firstName1' style='padding-left:5px;width:100%;' readonly /></td></tr>";
		    		   }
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
	    		   document.getElementById('mapped_pros').value ="No data available";
	    		  // document.getElementById('load_pros').style.display ="none";
		    	   document.getElementById('ajax_pros').style.display ="none";
		    	   document.getElementById('ajaxerror_pros').style.display ="block";
	    	   }

		       response.forEach(function(data) {
		    	  // document.getElementById('load_pros').style.display ="none";
		    	   document.getElementById('ajax_pros').style.display ="block";
		    	   document.getElementById('ajaxerror_pros').style.display ="none";
		    	   if(data.NAME != undefined)
	    		   {
				 var new_row =
					"<tr><td style='width:25%;'><input class='firstName_pros'  name='firstName_pros' type='text'  value='"+data.CUSTNO+"' id='firstName_pros' style='padding-left:5px;width:100%;' readonly></td><td style='width:75%;'><input name='firstName1_pros' type='text' value='"+data.NAME+"'  id='firstName1_pros' class='firstName1_pros' style='padding-left:5px;width:100%;' readonly /></td></tr>";
	    		   }else
	    			   {
	    			   var new_row =
	   					"<tr><td style='width:25%;'><input class='firstName_pros'  name='firstName_pros' type='text'  value='"+data.CUSTNO+"' id='firstName_pros' style='padding-left:5px;width:100%;' readonly></td><td style='width:75%;'><input name='firstName1_pros' type='text' value=''  id='firstName1_pros' class='firstName1_pros' style='padding-left:5px;width:100%;' readonly /></td></tr>";
	    			   }
					$("#mapping_pros").append(new_row);

		    	   });
		       });

	 });
});
$(document).ready(function(){
	document.getElementById('ajaxerror').style.display ="none";
	document.getElementById('ajaxerror_pros').style.display ="none";
	   var p=document.getElementById("copy_val").value;
	   var p1=document.getElementById("auth_val").value;
	   var p2=document.getElementById("del").value;
	   var p3=document.getElementById("update").value;
	   var p5=document.getElementById("previous_c").value;
	   var p6=document.getElementById("next_c").value;
	   var p7=document.getElementById("latest_c").value;
	   var p8=document.getElementById("initial_c").value;
	   var p9=document.getElementById("id").value;
	   var bshow = document.getElementById("bshow").value;
		 if(p == 1)
			 {
			 $("#copy").show();
			 }
		 else
		 {
		 $("#copy").hide();
		 }

		 if(p1==1)
			 {
			 $("#authorize").show();
			 }
		 else
			 {
			 $("#authorize").hide();
			 }

		 if(p2==1)
		 {
		 $("#delete1").show();
		 }
	 else
		 {
		 $("#delete1").hide();
		 }

		if(p3==1)
		 {
		 $("#modify").show();
		 }
	 else
		 {
		 $("#modify").hide();
		 }

			$('#previous').click(function(){

				 if(bshow=="backvalue"){
					 window.location="GroupDetailsFecth?id="+p5+"~0";
				 }
				 else{
					 window.location="GroupDetailsFecth?id="+p5;
				 }
			 });
			 $('#next').click(function(){
				 if(bshow=="backvalue"){
					 window.location="GroupDetailsFecth?id="+p6+"~0";
				 }
				 else{
					 window.location="GroupDetailsFecth?id="+p6;
				 }


			 });
			 $('#Last').click(function(){
				 if(bshow=="backvalue"){
					 window.location="GroupDetailsFecth?id="+p7+"~0";
				 }
				 else{
						window.location="GroupDetailsFecth?id="+p7;
				 }


			 });
			 $('#First').click(function(){
				 if(bshow=="backvalue"){
					 window.location="GroupDetailsFecth?id="+p8+"~0";
				 }
				 else{
				window.location="GroupDetailsFecth?id="+p8;
				 }
			 });
 	 var return_back=document.getElementById("Fetch").value;
	 var comp_val="Fetch";

	 if(return_back == comp_val){

		 	    	if(return_back == "Fetch")
	    		{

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
	    		$("#save").hide();
	    		 $("#S").hide();
	        	 $("#back").show();
		     	 $("#form4").show();
	    		document.getElementById("inputgroupid").disabled = true;
	    		document.getElementById("record_stat").disabled = true;
	    		}

	    	document.getElementById('lov').style.display = "none";
	    	document.getElementById("newrow").disabled = true;
			document.getElementById("deleterow").disabled = true;
	    	  var size=document.getElementById("size").value;
			   var map=document.getElementById("list6").value;
			   if(map=="")
				   {

				 //alert("map null");
				   document.getElementById('cust').style.display ="none";
					 document.getElementById('pros').style.display ="block";
				   }
			   else
				   {


			 var ib=[];

			   ib = map.split("  ");

			  // alert("cust else loop"+ib.length);
			   var  idsAll_int=1;
				 for(y = 0; y <ib.length; y=y+2)
					 {
				     var idsAll=0;
				 idsAll=idsAll_int;
		//alert("idsAll---"+idsAll);


				if(ib[y+1] == 'null')
					{

					var new_row="<tr><td style='width:10%;text-align:center;'><div class=''><div class='col-sm-12' style='padding-top:7px;'><input name='ipaddr' type='checkbox' value='checkbox'  id='chk"+idsAll+"' /></div></div></td><td ><div class='row form-group'><div class='col-sm-11 col-xs-10'><input name='Cust_number' class = 'InnerTable form-control' type='text' id='Cust_number"+idsAll+"'  value='"+ib[y]+"' name='"+"Trans_code_name"+"' required readonly/></div><div class='col-sm-1 col-xs-2 LoVicon' style='margin-left:-20px;'><a style='display:inline-block;padding-top:2px;' class='lov_Data_OFS' ><img src='images/Lov.gif' width='22px' id="+idsAll+" onclick='GetId(this.id);'></img></a></div</div></td><td ><div class='row form-group'><div class='col-sm-12'><input name='Cust_name' class = 'InnerTable form-control' type='text' value='' id='Cust_name"+idsAll+"'   required readonly/></div</div></td></tr>";
					}
				 else
					 {
					 var new_row="<tr><td style='width:10%;text-align:center;'><div class=''><div class='col-sm-12' style='padding-top:7px;'><input name='ipaddr' type='checkbox' value='checkbox'  id='chk"+idsAll+"' /></div></div></td><td ><div class='row form-group'><div class='col-sm-11 col-xs-10'><input name='Cust_number' class = 'InnerTable form-control' type='text' id='Cust_number"+idsAll+"'  value='"+ib[y]+"' name='"+"Trans_code_name"+"' required readonly/></div><div class='col-sm-1 col-xs-2 LoVicon' style='margin-left:-20px;'><a style='display:inline-block;padding-top:2px;' class='lov_Data_OFS' ><img src='images/Lov.gif' width='22px' id="+idsAll+" onclick='GetId(this.id);'></img></a></div</div></td><td ><div class='row form-group'><div class='col-sm-12'><input name='Cust_name' class = 'InnerTable form-control' type='text' value='"+ib[y+1]+"' id='Cust_name"+idsAll+"'   required readonly/></div</div></td></tr>";

					 }
				 $("#dynamic ").append(new_row);

				 var lo = "#"+idsAll;
				 $(lo).hide();
				 document.getElementById("chk"+idsAll).disabled = true;
					 document.getElementById(idsAll).disabled= true;
			      	idsAll_int++;

					 }
				   }


			   /*prospects related coding  */

			   var size=document.getElementById("sizep").value;
			   var map1=document.getElementById("list7").value;
			   document.getElementById("sAll").disabled = true;
			   document.getElementById("sAll_pros").disabled = true;

			   if(map1=="")
			   {
				  // alert("map1 null");
				   document.getElementById('cust').style.display ="block";
					 document.getElementById('pros').style.display ="none";
			   }
		   else
			   {
		 var ib=[];

		   ib = map1.split("  ");

	//alert("else loop"+ib.length);
		   var  idsAll_int=1;
			 for(y = 0; y <ib.length; y=y+2)
				 {
			     var idsAll=0;
			 idsAll=idsAll_int;

			 if(ib[y+1] == 'null')
				{
				 var new_row="<tr><td style='width:10%;text-align:center;'><div class=''><div class='col-sm-12' style='padding-top:7px;'><input name='ipaddr' type='checkbox' value='checkbox'  id='chk"+idsAll+"' /></div></div></td><td ><div class='row form-group'><div class='col-sm-11 col-xs-10'><input name='Pros_number' class = 'InnerTable_pros form-control' type='text' id='Pros_number"+idsAll+"'  value='"+ib[y]+"' name='"+"Trans_code_name"+"' required readonly/></div><div class='col-sm-1 col-xs-2 LoVicon' style='margin-left:-20px;'><a style='display:inline-block;padding-top:2px;' class='lov_Data_OFS' ><img src='images/Lov.gif' width='22px' id="+idsAll+" onclick='GetId_pros(this.id);'></img></a></div</div></td><td ><div class='row form-group'><div class='col-sm-12'><input name='Pros_name' class = 'InnerTable_pros form-control' type='text' value='' id='Pros_name"+idsAll+"'   required readonly/></div</div></td></tr>";
				 }else
					{
					 var new_row="<tr><td style='width:10%;text-align:center;'><div class=''><div class='col-sm-12' style='padding-top:7px;'><input name='ipaddr' type='checkbox' value='checkbox'  id='chk"+idsAll+"' /></div></div></td><td ><div class='row form-group'><div class='col-sm-11 col-xs-10'><input name='Pros_number' class = 'InnerTable_pros form-control' type='text' id='Pros_number"+idsAll+"'  value='"+ib[y]+"' name='"+"Trans_code_name"+"' required readonly/></div><div class='col-sm-1 col-xs-2 LoVicon' style='margin-left:-20px;'><a style='display:inline-block;padding-top:2px;' class='lov_Data_OFS' ><img src='images/Lov.gif' width='22px' id="+idsAll+" onclick='GetId_pros(this.id);'></img></a></div</div></td><td ><div class='row form-group'><div class='col-sm-12'><input name='Pros_name' class = 'InnerTable_pros form-control' type='text' value='"+ib[y+1]+"' id='Pros_name"+idsAll+"'   required readonly/></div</div></td></tr>";

					}
			 $("#prospects ").append(new_row);
			 var l = "#"+idsAll;
			 $(l).hide();
			 document.getElementById("chk"+idsAll).disabled = true;
				 document.getElementById(idsAll).disabled= true;
		      	idsAll_int++;

				 }
			   }

				 $('#modify').click(function(){

					 document.getElementById("success").innerHTML = "";
					 document.getElementById("error").innerHTML = "";
						$("#save").show();
						$("#back").show();
						$("#back1").hide();
						 $("#qy").hide();
						$("#n").hide();
						$("#q").hide();
						$("#S").hide();
						$("#copy").hide();
						$("#modify").hide();
						$("#authorize").hide();
						$("#delete1").hide();
						$("#delete2").hide();

						document.getElementById('cust_pros').disabled=true;

						  document.getElementById("newrow").disabled=false;
							document.getElementById("deleterow").disabled=false;
							document.getElementById("record_stat").disabled = false;
							document.getElementById("sAll").disabled = false;
							document.getElementById("sAll_pros").disabled = false;
						  var map=document.getElementById("list6").value;

						  if(map=="")
						   {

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
									 var lo = "#"+idsAll;
									 $(lo).show();

									 document.getElementById(idsAll).disabled=false;
									 document.getElementById("chk"+idsAll).disabled = false;
							      	idsAll_int++;
									 }
							  }



						   /*prospects related coding  */

						   var size=document.getElementById("sizep").value;
						   var map1=document.getElementById("list7").value;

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

					   var  idsAll_int=1;
					  // alert("else loop"+ib.length);
						 for(y = 0; y <ib.length; y=y+2)
							 {
						     var idsAll=0;
						 idsAll=idsAll_int;

						 var l = "#"+idsAll;
						 $(l).show();

						 document.getElementById(idsAll).disabled=false;
						 document.getElementById("chk"+idsAll).disabled = false;
					      	idsAll_int++;

							 }
						   }

								 document.getElementById("modify1").value = "Modify";
								 var size=document.getElementById("size").value;
								var size1=parseInt(size) + 1;

								var sizp=document.getElementById("sizep").value;
								//alert("==sizp"+sizp);
								var size2=parseInt(sizep) + 1;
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
												   var new_row="<tr><td style='width:10%;text-align:center;'><div class=''><div class='col-sm-12' style='padding-top:7px;'><input name='ipaddr' type='checkbox' value='checkbox'  id='chk' /></div</div></td><td ><div class='row form-group'><div class='col-sm-11 col-xs-10'><input name='Cust_number' class = 'InnerTable form-control' type='text' id='Cust_number"+idsAll+"'  value='' name='"+"Trans_code_name"+"' required readonly/></div><div class='col-sm-1 col-xs-2 LoVicon' style='margin-left:-20px;'><a style='display:inline-block;padding-top:2px;' class='lov_Data_OFS' ><img src='images/Lov.gif' width='22px'  id="+idsAll+" onclick='GetId(this.id);' class='Lov'></img></a></div></div></td><td><div class='row form-group'><div class='col-sm-12'><input name='Cust_name' class = 'InnerTable form-control' type='text' value='' id='Cust_name"+idsAll+"' readonly  required/></div></div></td></tr>";
											     	$("#dynamic").append(new_row);
											      	idsAll_int++;
											  }
											  else{
												  document.getElementById('cust').style.display ="none";
												  document.getElementById('pros').style.display ="block";
											//  alert("else loop on add row");
												   var new_row="<tr><td style='width:10%;text-align:center;'><div class=''><div class='col-sm-12' style='padding-top:7px;'><input name='ipaddr_pros' type='checkbox' value='checkbox'  id='chk' /></div</div></td><td ><div class='row form-group'><div class='col-sm-11 col-xs-10'><input name='Pros_number' class = 'InnerTable_pros form-control' type='text' id='Pros_number"+idsAll+"'  value='' name='"+"Trans_code_name"+"' required readonly/></div><div class='col-sm-1 col-xs-2 LoVicon' style='margin-left:-20px;'><a style='display:inline-block;padding-top:2px;' class='lov_Data_OFS' ><img src='images/Lov.gif' width='22px'  id="+idsAll+" onclick='GetId_pros(this.id);' class='Lov'></img></a></div></div></td><td><div class='row form-group'><div class='col-sm-12'><input name='Pros_name' class = 'InnerTable_pros form-control' type='text' value='' id='Pros_name"+idsAll+"' readonly  required/></div></div></td></tr>";
											     	$("#prospects").append(new_row);
											      	idsAll_int++;
											  }
										   }
									     });

								     $('.firstName').click(function(e){
											var val = $(this).closest('tr').find('.firstName').val();
											var val1 = $(this).closest('tr').find('.firstName1').val();
											var idaAll= $("#idAll").val();
											idsAll=idaAll;
											 document.getElementById("Cust_number"+idsAll).value=val;
											 document.getElementById("Cust_name"+idsAll).value=val1;

											 document.getElementById("Cust_number"+idsAll).style.color = "black";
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

												 document.getElementById("Cust_number"+idsAll).style.color = "black";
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

												 document.getElementById("Cust_number"+idsAll).style.color = "black";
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

													 document.getElementById("Cust_number"+idsAll).style.color = "black";
													$("#backhidden").fadeOut(200);
													document.getElementById('abc').style.display = "none";
													$("html").removeClass("htmlcss");
													});


								     /*-----prospects related-------  */

								     $('.firstName_pros').click(function(e){
											var val = $(this).closest('tr').find('.firstName_pros').val();
											var val1 = $(this).closest('tr').find('.firstName1_pros').val();
											var idaAll= $("#idAll").val();
											idsAll=idaAll;
											 document.getElementById("Pros_number"+idsAll).value=val;
											 document.getElementById("Pros_name"+idsAll).value=val1;

											 document.getElementById("Pros_number"+idsAll).style.color = "black";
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

												 document.getElementById("Pros_number"+idsAll).style.color = "black";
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

											 document.getElementById("Pros_number"+idsAll).style.color = "black";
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

											 document.getElementById("Pros_number"+idsAll).style.color = "black";
											$("#backhidden_pros").fadeOut(200);
											document.getElementById('abc_pros').style.display = "none";
											$("html").removeClass("htmlcss");
											});



				  });
				 $("#save").click(function(){


					 document.getElementById("cust_pros").required = true;
					 var map=document.getElementById("list6").value;

					 var c=document.getElementById("cust_pros").value;

					 same_values="";
					var empty_value = "";
					/* alert("onclick--");
					alert("1-----"+$('.InnerTable').length );
					alert("2------"+$('.InnerTable_pros').length ); */

					if(c!="C"){
						 var check_all_textbox = 0;
				    	 var i=0;
				    	 var take =[];
				    	 var j=0;

			 $('.InnerTable_pros').each(function(){

				// alert(check_all_textbox);
			 for(;i==check_all_textbox;i=i+2,j++)
			 {
				 for(var k=j;k>=0;--k)
					 {
					 	if(take[k]==$(this).val())
					 	{
						 		same_values="exit";
								document.getElementById("Pros_number"+[j+1]).style.color = "red";
								break;
						 }
						 else
						 		document.getElementById("Pros_number"+[j+1]).style.color = "black";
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
						// alert(check_all_textbox);
					 for(;i==check_all_textbox;i=i+2,j++)
					 {
						 for(var k=j;k>=0;--k)
							 {
							 	if(take[k]==$(this).val())
							 	{
						 			same_values="exit";
						 			document.getElementById("Cust_number"+[j+1]).style.color = "red";
						 			break;
						 		}
						 	else
						 		document.getElementById("Cust_number"+[j+1]).style.color = "black";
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
			    		 document.getElementById("inputgroupid").disabled = true;
					 	return false;
					 }
			    	 else if(empty_value === "empty")
					 {  document.getElementById("inputgroupid").disabled = true;
			    		alert("Add row");
					 	return false;
					 }

				 });
				 $('#copy').click(function(){

					 document.getElementById("success").innerHTML = "";
					 document.getElementById("error").innerHTML = "";

					 $("#back1").hide();
					 $("#form4").hide();
					 $("#form5").hide();
						$("#save").hide();
						$("#back").show();
						 $("#qy").hide();
						$("#n").hide();
						$("#q").hide();
						$("#S").show();
						$("#copy").hide();
						$("#modify").hide();
						$("#authorize").hide();
						$("#delete1").hide();
						$("#delete2").hide();

						document.getElementById('cust_pros').disabled=false;

						document.getElementById("newrow").disabled=false;
						document.getElementById("deleterow").disabled=false;
						 document.getElementById("inputgroupid").disabled = false;
						 document.getElementById("inputgroupid").value = "";
						 document.getElementById("record_stat").disabled = false;
						 document.getElementById("sAll").disabled = false;
						 document.getElementById("sAll_pros").disabled = false;

						 $("#record_stat option[value='C']").remove();
							 $('#record_stat').attr('readonly', true);
								  var map=document.getElementById("list6").value;
								  var map1=document.getElementById("list7").value;

								  if(map!=""){
									 var ib=[];

									   ib = map.split("  ");


									   var  idsAll_int=1;
										 for(y = 0; y <ib.length; y=y+2)
											 {
											 var idsAll=0;
											 idsAll=idsAll_int;

											 var lo = "#"+idsAll;
											 $(lo).show();
												document.getElementById(idsAll).disabled=false;
												document.getElementById("chk"+idsAll).disabled = false;
									      	idsAll_int++;
											 }
				 }
										 /* Prospects related------ */
										 else{
									 var ib=[];

									   ib = map1.split("  ");


									   var  idsAll_int=1;
										 for(y = 0; y <ib.length; y=y+2)
											 {
											 var idsAll=0;
											 idsAll=idsAll_int;
											 var l = "#"+idsAll;
											 $(l).show();
												document.getElementById(idsAll).disabled=false;
												document.getElementById("chk"+idsAll).disabled = false;
									      	idsAll_int++;
											 }
										 }

										 /* document.getElementById('chk').disabled=true; */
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
				   var new_row="<tr><td style='width:10%;text-align:center;'><div class=''><div class='col-sm-12' style='padding-top:7px;'><input name='ipaddr' type='checkbox' value='checkbox'  id='chk' /></div</div></td><td ><div class='row form-group'><div class='col-sm-11 col-xs-10'><input name='Cust_number' class = 'InnerTable form-control' type='text' id='Cust_number"+idsAll+"'  value='' name='"+"Trans_code_name"+"' required readonly/></div><div class='col-sm-1 col-xs-2 LoVicon' style='margin-left:-20px;'><a style='display:inline-block;padding-top:2px;' class='lov_Data_OFS' ><img src='images/Lov.gif' width='22px'  id="+idsAll+" onclick='GetId(this.id);' class='Lov'></img></a></div></div></td><td><div class='row form-group'><div class='col-sm-12'><input name='Cust_name' class = 'InnerTable form-control' type='text' value='' id='Cust_name"+idsAll+"' readonly  required/></div></div></td></tr>";
			     	$("#dynamic").append(new_row);
			      	idsAll_int++;
			  }
			  else{
				  document.getElementById('cust').style.display ="none";
				  document.getElementById('pros').style.display ="block";
			//  alert("else loop on add row");
				   var new_row="<tr><td style='width:10%;text-align:center;'><div class=''><div class='col-sm-12' style='padding-top:7px;'><input name='ipaddr_pros' type='checkbox' value='checkbox'  id='chk' /></div</div></td><td ><div class='row form-group'><div class='col-sm-11 col-xs-10'><input name='Pros_number' class = 'InnerTable_pros form-control' type='text' id='Pros_number"+idsAll+"'  value='' name='"+"Trans_code_name"+"' required readonly/></div><div class='col-sm-1 col-xs-2 LoVicon' style='margin-left:-20px;'><a style='display:inline-block;padding-top:2px;' class='lov_Data_OFS' ><img src='images/Lov.gif' width='22px'  id="+idsAll+" onclick='GetId_pros(this.id);' class='Lov'></img></a></div></div></td><td><div class='row form-group'><div class='col-sm-12'><input name='Pros_name' class = 'InnerTable_pros form-control' type='text' value='' id='Pros_name"+idsAll+"' readonly  required/></div></div></td></tr>";
			     	$("#prospects").append(new_row);
			      	idsAll_int++;
			  }
		   }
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


										     /*-----prospects related-------  */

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
							  });

				$('#delete1').click(function(){

						 var groupname = document.getElementById("inputgroupid").value;
					    /* var gid = document.getElementById("inputgroupid").value;
					    document.getElementById("gid").value = gid; */
					    /* alert(groupname); */
							$.post('multigrp_del', {
								groupname:groupname
								}, function(response) {
								var select = $('#multi_del');
								select.find('option').remove();
								$('<option>').val("").text("Select").appendTo(select);
								$.each(response, function(index, value) {
									$('<option>').val(value.ids).text(value.version).appendTo(select);

								});
								});

						});
				$('#authorize').click(function(){
					$("#save").hide();
					$("#back").show();
					 $("#qy").hide();
					$("#n").hide();
					$("#q").hide();
					$("#S").hide();
					$("#copy").hide();
					$("#modify").hide();
					$("#authorize").hide();
					$("#delete1").hide();
					$("#delete2").hide();
					$("#l_view").hide();
				 document.getElementById("inputgroupid").disabled = false;
					document.getElementById("record_stat").disabled = false;

					});



				   if(bshow=="backvalue"){
						 $("#back1").show();
						  $("#back").hide();
					    }
				   else{
					   $("#back1").hide();
				   }

	 }

	 else{

		 $("#lov").hide();
		 $("#save").hide();
		 $("#S").hide();
		 $("#back").hide();
		 $("#copy").hide();
		 $("#delete1").hide();
		$("#form4").hide();
		 $("#modify").hide();
		$("#authorize").hide();
		document.getElementById("inputgroupid").disabled = true;
		document.getElementById("record_stat").disabled = true;
		document.getElementById("newrow").disabled = true;
		document.getElementById("deleterow").disabled = true;
		document.getElementById("sAll").disabled = true;
		document.getElementById('ajaxerror').style.display ="none";
		document.getElementById('ajaxerror_pros').style.display ="none";
		document.getElementById('ajax').style.display ="none";
	 }
	 $("#S").click(function(){

		 document.getElementById("success").innerHTML = "";
		  document.getElementById("error").innerHTML = "";
		var newrow = document.getElementById("newrow").value;
		var gid = document.getElementById("inputgroupid").value;
		var availgroup = document.getElementById("availgroup").value;

		if(gid!="")
			{
		 if(availgroup == gid)
			{
			document.getElementById("error").innerHTML = "Group already exists";
			return false;
		}
			}


		document.getElementById("cust_pros").required = true;

		var c=document.getElementById("cust_pros").value;



		 var same_values="";

			var empty_value = "";
			var empty_value1="";


			if(c=='C'){
    	 var check_all_textbox = 0;
    	 var i=0;
    	 var take =[];
    	 var j=0;

	//	alert("onclick--");
		//alert($('.InnerTable').length );
		//alert($('.InnerTable_pros').length );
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
			else
				{
				var check_all_textbox = 0;
		    	 var i=0;
		    	 var take =[];
		    	 var j=0;

		 $('.InnerTable_pros ').each(function(){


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


		 if(same_values=="exit")
		 {
    		 alert("Duplicate rows cannot be saved");
		 	return false;
		 }
    	 else if(empty_value == "empty")
		 {
    		alert("Add row");
		 	return false;
		 }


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
function div_close4()
{
	$("#backhidden4").fadeOut(200);
	document.getElementById('abcdefg').style.display = "none";
	$("html").removeClass("htmlcss");
	return true;
}
 function div_show() {
 	 $("#backhidden4").fadeTo(200, 1);
	document.getElementById('abcdefg').style.display = "block";
	  $("html").addClass("htmlcss");
	return true;
	}
/* function mySave()
{

	} */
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
	 //document.getElementById('load').style.display ="block";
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
	// document.getElementById('load').style.display ="block";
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
					<li class="sidebar-item active">
						<a  href="#Group" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Group</span>
              </a>
						<ul id="Group" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item active"><a class="sidebar-link" href="GroupCreation">Details</a></li>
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
					<li class="sidebar-item">
						<a href="#Role" data-toggle="collapse" class="sidebar-link collapsed">
                <i class="align-middle mr-2 fas fa-fw fa-sign-in-alt"></i> <span class="align-middle">Role</span>
              </a>
						<ul id="Role" class="sidebar-dropdown list-unstyled collapse " data-parent="#sidebar">
							<li class="sidebar-item"><a class="sidebar-link" href="Roles">Details</a></li>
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
							Group Details
						</h1>
						<nav aria-label="breadcrumb">
							<ol class="breadcrumb">
								<li class="breadcrumb-item"><a href="#">Group</a></li>
								<li class="breadcrumb-item active" aria-current="page">Group Details</li>
							</ol>
						</nav>
					</div>
					<div class="row">
						<div class="col-12 col-xl-12">
							<div class="card">
								<div class="card-header">
									<h5 class="card-title">Group Details</h5>
									
								</div>
								
								<div class="card-body">
								
							<form  method="post" action="GroupCreationFetch" >
								
								<input type="hidden" id="grouptype" name="grouptype" value="${grouptype}">

	      <input type="hidden" class="form-control" id="update" value="${update}" name="update">
	        <input type="hidden" class="form-control" id="copy_val" value="${copy}" name="copy_val">
	   <input type="hidden" class="form-control" id="del" value="${del}" name="del">
	   <input type="hidden" class="form-control" id="auth_val" value="${auth}" name="auth_val">
 <input type="hidden" id="Fetch" value="${Fetch}">
<input type="hidden" id="Fetch2" value="${Fetch2}">
<input type="hidden" class="form-control"  name="list6"  id="list6"  value="${list6}">
<input type="hidden" class="form-control"  name="list7"  id="list7"  value="${list7}">
    <input type="hidden" class="form-control"  name="size"  id="size"  value="${size}">
     <input type="hidden" class="form-control"  name="sizep"  id="sizep"  value="${sizep}">
     <input type="hidden" class="form-control"  name="modify1"  id="modify1">
<input type="hidden" id="Fetch4" value="${Fetch4}">
<input type="hidden" id="Fetch5" value="${Fetch5}">
        <input type="hidden" class="form-control" id="previous_c" value="${previous}" name="previous_c">
	  <input type="hidden" class="form-control" id="next_c" value="${next}" name="next_c">
	   <input type="hidden" class="form-control" id="latest_c" value="${latest_id}" name="previous_c">
	  <input type="hidden" class="form-control" id="initial_c" value="${initial_id}" name="next_c">
	  <input type="hidden" class="form-control" id="searched_id" value="${searched_id}" name="searched_id">
	  <input type="hidden" class="form-control" id="bshow" value="${bshow}" name="bshow">
	  <input type="hidden" id="id" name="id" value="${id}">
	   <input type="hidden" id="vmno" name="vmno" value="${vmno}">
	   <input type="hidden" id="onceauthm" name="onceauthm" value="${onceauthm}">
	   <input type="hidden" id="authstatm" name="authstatm" value="${authstatm}">
	   <input type="hidden" id="groupidm" name="groupidm" value="${groupid}">

								
								 <div class="row">
					
								 <button type="button"  id="back"   name="action" class="btn btn-primary"  value = "Back" style="margin-left:10px;">Cancel</button>
     <button type="button"  id="back1"   name="back1"  onclick="location.href='GroupSummary'" class="btn btn-primary" style="margin-left:10px;">Back</button>
    <input type="submit"  id="S"   onclick="return mySave();" name="action" class="btn btn-primary" value="Save" style="margin-left:10px;" />
   <button type="submit"  id="save"  onclick="return mySave1();"  name="action" class="btn btn-primary"  value="modify"  style="margin-left:10px;">Save</button>
   <button type="button"  id="copy"   name="action" class="btn btn-primary"   style="margin-left:10px;">Copy</button>
  <button type="button"  id="modify" name="action" class="btn btn-primary"  style="margin-left:10px;">Modify</button>
   <input type="submit"  id="authorize"  name="action" class="btn btn-primary" value="Authorize" style="margin-left:10px;"/>
   <button type="button"  id="delete1" onclick="div_show()"  name="action" class="btn btn-primary"  value="delete" style="margin-left:10px;">Delete</button>
<label style="color:green;padding-top:7px;" id="success" class="control-label">&nbsp;${success}</label>
<label style="color:red;padding-top:7px;" id="error" class="control-label">&nbsp;${error}</label>

 </div>
						
									 		<br>
									<div class="row">
									<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Group Name</label><label style="color: red;padding-left:10px;">*</label>
											
											 <input type="text" class="form-control" id="inputgroupid" name="groupid"  value="${groupid}" required onkeyup="this.value = this.value.toUpperCase();" onkeypress="return AvoidSpace(event);"> 
												
											
											
				                     	</div>				
										</div>
										  <div class="col-sm-1 col-xs-2 LoVicon" style="">
	                 <a style="display:inline-block;padding-top:30px;margin-left:-20px;" id="lov" class="lov_Data1" ><img src="images/Lov.gif" width="22px" onclick="groupName()" ></img></a>
	                  </div>
										
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											 <c:choose>
   <c:when test="${RecorStat=='C'}">

 <label class=" control-label">Record Status </label>

  
 <select class="form-control" name="record_Stat" id="record_stat" required>
 <option value="C" selected>Close</option>
 <option value="O" >Open</option>


</select>



   </c:when>
     <c:when test="${RecorStat=='O'}">

 <label class=" control-label">Record Status </label>

 
 <select class="form-control" name="record_Stat" id="record_stat" required>
 <option value="O" selected >Open</option>
<option value="C" >Close</option>

</select>


   </c:when>
   <c:otherwise>

 <label class=" control-label">Record Status </label>

  
 <select class="form-control" name="record_Stat" id="record_stat" required>
 <option value="O"  >Open</option>


</select>



   </c:otherwise>
</c:choose>
											
										</div>
										</div>
										 <div class="col-sm-1 col-xs-2 LoVicon" style="">
										 </div>
										
										<div class="col-sm-3 col-xs-12">
										<div class="form-group">
											<label class="form-label">Customer/Prospect</label><label style="color: red;padding-left:10px;">*</label>
											
											  <select class="form-control" name="cust_pros" id="cust_pros">
                                               <option value="" selected >Select</option>
                                                  <option value="C" >Customer</option>
                                              <option value="P" >Prospect</option>

                                               </select>
											
											
										</div>
										</div>
																			
										</div>
										
										<br>
										
										 <div class="row form-group">
											<input type="hidden" class="" id="idsAll" name="idsAll">
   	  	<input type="hidden" class="" id="idAll" name="idAll" >
   	<input type="hidden" class="" id="idsFile" value="0" >

    	<button type="button" class="add-row btn btn-primary"  id="newrow" value="addrow" style="margin-left:10px;">Add Row</button>
    	 <button type="button"  id="deleterow" class="delete-row btn btn-primary"
    	 style="margin-left:10px;">Delete Row</button>
    
  </div>
  
  <div id="cust" class="table-responsive" >

    	 <table id="dynamic"  width="100%"  class=" table table-bordered col-md-12"  cellspacing="0" border=2>
    	 <thead>
      <tr style="background-color: #336BBD; color: #ffffff;text-align: center;" >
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
      <tr style="background-color: #336BBD; color: #ffffff;text-align: center;" >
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
<button type="button"  id="close" onclick="div_close()"  name="action" class="btn btn-primary"  value="close" style="background-color:#3177b4;float:right;border-radius:0px;"><i class="fa fa-times" ></i></button>  
<div class="row" style="padding-left:30px;">
   <div class="col-xs-12">
   <div class="col-xs-6">
    <div class="form-group" style="text-align:left;margin-bottom: 2px;" >
<label class="col-xs-10">Customer NO</label>
</div>
<div class="form-group" style="margin-bottom: 2px;" >
<div class="col-xs-10">
<input type="text" id="Src_Cust_Num" name="Src_Cust_Num" class="form-control" />
</div>
</div>
</div>
</div>

<div class="col-sm-1 col-xs-2 LoVicon" style="">
</div>

<div class="col-xs-12">
<div class="col-xs-6">

<div class="form-group" style="text-align:left;margin-bottom: 2px;">
<label class="col-xs-10">Branch Code</label>
</div>
<div class="form-group" style="margin-bottom: 2px;" >
<div class="col-xs-10">
<select  name="Src_Brn_Code" id="Src_Brn_Code" class="form-control" style="width:195px;">
 <option value="">Select</option>
</select>
	</div>
	
	</div>
	
	</div>
	<div class="col-xs-6">
   <div class="form-group"  style="margin-bottom: 15px;">
     <div class="col-xs-4" style="padding-top:15px;text-align:center;">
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
					  <tr style="background-color: #3177b4; color: #ffffff;text-align: center;">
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
  
  <!--Prospect details  -->
 
 <div id="backhidden_pros">
  <div id="abc_pros" >
 <div style="background:white;">

<button type="button"  id="close_pros" onclick="div_close_pros()"  name="action" class="btn btn-primary"  value="close" style="background-color:#336BBD;float:right;border-radius:0px;"><i class="fa fa-times" ></i></button>

 <div class="row" style="padding-left:30px;">
   <div class="col-xs-12">
   <div class="col-xs-6">
    <div class="form-group" style="text-align:left;margin-bottom: 2px;" >
<label class="col-xs-10">Prospect NO</label>
</div>
<div class="form-group" style="margin-bottom: 2px;" >
<div class="col-xs-10">
<input type="text" id="pros_no" name="pros_no" class="form-control" />
</div>
</div>
</div>
</div>

<div class="col-sm-1 col-xs-2 LoVicon" style="">
</div>

<div class="col-xs-12">
<div class="col-xs-6">

<div class="form-group" style="text-align:left;margin-bottom: 2px;">
<label class="col-xs-10">Prospect Name</label>
</div>
<div class="form-group" style="margin-bottom: 2px;" >
<div class="col-xs-10">
<input type="text" id="pros_name" name="pros_name" class="form-control" />
	</div>
	
	</div>
	
	</div>
	<div class="col-xs-6">
   <div class="form-group"  style="margin-bottom: 15px;">
     <div class="col-xs-4" style="padding-top:15px;text-align:center;">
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
					  <tr style="background-color: #336BBD; color: #ffffff;text-align: center;">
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
  
  <!-- Group name -->
  
  <div id = "backhidden1">

  <div id="abc1" >
  <div style="background-color:white;">
  <button type="button"  id="close1" onclick="div_close1()"  name="action" class="btn btn-primary"  value="close" style="background-color:#336BBD;float:right;margin-bottom:0px;"><i class="fa fa-times" ></i></button>
<div class="wrap1">
    <table class="head1" class=" table table-bordered table-responsive" cellspacing="0" border=2>


					  <tr>
						  <th style="text-align:center;background-color:#336BBD;color:#ffffff;padding:5px;">Group Names</th>

						    </tr>
					</table>
        <div class="inner_table1" id="groupnamefetch">

 <table>
  <%--  <c:choose>
 <c:when test="${not empty Group}">
					 	 <c:forEach var="screen" items="${Group}">

						    <tr >
						   <td style="text-align:center;">
        <input type='text' class='GroupName1' value="${screen}" id="GroupName1" style="padding-left:5px;width:100%;" readonly/>

          </td>
				</tr>

					</c:forEach>
			</c:when>
			</c:choose> --%>
			 </table>
			 </div>
			 <div class="inner_table" style="background-color:white;" id="error"  >
				 <table>
				 <input type="text"  id="mapped9" name="mapped9" style="text-align:center;width:100%;color:red;" readonly />
				 </table>
				 </div>
			 </div>
			 </div>
  </div>
  </div>
  
   <input type="hidden" id="versionno" value="${versionno}" name = "versionno" >
       <input type="hidden" id="modno" value="${modno}" name = "modno" >
       <input type="hidden" id="availgroup"  name = "availgroup" >
       <br>
  
  	
									</form>
									
									<form id = 'form4' class="form-horizontal" action="GroupCreationFetch" method="post">
   <div  class ="table-responsive " >
   <table class="table table-bordered col-md-12" width="100%" cellspacing="0" border=2>
            <thead>
            <tr style="overflow-x:hidden;background-color:#336BBD;color:white;">
                <th>Auth Status</th>
                 <th >Version</th>
                  <th >Maker</th>
                  <th >Maker Date Stamp</th>
                  <th >Checker</th>
                  <th >Checker Date Stamp</th>

                </tr>
            </thead>
            <tbody>
               <c:choose>
               <c:when test="${not empty createrid}">
                <tr >
                    <td > ${auth_stat} </td>
                    <td> ${vmno} </td>
                     <td>${createrid}</td>
                      <td> ${created_date}</td>
                    <td> ${Checker}</td>
                     <td>${authorized_date}</td>

</tr>
 <tr></tr>
</c:when>
<c:otherwise>

 <tr>
                    <td colspan="6" align = "center" ><b> No data Available </b> </td>


</tr>

</c:otherwise>
</c:choose>
</tbody>
</table>

 <tr style="border:none !important;">
   <td style="width:100%;border:none !important;">
   
   <button type="button"  id="First"  name="action" class="btn btn-primary"   value="First" style="margin-left:5px;" ><<</button>
   <button type="button"  id="previous"  name="action" class="btn btn-primary"   value="previous" ><</button>
   <button type="button"  id="next"  name="action" class="btn btn-primary" value="next"   >></button>
   <button type="button"  id="Last"  name="action" class="btn btn-primary"   value="Last" >>></button>
  </td>

</tr>

    </div>

	   </form>
	   
	   <div id="abcdefg" >
 <div style="background-color:#336BBD;"> <button type="button"  id="close" onclick="div_close4()"  name="action" class="btn btn-primary"  value="close" style="float:right;"><i class="fa fa-times" ></i></button> </div>
 <br>
  <!-- <input type="hidden" id="groupname" name="groupid" value=${groupid}>
  <input type="hidden" id="gid" name="gid" value=${gid1}>   -->
  <br>
  <%--  <c:choose>
   <c:when test="${vmno != ''}">  --%>

  <!--  <div class="row " style="padding-left:50px;padding-right:50px;">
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
    <button type = "submit"  name="action" value="Ok"  class = "btn btn-primary" style="padding-left:29px;padding-right:29px;">Ok</button>
      </div>
      </div>
      </div>
   </div> -->

   <%--  </c:when>
     <c:otherwise> --%>
     <div class="row " style="padding-left:50px;padding-right:50px;">
    <div class="col-sm-12" >
    <div class="form-group" style = "text-align:center;" >

       <label class="" for="pwd" style="color:white;">Version Mod</label>
        </div>
        <div class="form-group" >
      <div class="">
          <select class="form-control" id="multi_del" name="multi_del" >
          <!-- <option value="">Select the Version Mod</option>   -->
      </select>
      </div>
   </div>
     <div class="form-group">
    <div class="" style = "text-align:center;" >
    <br>
    <button type = "submit"  name="action" value="Ok"  id = "Ok"  class = "btn btn-primary" style="padding-left:29px;padding-right:29px;">Ok</button>
      </div>
      </div>
      </div>
   </div>



   <%--   </c:otherwise>
   </c:choose> --%>

  </div>
									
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