<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ page session="false" %>


<table id="example" class="display" border=1 cellspacing="0" width="100%" style="overflow-x:auto;background-color:#E6F7FE;">
				<thead>
					<tr>
						<th>Account Number</th>
						<th>Branch</th>
						<th>Account Balance</th>
						<th>Account Balance</th>
					</tr>
				</thead>
				
				
			</table>
			
<table  style="overflow-x:auto">
<tr>
<td style="padding-left:500px;">
 <form action="AccountSummary">
 <div class="col-xs-offset-4 col-xs-8" >
    <input class="btn btn-primary" type="submit" name="Back" value="Back"> 
    </div>
</form>
</td>
<td style="padding-left:5px;">
<form action="download.do">
    <div class="col-xs-offset-4 col-xs-8" >
     <input class="btn btn-primary"  type="submit" name="Download" value="Download"> 
     </div>
      </form>
 </td>
     </tr>
</table>

<script type="text/javascript">
$(document).ready(function(){
	var data =eval('${employeeList}');

	var table = $('#example').DataTable( {
		  "aaData": data,
		  "aoColumns": [
		    { "mData": "accountnumber"},
		    { "mData": "branch"}
		    ,
		    { "mData": "amount"},
		    { "mData": "account_type"}
		  ],
		  "paging":true
		});
});
</script>