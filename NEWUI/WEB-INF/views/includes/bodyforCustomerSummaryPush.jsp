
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
 
<div class="table-responsive">
<table id="example" class="display" cellspacing="0" border=0 width="100%" style="overflow-x:auto;background-color:#336BBD;">
    <thead style="overflow-x:auto;background-color:#336BBD;">

            	<tr style="color:#ffffff;">
						<th>Customer NO</th>
                         <th>Name</th>
                         <th>Account NO</th>
                         <th>Language</th>
                         <th>Record Status</th>
                         <th>Auth Status</th>
                         <th>Version</th>

					</tr>

    </thead>
     <%-- <tbody>

                        <c:forEach var="stats" items="${summary}">
                      <tr height="50" style="color:#ffffff;">
                        <td >${stats.account_number}</td>
                        <td >${stats.Account_Number}</td>
                         <td ><input type="text" name="" value="${stats.ACCOUNT_NUMBER}"></td>


                      </tr>
                    </c:forEach>

                </tbody>
 --%>
 </table>
</div>
<!-- <table  style="overflow-x:auto">
<tr>
<td style="padding-left:50px;">

<br>


 </td>
     </tr>
</table> -->
	  <br><br>
</body>
</html>


 <script type="text/javascript">
 $(document).ready(function(){



var data =eval('${summary}');
$('#example').dataTable({
	"oLanguage": {
		"sEmptyTable": "No data available"
		},
   "data": data,

   "columns": [

      {
    	         "data":"CUSTOMER_NUMBER",

    	         "render": function(data, type, row, meta){
    	            if(type === 'display'){

        	                data = '<a onclick="make(event)" href="' + "customer_list_EditPush?id="+row.ID+"~"+0+'">' + data + '</a>';
    	            }

    	            return data;
    	         }

    	      } ,
      { "data": "CUSTOMER_FULL_NAME","defaultContent": ""},
      { "data": "ACCOUNT_NUMBER","defaultContent": ""},
      { "data": "LANG_CODE","defaultContent": ""},
      { "data": "RECORD_STAT","defaultContent": ""},
      { "data": "AUTH_STAT","defaultContent": ""},
      { "data": "VERSION_NO",className:"center","defaultContent": ""}

   ]
});


 });


 </script>
