<%@ page language="java" contentType="text/html; charset=utf-8"
	pageEncoding="utf-8"%>
	<%
if(session.getAttribute("user_id")==null)
{
	response.sendRedirect("login.jsp");
}
 %> 
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>

<head>
	<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
	

	<title>Alert Management System</title>
	<link rel="icon" href="../images/logo.png" type="image/png" size="16x16">
	 <link rel="shortcut icon" type="image/png" href="../images/Tlogo.png"/> 
	 
	<link href="../css/modern.css" rel="stylesheet">
	<script src="https://ajax.googleapis.com/ajax/libs/jquery/1.6.2/jquery.min.js"></script>

	<!-- PICK ONE OF THE STYLES BELOW -->
	<!-- <link href="css/modern.css" rel="stylesheet"> -->
	<!-- <link href="css/classic.css" rel="stylesheet"> -->
	<!-- <link href="css/dark.css" rel="stylesheet"> -->
	<!-- <link href="css/light.css" rel="stylesheet"> -->

	<!-- BEGIN SETTINGS -->
	<!-- You can remove this after picking a style -->
	<style>
		body {
			opacity: 0;
		}
	</style>
	<script src="../js/settings.js"></script>
	<!-- END SETTINGS -->
	<script type="text/javascript">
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
	
	
	
</head>
<!-- SET YOUR THEME -->

<body class="theme-blue">
	<div class="splash active">
		<div class="splash-icon"></div>
	</div>

	<main class="main h-100 w-100">
		<div class="container h-100">
			<div class="row h-100">
				<div class="col-sm-10 col-md-8 col-lg-6 mx-auto d-table h-100">
					<div class="d-table-cell align-middle">

						<div class="text-center mt-4">
							<h1 class="h2">Welcome To  Alert Management System</h1>
							
						</div>

						<div class="card">
							<div class="card-body">
							<span id="reply_success" style="text-align:center;color:green;display:block;">${success}</span>
                            <span id="reply_error" style="text-align:center;color:red;display:block;">${error}</span>
                            <span id="errormessage" style="text-align:center;color:red;display:none;">Password not matching</span>
                            <div  style = "text-align:center;color: red;" id ="error">OTP Expires in <span id="time"></span> minutes!</div>
                            <div  style = "text-align:center;color: red;display:none;" id ="errormessage1">OTP Time Had Expired</div>
								<div class="m-sm-4">
									<div class="text-center">
										<h2>OTP Screen</h2>
									</div>
									<form action="forgotten_password_otp" method="post" >
									<input type="hidden" id="otp_time" name="otp_time" value="${time}"/>
                                    <input type="hidden" name="userid" value="${userid}"/>
                                    <input type="hidden" name="otp_1" id="otp_1" value="${otp1}"/>
                                    <input type="hidden" name="otp_exp" id="otp_exp" value=""/>
                                    
										<div class="form-group">
										 <input type="text" class="form-control" placeholder="OTP"  id="otp" name="otp"  />
										</div>
										
										
										<div class="text-center mt-3">
											  <input type="submit" id="bth" name="submit"  class="btn btn-primary btn-lg " value="Resend" onclick="myFunction()" />
           
                                              <input type="submit" id="bth1" name="submit"  class="btn btn-primary btn-lg " value="Submit" onclick="return required1();" />
										</div>
										
										
										
									</form>
								</div>
							</div>
							
						</div>
						<div class="text-center mt-3">
		<p> &copy; 2020  All Rights Reserved | Designed by <a href="http://www.finonyx.com" target="http://www.finonyx.com">Finonyx</a> v 2.2.0</p>
	</div>

					</div>
				</div>
			</div>
		</div>
		
	</main>

	
	<script src="../js/app.js"></script>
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