<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ page session="false" %>

<html>
<head>
	<title></title>
	<!--  bug-id:118 -->
	<style>
           .left {
               text-align: left;
           }

           .right {
              width:30%;
           }

           .center {
               text-align: center;
           }
           
       </style>
       <!--  bug-id:118 -->
</head>
<body>
  <input type="hidden" id="checkbox_val" name="checkbox_val" >

<!-- <table id="example" class="display" cellspacing="0" border=1  style="text-align:center; vertical-align: middle;background-color:#2B5979;">
				<thead>
					<tr style="color:#ffffff;">
					  <th><input name="select_all" class="checks" id="example-select-all" type="checkbox" /></th>
						<th>Operation ID</th>
                         <th>Ref no</th>
                         <th>Acc no</th>
                         <th>Date</th>
                          <th>Customer no</th>
                         <th>Error Message</th>
                        
					</tr>
				</thead>
			</table> -->
			
			
			
	 	
</body>
</html>
<script type="text/javascript">
/* $(document).ready(function(){
	var data =eval('${summary}');
	//alert(data);
	var table = $('#example').DataTable( {
		  "aaData": data,
		  className: 'select-checkbox',
		  "aoColumns": [
			  { "mData":   "alrt_ref_no",
		            render: function ( data, type, row ) {
		            	 return '<input type="checkbox"  class="checks" value="'+row.alrt_ref_no+'">';
		               /*  if ( type === 'display' ) {
		                   
		                } 
		            }},
		    { "mData": "operation" },
		    { "mData": "ref_no",sDefaultContent: ''},
		    { "mData": "acc_no"},
		    { "mData": "date"},
		    { "mData": "cust_no"},
		    { "mData": "msg"}
		    
		  ],
		  "paging":true
		});
	
	
	 // Handle click on "Select all" control
	   $('#example-select-all').on('click', function(){
	      // Check/uncheck all checkboxes in the table
	      var rows = table.rows({ 'search': 'applied' }).nodes();
	      $('input[type="checkbox"]', rows).prop('checked', this.checked);
	      
	      var rowData = table.rows( rows ).data();
		   alert("rowData"+rowData.length);
		   
		   document.getElementById("row_val").value =rowData.length;
	   });
	 
	 
}); */

 function getValue() {
	
	 document.getElementById("checkbox_val").value =str; 
	
    var size=  document.getElementById("row_val").value;
    var checks = document.getElementsByClassName('checks');
     var str = '';
             var oTable = $('#example').dataTable();
      	   var rowcollection = oTable.$(".checks:checked", {"page": "all"});
      	   rowcollection.each(function(index,elem){
      	   var checkbox_value = $(elem).val();
      	 str += checkbox_value + ",";
      	
      	   });
      	 document.getElementById("checkbox_val").value =str; 
        } 
    

</script>