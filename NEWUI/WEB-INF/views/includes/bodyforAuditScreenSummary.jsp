
<div class="table-responsive">
<table id="example" class="display" cellspacing="0" border=0 width="100%" style="overflow-x:auto;background-color:#336bbd;">
    <thead>

            	<tr style="color:#ffffff;">
						<th>User ID</th>
                         <th>Screen Name</th>
                         <th>Action</th>
                         <th>Date</th>
                       
                      
					</tr>
       
    </thead>
</table>
</div>
<!-- <table  style="overflow-x:auto">
<tr>
<td style="padding-left:50px;">

<br>

    
 </td>
     </tr>
</table> -->
	 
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
      
      {"data":"USERID","defaultContent": ""} ,
      { "data": "SCREEN","defaultContent": ""}, 
      { "data": "ACTION","defaultContent": ""},
      { "data": "DATE","defaultContent": ""}
    
   ]
});


 });
 

 </script>
