

<div class="table-responsive" >
<table id="example" class="display" cellspacing="0" width="100%" border=1 style="overflow-x:auto;background-color:#2B5979;">
    <thead>
    
            	<tr style="color:#ffffff;">
						<th>Customer ID</th>
                         <th>Customer Name</th>
                         <th>Email</th>
                         <th>Mobile NO</th>
                         <th>Auth Status</th>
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
    	            
        	               
        	                data = '<a href="' + "noncustomerfetch?id="+row.CUSTNO+"~"+row.MOD_NO+"~"+row.VERSION_NO+"~0"+'">' + data + '</a>';
    	            }
    	       
    	            return data;
    	         } 
   
    	      } ,
      { "data": "NAME"},
      { "data": "EMAIL"},
      { "data": "MOBILE"},
      { "data": "AUTH_STAT"}
    
   ]
});


 });
 

 </script>
