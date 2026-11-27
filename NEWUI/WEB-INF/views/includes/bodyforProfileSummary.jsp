

<div class="table-responsive">
<table id="example" class="display" cellspacing="0" border=0 width="100%" style="overflow-x:auto;background-color:#336bbd;">
    <thead style="overflow-x:auto;background-color:#336bbd;">

            	<tr style="color:#ffffff;">
						<th>Customer No</th>
                         <th>Account No</th>
                         <th>Mobile No</th>
                         <th>Email Id</th>
                         <th>Auth Status</th>
                         <th>Profile Source</th>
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

        	                data = '<a onclick="make(event)" href="' + "Profilesummary_list_Edit?id="+row.ID+"~"+0+"&vermod="+row.VERSION_NO+"~"+0+"&Profile_Source="+row.PROFILE_SOURCE+'">' + data + '</a>';
    	            }

    	            return data;
    	         }

    	      } ,
      { "data": "ACCOUNT_NUMBER","defaultContent": ""},
      { "data": "MOBILE_NO","defaultContent": ""},
      { "data": "EMAIL_ID","defaultContent": ""},
      { "data": "AUTH_STAT","defaultContent": ""},
      { "data": "PROFILE_SOURCE","defaultContent": ""},
      { "data": "VERSION_NO",className:"center","defaultContent": ""}
   ]
});


 });


 </script>
