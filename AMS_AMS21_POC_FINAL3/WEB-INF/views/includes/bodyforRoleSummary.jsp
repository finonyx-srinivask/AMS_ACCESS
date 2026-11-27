

<div class="table-responsive">
<table id="example" class="display" cellspacing="0" border=1 width="100%" style="overflow-x:auto;background-color:#2B5979;">
    <thead>
    
            	<tr style="color:#ffffff;">
						<th>Role ID</th>
                         <th>Description</th>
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
      
      {  
    	         "data":"ROLE_ID",
    	        
    	         "render": function(data, type, row, meta){
    	            if(type === 'display'){
    	            
        	                data = '<a onclick="make(event)" href="' +  "fetch?id="+row.ID+"~"+0+'">' + data + '</a>';
    	            }
    	       
    	            return data;
    	         }
   
    	      } ,
    	   
    { "data": "DESCRIPTION",sDefaultContent: ''}, 
      { "data": "RECORD_STAT"},
      { "data": "AUTH_STAT"},
      { "data": "VERSION_NO"}
     
   ]
});


 });
 

 </script>
