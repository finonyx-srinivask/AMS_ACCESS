

<div class="table-responsive">
<table id="example" class="display" cellspacing="0" border=1 width="100%" style="overflow-x:auto;background-color:#2B5979;">
    <thead>
    
            	<tr style="color:#ffffff;">
						<th>Event</th>
                         <th>Description</th>
                          <th>Language</th> 
                         <th>Record Status</th>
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
    	         "data":"OPERATION",
    	        
    	         "render": function(data, type, row, meta){
    	            if(type === 'display'){
    	            
        	                data = '<a onclick="make(event)" href="' + "messagesummaryfetch?id="+row.ID+"~0"+'">' + data + '</a>';
    	            }
    	       
    	            return data;
    	         }
   
    	      } ,
      { "data": "DESCRIPTION",sDefaultContent: ''}, 
      { "data": "LANG_CODE"},
      { "data": "RECORD_STAT"},
      { "data": "AUTH_STAT"},
      { "data": "VERSION_NO"}
    
   ]
});


 });
 

 </script>
