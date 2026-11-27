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
<table id="example" class="display" cellspacing="0" border=1  style="overflow-x:auto;background-color:#2B5979;">
				<thead>
					<tr style="color:#ffffff;">
						<th>Operation ID</th>
                         <th>Ref no</th>
                         <th>Acc no</th>
                         <th>Date</th>
                          <th>Customer no</th>
                         <th>Message</th>
                        
					</tr>
				</thead>
			</table>
			

	  <br><br>		
</body>
</html>
<script type="text/javascript">
$(document).ready(function(){
	var data =eval('${summary}');
	//alert(data);
	var table = $('#example').DataTable( {
		 "data": data,
		  "columns": [
		    { "mData": "operation" },
		    { "mData": "ref_no",sDefaultContent: ''},
		    { "mData": "acc_no"},
		    { "mData": "date"},
		    { "mData": "cust_no"},
		    { "mData": "msg"}
		    
		  ],
		  "paging":true
		});
	
	 
});


</script>