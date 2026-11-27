

<div class="table-responsive">
<table id="example" class="display" cellspacing="0" width="100%" border=1  style="overflow-x:auto;background-color:#2B5979;">
    <thead>
    
            	<tr style="color:#ffffff;">
						<th>Customer No</th>
                         <th>Name</th>
                         <th>Account</th>
                         <th>Language</th>
                         <th>Status</th>
                         <th>Auth Status</th>
                         <th>Version</th>
                      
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
    	         "data":"CUSTOMER_NUMBER",
    	        
    	         "render": function(data, type, row, meta){
    	            if(type === 'display'){
    	            
        	                data = '<a href="' + "customer_list_Edit?id="+row.ID+"~"+0+'">' + data + '</a>';
    	            }
    	       
    	            return data;
    	         }
   
    	      } ,
      { "data": "CUSTOMER_NAME"}, 
      { "data": "ACCOUNT_NUMBER"},
      { "data": "LANG_CODE",sDefaultContent: ''},
      { "data": "RECORD_STAT"},
      { "data": "AUTH_STAT"},
      { "data": "VERSION_NO"}
    
   ]
});


 });
 

 </script>
