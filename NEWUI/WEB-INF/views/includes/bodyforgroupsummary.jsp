

<div class="table-responsive" >
<table id="example" class="display" cellspacing="0" width="100%" border=0 style="overflow-x:auto;background-color:#336BBD;">
    <thead>
    
            	<tr style="color:#ffffff;">
                         <th>Group Name</th>
                         <th>Group Type</th>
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
$('#example').dataTable({
   "data": data,
 
   "columns": [
      
      {   "data":"GROUP_NAME",
    	  "render": function(data, type, row, meta){
	            if(type === 'display'){
	    
	                data = '<a onclick="make(event)" href="' + "GroupDetailsFecth?id="+row.GROUP_ID+"~"+0+'">'+ data + '</a>';
	            }
	           
	            return data;
	         }
      } ,
      { "data": "GROUP_TYPE"},
      { "data": "RECORD_STAT"},
      { "data": "AUTH_STAT"},
      { "data": "VERSION_NO"}
    
   ]
});


 });


 </script>
