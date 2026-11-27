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
 
<div class="table-responsive">
<table id="example" class="display" cellspacing="0"  border=1 width="100%" style="overflow-x:auto;background-color:#2B5979;">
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
		  "aaData": data,
		  "aoColumns": [
		    { "mData": "USER_ID",
		    "render": function(data, type, row, meta){
	            if(type === 'display'){
	                
	                data = '<a href="' + "User_details_Edit?id="+row.ID+"~0"+'">' + data + '</a>';
	            }
	           
	            return data;
	         }
		    },
		    
		    { "mData": "NAME"},
		    { "mData": "USER_EMAIL" ,className: "right"},
		    { "mData": "MOBILE_NO"},
		    { "mData": "RECORD_STAT"},
		    { "mData": "AUTH_STAT"} ,
		     { "mData": "VERSION_NO","defaultContent": ""}
		  ],
		  "paging":true
		});
});

</script>