

<div class="table-responsive">
<table id="example" class="display" cellspacing="0" border=1 width="100%" style="overflow-x:auto;background-color:#2B5979;">
    <thead>

            	<tr style="color:#ffffff;">
						<th>User Id</th>
                         <th>Screen Name</th>
                         <th>Action</th>
                         <th>Date</th>
                       
                      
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
      
      {"data":"USERID"} ,
      { "data": "SCREEN"}, 
      { "data": "ACTION"},
      { "data": "DATE"}
    
   ]
});


 });
 

 </script>
