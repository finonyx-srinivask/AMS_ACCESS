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
                        <th>Accounting Serial</th>
                         <th>Transaction Reference Number</th>
                         <th>Account Number</th>
                         <th>Mobile Number</th>
                         <th>Status</th>
                        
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
		    { "mData": "AC_ENTRY_SR_NO",sDefaultContent: ''},
		    { "mData": "TRN_REF_NO",sDefaultContent: '' },
		    { "mData": "AC_NO",sDefaultContent: ''},
		    { "mData": "MOBILE_NUMBER",sDefaultContent: ''},
		    { "mData": "SMS_STATUS",sDefaultContent: ''}
		    ],
		  "paging":true
		});
	
	 
});


</script>