

<div class="table-responsive">
<table id="example" class="display" cellspacing="0" border=1 width="100%" style="overflow-x:auto;background-color:#2B5979;">
    <thead>
    
            	<tr style="color:#ffffff;">
						<th>Group/Account Class/Transaction Code</th>
                         <th>Subject</th>
                         <th>Auth Status</th>
                      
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
      
      {  
    	         "data":"GROUP_NAME",
    	        
    	       "render": function(data, type, row, meta){
    	            if(type === 'display'){
    	            
        	               
        	                data = '<a onclick="make(event)" href="' + "promotion_fetch?id="+row.PROMO_ID+"~"+row.ORIGINAL_ID+"~0"+'">' + data + '</a>';
    	            }
    	       
    	            return data;
    	         } 
   
    	      } ,
      { "data": "SUBJECT"},
      { "data": "AUTH_STAT"}
    
   ]
});


 });
 

 </script>
