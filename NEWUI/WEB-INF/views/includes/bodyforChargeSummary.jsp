<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ page session="false" %>

<html>
<head>
	<title></title>
	<!--  bug-id:118 -->
	<style>
           
      /* table tr th
           {
font-size: 0.75em;
    line-height: 1.42857143;
    boder-style: none;
}       */  
       </style>
       <!--  bug-id:118 -->
</head>
<body>
 

<div class="table-responsive" >
<table id="example" class="display" cellspacing="0" width="100%" border=0 style="overflow-x:auto;background-color:#336BBD;">
    <thead>
    
            	<tr style="color:#ffffff;">
                         <th>Charge Class</th>
                         <th>Message Source</th>
                         <th>Currency</th>
                         <th>Charge Type</th>
                         <th>Record Status</th>
                         <th>Auth Status</th>
					     <th>Version</th>
					     <!-- <th>ID</th> -->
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
/* alert(data); */
$('#example').dataTable({
	"oLanguage": {
		"sEmptyTable": "No data available"
		},
   "data": data,
   "deferLoading": 57,
   "processing": true,
 
   "columns": [
      
      {   "data":"CHARGE_CLASS",
    	  "render": function(data, type, row, meta){
	            if(type === 'display'){
	  
	            	//alert(ID);
	            	
	                data = '<a onclick="make(event)" href="' + "ChargeDetailsFecth?id="+row.ID+"~"+0+'">'+ data + '</a>';
	            }
	           
	            return data;
	         }
      } ,
      { "data": "MSG_SOURCE",sDefaultContent: ''},
      { "data": "CURRENCY",sDefaultContent: ''},
      { "data": "CHARGE_TYPE",sDefaultContent: ''},
      { "data": "RECORD_STAT",sDefaultContent: ''},
      { "data": "AUTH_STAT",sDefaultContent: ''},
      { "data": "VERSION",className: "center",sDefaultContent: ''}
      
   ]
});


 });


 </script>
