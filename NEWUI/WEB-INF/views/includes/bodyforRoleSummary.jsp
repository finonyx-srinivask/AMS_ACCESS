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

<div class="table-responsive">
<table id="example" class="display" cellspacing="0" border=0 width="100%" style="overflow-x:auto;background-color:#336BBD;">
    <thead>
    
            	<tr style="color:#ffffff;">
						<th>Role ID</th>
                         <th>Description</th>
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
	"oLanguage": {
		"sEmptyTable": "No data available"
		},
   "data": data,
 
   "columns": [
      
      {  
    	         "data":"ROLE_ID",
    	        
    	         "render": function(data, type, row, meta){
    	            if(type === 'display'){
    	            
        	                data = '<a onclick="make(event)" href="' +  "fetch?id="+row.ID+"~"+0+'">' + data + '</a>';
    	            }
    	       
    	            return data;
    	         }
   
    	      } ,
    	   
    { "data": "DESCRIPTION",sDefaultContent: ''}, 
      { "data": "RECORD_STAT","defaultContent": ""},
      { "data": "AUTH_STAT","defaultContent": ""},
      { "data": "VERSION_NO",className:"center","defaultContent": ""}
     
   ]
});


 });
 

 </script>
