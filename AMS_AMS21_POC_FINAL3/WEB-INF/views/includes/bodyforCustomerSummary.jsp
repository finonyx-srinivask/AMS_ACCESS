

<div class="table-responsive">
<table id="example" class="display" cellspacing="0" border=1 width="100%" style="overflow-x:auto;background-color:#2B5979;">
    <thead style="overflow-x:auto;background-color:#2B5979;">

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
   "data": data,

   "columns": [

      {
    	         "data":"CUSTOMER_NUMBER",

    	         "render": function(data, type, row, meta){
    	            if(type === 'display'){

        	                data = '<a onclick="make(event)" href="' + "customer_list_Edit?id="+row.ID+"~"+0+'">' + data + '</a>';
    	            }

    	            return data;
    	         }

    	      } ,
      { "data": "CUSTOMER_NAME",sDefaultContent: ''},
      { "data": "ACCOUNT_NUMBER"},
      { "data": "LANG_CODE",sDefaultContent: ''},
      { "data": "RECORD_STAT"},
      { "data": "AUTH_STAT"},
      { "data": "VERSION_NO"}

   ]
});


 });


 </script>
