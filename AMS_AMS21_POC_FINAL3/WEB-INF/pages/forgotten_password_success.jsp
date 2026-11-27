<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
<%
if(session.getAttribute("user_id")==null)
{
	response.sendRedirect("login.jsp");
}
 %>    
 
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta http-equiv="Content-Type" content="text/html;">
<title>Alert Management System</title>
<link rel="icon" href="images/logo.png" type="image/png" sizes="16x16">
 <!-- <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css"> -->
  <link rel="stylesheet" href="../css/login.css" type="text/css"> 
  <link rel="shortcut icon" type="image/png" href="../images/Tlogo.png"/>
 <link rel="stylesheet" href="//code.jquery.com/ui/1.12.1/themes/base/jquery-ui.css"> 
  <script src="https://code.jquery.com/ui/1.12.1/jquery-ui.js"></script>  
</head>
 <style>
.btn.disabled,.btn[disabled],fieldset[disabled] .btn {
	pointer-events: none;
	cursor: not-allowed;
	filter: alpha(opacity = 65);
	-webkit-box-shadow: none;
	box-shadow: none;
	opacity: .65
}
.btn-default.disabled,.btn-default.disabled.active,.btn-default.disabled.focus,.btn-default.disabled:active,.btn-default.disabled:focus,.btn-default.disabled:hover,.btn-default[disabled],.btn-default[disabled].active,.btn-default[disabled].focus,.btn-default[disabled]:active,.btn-default[disabled]:focus,.btn-default[disabled]:hover,fieldset[disabled] .btn-default,fieldset[disabled] .btn-default.active,fieldset[disabled] .btn-default.focus,fieldset[disabled] .btn-default:active,fieldset[disabled] .btn-default:focus,fieldset[disabled] .btn-default:hover
	{
	background-color: #fff;
	border-color: #ccc
}
</style> 
 <script language="JavaScript" type="text/javascript">

 function  myFunction()
 {
    	 //$("#otp").attr("required", false); 
    	 document.getElementById("otp").required = false;
 }
function startTimer(duration, display) {
    var start = Date.now(),
        diff,
        minutes,
        seconds;
    function timer() {

        diff = duration - (((Date.now() - start) / 1000) | 0);


        minutes = (diff / 60) | 0;
        seconds = (diff % 60) | 0;

        minutes = minutes < 10 ? "0" + minutes : minutes;
        seconds = seconds < 10 ? "0" + seconds : seconds;

        display.textContent = minutes + ":" + seconds; 

        if (diff <= 0) {
        	
            // add one second so that the count down starts at the full duration
            // example 05:00 not 04:59
            start = Date.now() + 1000;
            window.clearInterval(intervalID);
            //alert("hello");
            document.getElementById("bth").disabled = false; 
            document.getElementById("otp_exp").value = "Expired";

        }
    };
    timer();
    var intervalID =  setInterval(timer, 0);
    
}

 function required1(){
	 document.getElementById("otp").required = true;
	var otp=document.getElementById("otp_1").value;
	var otp2=document.getElementById("otp").value;
	 var otp_exp = document.getElementById("otp_exp").value;
	if(otp_exp === "Expired")
		{
		
		document.getElementById("error").style.display = "none";
		document.getElementById("errormessage1").style.display = "block"
		return false;
		}
	else if(otp==otp2){
	return true;	
	}else{
		if(otp2==''){
			alert("Please Enter The OTP");
			document.getElementById("otp").value='';
			return false;	
		}
		else{
		alert("Wrong OTP");
		document.getElementById("otp").value='';
		return false;
		}
	}
	
} 
$(document).ready(function() {
	document.getElementById("bth").disabled = true; 
   /*  $('#otp').blur(function(event) {
    	
            var otp = $('#otp').val();
            if(!otp==""){
            var otp1 = $('#otp_1').val();
            $.post('otp', {
            	otp : otp,otp1:otp1
            }, function(responseText) {
                 if(responseText=='W'){
                	 document.getElementById("otp").value=''; 
                	 alert("Wrong OTP");
                	 
                 }else if(responseText=='O'){
                	 document.getElementById("otp").value=''; 
                	 alert("OTP Time Had Expired");
                	 
                 }else{
                  	 //$('#bth1').prop('disabled', false);
                 }
            });
            }
    });
     $('#bth1').onclick(function(event) {
        var otp = $('#otp').val();
        var otp1 = $('#otp_1').val();
        $.post('otp', {
        	otp : otp,otp1:otp1
        }, function(responseText) {

             if(responseText=='W'){
            	 document.getElementById("otp").value=''; 
            	 alert("Wrong OTP");
            	 return false;
            	 
             }else if(responseText=='O'){
            	 document.getElementById("otp").value=''; 
            	 alert("OTP Time Had Expired");
            	 return false;
            	 
             }else{
              	 return true;
             }
        });
}); */
});
</script>
<body>
<br><br><br><br>
    <h1>Welcome To Alert Management System</h1>
	<div class="w3layoutscontaineragileits">
	<h2>OTP Screen</h2>
	
	<span id="reply_success" style="color:green;display:block;">${success}</span>
            <span id="reply_error" style="color:red;display:block;">${error}</span>
            <span id="errormessage" style="color:red;display:none;">Password not matching</span>
            <div  style = "color: red;" id ="error">OTP Expires in <span id="time"></span> minutes!</div>
            <div  style = "color: red;display:none;" id ="errormessage1">OTP Time Had Expired</div>
        <form class="form-horizontal"  action="forgotten_password_otp" method="post"  >
            <input type="hidden" id="otp_time" name="otp_time" value="${time}"/>
            <input type="hidden" name="userid" value="${userid}"/>
            <input type="hidden" name="otp_1" id="otp_1" value="${otp1}"/>
             <input type="hidden" name="otp_exp" id="otp_exp" value=""/>
            
            <div class="form-group form-group-lg ">
                
                <div class="col-sm-6">
                    <input type="text" class="form-control" placeholder="OTP"  id="otp" name="otp"  />
                </div>
            </div>
            
          

            <div class="form-group">
                <div class="col-sm-offset-2 col-sm-10">
                    <input type="submit" id="bth" name="submit"  class="btn btn-primary btn-lg " value="Resend" onclick="myFunction()" />
           
                    <input type="submit" id="bth1" name="submit"  class="btn btn-primary btn-lg " value="Submit" onclick="return required1();" />
                    
                </div>
            </div>
            
        </form>   
   </div> 
	

	 <div class="w3footeragile">
		<p> &copy; 2018  All Rights Reserved | Designed by <a href="finonyx.com" target="_blank">Finonyx</a></p>
	</div>
<br><br><br><br><br><br><br><br><br><br><br>
	<!-- <script type="text/javascript" src="js/jquery-2.1.4.min.js"></script> -->
	<script src="js/bootstrap.min.js"></script>
	 <script language="JavaScript" type="text/javascript">
	window.onload = function () {
		//alert("window");
		 document.getElementById("bth").disabled = true; 
	/* 	document.getElementById("bth").addClass('disabled'); */
	var b=document.getElementById("otp_time").value;	
	
	
    var fiveMinutes = 60 * b;
        display = document.querySelector('#time');
    startTimer(fiveMinutes, display);

   // alert("window1");
}
</script>
</body>
</html>