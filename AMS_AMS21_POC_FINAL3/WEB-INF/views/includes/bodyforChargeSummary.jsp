

<div class="table-responsive" >
<table id="example" class="display" cellspacing="0" width="100%" border=1 style="overflow-x:auto;background-color:#2B5979;">
    <thead>
    
            	<tr style="color:#ffffff;">
                         <th>Charge Class</th>
                         <th>Currency</th>
                         <th>Charge Type</th>
                         <th>Record Status</th>
                          <th>Auth Status</th>
					 <th>Version</th>
					 <th>ID</th>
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
/* alert(data); */
$('#example').dataTable({
   "data": data,
   "deferLoading": 57,
   "processing": true,
 
   "columns": [
      
      {   "data":"CHARGE_CLASS",
    	  "render": function(data, type, row, meta){
	            if(type === 'display'){
	  
	            	//alert(ID);
	            	
	                data = '<a onclick="make(event)" href="' + "ChargeDetailsFecth?id="+row.ID+"~"+0+'">'+ data + '</a>';
	            }
	           
	            return data;
	         }
      } ,
      { "data": "CURRENCY",sDefaultContent: ''},
      { "data": "CHARGE_TYPE",sDefaultContent: ''},
      { "data": "RECORD_STAT",sDefaultContent: ''},
      { "data": "AUTH_STAT",sDefaultContent: ''},
      { "data": "VERSION",sDefaultContent: ''},
      { "data": "ID",sDefaultContent: ''}
   ]
});


 });


 </script>
