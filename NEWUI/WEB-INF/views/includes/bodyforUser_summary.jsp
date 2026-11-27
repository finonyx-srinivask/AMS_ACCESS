<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ page session="false" %>

<html>
<head>
	<title></title>
	<!--  bug-id:118 -->
	<style>
          
           
      /* table tr th
           {
font-size: 0.75em;
    line-height: 1.42857143;
    boder-style: none;
}       */  
       </style>
       <!--  bug-id:118 -->
</head>
<body>
 
<div class="table-responsive" >
<table id="example" class="display" cellspacing="0" border=0  width="100%" style="overflow-x:auto;background-color:#336bbd;">
				<thead>
					<tr style="color:#ffffff;">
						<th>User ID</th>
                         <th>Name</th>
                         <th>Email</th>
                         <th>Mobile No</th>
                          <th>Record Status</th>
                         <th>Auth Status</th>
						   <th>Version</th>
					</tr>
				</thead>
			</table>
			
</div>
	  <br><br>		
</body>
</html>
<script type="text/javascript">
$(document).ready(function(){
	var data =eval('${summary}');
//	alert(data);
	var table = $('#example').DataTable( {
		"oLanguage": {
			"sEmptyTable": "No data available"
			},
		  "aaData": data,
		  "aoColumns": [
		    { "mData": "USER_ID",
		    "render": function(data, type, row, meta){
	            if(type === 'display'){
	                
	                data = '<a href="' + "User_details_Edit?id="+row.ID+"~"+0+'">' + data + '</a>';
	            }
	           
	            return data;
	         }
		    },
		    
		    { "mData": "NAME","defaultContent": ""},
		    { "mData": "USER_EMAIL" ,className: "right","defaultContent": ""},
		    { "mData": "MOBILE_NO","defaultContent": ""},
		    { "mData": "RECORD_STAT","defaultContent": ""},
		    { "mData": "AUTH_STAT","defaultContent": ""} ,
		     { "mData": "VERSION_NO",className:"center","defaultContent": ""}
		  ],
		  "paging":true
		});
});

</script>