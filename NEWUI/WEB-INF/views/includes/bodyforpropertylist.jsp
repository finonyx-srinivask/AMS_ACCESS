<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ page session="false" %>

<html>
<head>
	<title></title>
	<!--  bug-id:118 -->
	<style>
           .left {
               text-align: left;
           }

           .right {
              width:30%;
           }

           .center {
               text-align: center;
           }
           
       </style>
       <!--  bug-id:118 -->
</head>
<body>
 

<table id="example" class="display" cellspacing="0" border=1  style="overflow-x:auto;background-color:#336BBD;">
				<thead>
					<tr style="color:#ffffff;">
					<!-- <th>ID</th> -->
					<th>Property Name</th>
      <th>Property Value</th>
     <!-- <th>Creator ID</th>
        <th>Created Date</th>
         <th>Authorizer ID</th>
        <th>Authorized Date</th> -->
       <th>Record Status</th>
        <th>Auth Status</th> <th>Version</th>
					</tr>
				</thead>
			</table>
			

	  <br><br>		
</body>
</html>
<script type="text/javascript">
$(document).ready(function(){
	var data =eval('${fdList}');
	 
	var table = $('#example').DataTable( {
		 
		  "aaData": data,
		  "aoColumns": [
			 
		     { "mData": "PROPERTY_NAME",
				    "render": function(data, type, row, meta){
			            if(type === 'display'){
			                
			                data = '<a href="' + "property_list_Edit?id="+row.ID+'">' + data + '</a>';
			              //  data = '<a href="' + "managerules_screen_Edit?ACC_ID="+row.ACCOUNT_NUMBER+"&transaction="+row.SCREEN_ID+"&maker="+row.MAKER_ID+"&makergroup="+row.MAKERGROUP_ID+'">' + data + '</a>';
			                
			            }
			           
			            return data;
			         }
				    },
		  /*   { "mData": "PROPERTY_NAME","defaultContent": ""}, */
		    { "mData": "PROPERTY_VALUE","defaultContent": ""},
		   /*  { "mData": "CREATOR_ID","defaultContent": ""},
		    { "mData": "MAKER_DT_STMP","defaultContent": ""},
		    { "mData": "AUTHORIZER_ID","defaultContent": ""},
		    { "mData": "AUTHORIZATION_DATE","defaultContent": ""},	 */
		    { "mData": "RECORD_STAT","defaultContent": ""},
		     { "mData": "AUTH_STAT","defaultContent": ""},
		     { "mData": "VERSION_NO","defaultContent": ""}
		  ],
		  "paging":true
		});
});

function myFunction() {
    //location.reload();
   
	  document.getElementById("core_refno").value="";
	  document.getElementById("biller_id").value="";
	  document.getElementById("txtFrom").value="";
	  document.getElementById("txtTo").value="";
	  document.getElementById("amount").value="";
	  document.getElementById("account_no").value="";
}

</script>