

<div class="table-responsive" >
<table id="example" class="display" cellspacing="0" width="100%" border=1 style="overflow-x:auto;background-color:#2B5979;">
    <thead>
    
            	<tr style="color:#ffffff;">
						<th>Prospect ID</th>
                         <th>Prospect Name</th>
                         <th>Email</th>
                         <th>Mobile NO</th>
                         <th>Relational Manager</th>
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
    	       "data":"CUSTNO",
    	        
    	       "render": function(data, type, row, meta){
    	            if(type === 'display'){
    	            
        	               
        	                data = '<a onclick="make(event)" href="' + "noncustomerfetch?id="+row.CUSTNO+"~"+row.ID+"~0"+'">' + data + '</a>';
    	            }
    	       
    	            return data;
    	         } 
   
    	      } ,
      { "data": "NAME"},
      { "data": "EMAIL"},
      { "data": "MOBILE"},
      { "data": "RM_NAME",
    	"defaultContent":""},
      { "data": "RECORD_STAT"},
      { "data": "AUTH_STAT"},
      { "data": "VERSION_NO"}
    
   ]
});


 });
 

 </script>
