

<div class="table-responsive">
<table id="example" class="display" cellspacing="0" width="100%" border=1  style="overflow-x:auto;background-color:#336BBD;">
    <thead>
    
            	<tr style="color:#ffffff;">
						<th>File Name</th>
                         <th>Link For Download</th>
                        
                      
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
	  <br><br>		
</body>
</html>


 <script type="text/javascript">
 $(document).ready(function(){
	 
var data =eval('${summary}');

$('#example').dataTable({
   "data": data,
 
   "columns": [
               
{   "data":"FILE_NAME",
    
    "render": function(data, type, row, meta){
       if(type === 'display'){
       
    	   data ='<p style="color:black;">'+data+'</p>';
       }
  
       return data;
    }

 },
      {  
    	         "data":"FILE_NAME",
    	        
    	         "render": function(data, type, row, meta){
    	            if(type === 'display'){
    	          
        	                data = '<a href="' + "download?id="+row.MAKER_ID+"~"+row.FILE_NAME+"~"+row.MAKER_DT_STAMP+'">' + data + '</a>';
    	            }
    	       
    	            return data;
    	         }
   
    	      } 
      
     
   ]
});


 });

 


 </script>
