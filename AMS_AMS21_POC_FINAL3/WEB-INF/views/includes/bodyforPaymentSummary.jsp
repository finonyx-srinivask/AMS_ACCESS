

<div class="table-responsive" >
<table id="example" class="display" cellspacing="0" width="100%" border=1 style="overflow-x:auto;background-color:#2B5979;">
    <thead>
    
            	<tr style="color:#ffffff;">
                         <th>Batch No</th>
                         <th>File Name</th>
                         <th>Batch Desc</th>
                         <th>Upload Date</th>
                         <th>No Of Entries</th>
					 <th>Total Debits</th>
					 <th>Total Credits</th>
					 <th>Status</th>
					  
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
      
      {   "data":"BATCH_NO",
    	  "render": function(data, type, row, meta){
	            if(type === 'display'){
	    
	                data = '<a onclick="make(event)" href="' + "PaymentsFecth?BATCH_NO="+row.BATCH_NO+"&Batch_Desc="+row.BATCH_DESC+"&UPLOAD_DATE="+row.UPLOAD_DATE+"&process_stat="+row.PROCESS_STAT+'">'+ data + '</a>';
	            }
	           
	            return data;
	         }
      } ,
      { "data": "TXT_FILE_NAME"},
      { "data": "BATCH_DESC"},
      { "data": "UPLOAD_DATE"},
      { "data": "RECORD_COUNT"},
      { "data": "DR_AMT"},
      { "data": "CR_AMT"},
      { "data": "PROCESS_STAT"}
   ]
});


 });


 </script>
