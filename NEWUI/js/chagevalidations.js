function mySaveChargevalidation()
{
	document.getElementById("seperaterequired").value = "";
	/*alert("hello");*/
var range1 = document.getElementById("range1").value;
var range2 = document.getElementById("range2").value;
var range3 = document.getElementById("range3").value;
var range4 = document.getElementById("range4").value;
var range5 = document.getElementById("range5").value;
var amount1 = document.getElementById("amount1").value;
var amount2 = document.getElementById("amount2").value;
var amount3 = document.getElementById("amount3").value;
var amount4 = document.getElementById("amount4").value;
var amount5 = document.getElementById("amount5").value;


var s_range1 = document.getElementById("s_range1").value;
var s_range2 = document.getElementById("s_range2").value;
/*alert(s_range2+"...s_range2...");*/
var s_range3 = document.getElementById("s_range3").value;
var s_range4 = document.getElementById("s_range4").value;
var s_range5 = document.getElementById("s_range5").value;
var s_amount1 = document.getElementById("s_amount1").value;
var s_amount2 = document.getElementById("s_amount2").value;
var s_amount3 = document.getElementById("s_amount3").value;
var s_amount4 = document.getElementById("s_amount4").value;
var s_amount5 = document.getElementById("s_amount5").value;



var a_range1 = document.getElementById("a_range1").value;
var a_range2 = document.getElementById("a_range2").value;
var a_range3 = document.getElementById("a_range3").value;
var a_range4 = document.getElementById("a_range4").value;
var a_range5 = document.getElementById("a_range5").value;
var a_amount1 = document.getElementById("a_amount1").value;
var a_amount2 = document.getElementById("a_amount2").value;
var a_amount3 = document.getElementById("a_amount3").value;
var a_amount4 = document.getElementById("a_amount4").value;
var a_amount5 = document.getElementById("a_amount5").value;

var e_range1 = document.getElementById("e_range1").value;
var e_range2 = document.getElementById("e_range2").value;
var e_range3 = document.getElementById("e_range3").value;
var e_range4 = document.getElementById("e_range4").value;
var e_range5 = document.getElementById("e_range5").value;
var e_amount1 = document.getElementById("e_amount1").value;
var e_amount2 = document.getElementById("e_amount2").value;
var e_amount3 = document.getElementById("e_amount3").value;
var e_amount4 = document.getElementById("e_amount4").value;
var e_amount5 = document.getElementById("e_amount5").value;

var cur = document.getElementById("currency").value;
var cgcls =  document.getElementById("chargeclass").value;
var availgroup = document.getElementById("availgroup").value;
var tier = document.getElementById("Tier").value;
var rangevali  = document.getElementById("rangevali").value;
var frequency= document.getElementById("freq").value;
var sms= document.getElementById("sms_Alert").checked;

var email= document.getElementById("email_Alert").checked;
var app= document.getElementById("app_Alert").checked;

var fee= document.getElementById("F").checked;
var per_txn= document.getElementById("P").checked;


var sep_charge = document.getElementById("separatecharges").checked;
if($('input[name="separatecharges"]').prop("checked") == true){


	if((sep_charge == true) && (sms == false && email == false && app == false))
	{
	  alert("Please select atleast one media");
	   return false;

	}
	/* if((sep_charge == false) && (sms == true || email == true || app == true))
	{
	  alert("Please select SeparateCharges");
	   return false;

	}
	if((sep_charge == false) && (sms == false && email == false && app == false))
	{
	  alert("Please Select SeparateCharges First And Then Select Atleast One Media");
	   return false;

	} */

}
else{
	if((sep_charge == false) && (sms == false && email == false && app == false))
	{
	  alert("Please select atleast one media");
	   return false;

	}
}


if(frequency == "")
{
alert("Frequency is mandatory");
return false;

}



if(cur == "")
	{
	alert("Currency is mandatory");
	return false;

	}
var chargetype = $("#chargetype option:selected").val();
var chargebasis = $("#chargebasis option:selected").val();
if(chargebasis == ''){
	alert("Charge basis is mandatory");
	return false;
}
if(chargetype == ''){
	alert("Charge type is mandatory");
	return false;
}

else if(rangevali == "error")
	{
	alert("For tier based charge, range has to be ascending");
	return false;
	}
/*else if (availgroup === cgcls)
{
	alert("hello");
document.getElementById("error").innerHTML = "Charge Class already exists";
return false;
}*/


if($('input[name="separatecharges"]').prop("checked") == true){
	if(sms == true)
		{
		/*alert("hello1");*/
if((s_range1 == "" && s_amount1 == "") && (s_range2 == "" && s_amount2 == "") && (s_range3 == "" && s_amount3 == "") && (s_range4 == "" && s_amount4 == "") && (s_range5 == "" && s_amount5 == "")  )
{
	alert("Range and amount is mandatory");
	return false;
	}

else if((s_range1 != "" && s_amount1 == "") )
	{
	/*alert("hello2");*/
	document.getElementById("s_amount1").required = true;
	document.getElementById('seperaterequired').value = "disable";
	return true;
	}
else if((s_range2 != "" && s_amount2 == "") )
{
document.getElementById("s_amount2").required = true;
document.getElementById("seperaterequired").value = "disable";
return true;
}
else if((s_range3 != "" && s_amount3 == "") )
{
document.getElementById("s_amount3").required = true;
document.getElementById("seperaterequired").value = "disable";
return true;
}
else if((s_range4 != "" && s_amount4 == "") )
{
document.getElementById("s_amount4").required = true;
document.getElementById("seperaterequired").value = "disable";
return true;
}
else if((s_range5 != "" && s_amount5 == "") )
{
document.getElementById("s_amount5").required = true;
document.getElementById("seperaterequired").value = "disable";
return true;
}

else if((s_range1 == "" && s_amount1 != "") )
{
document.getElementById("s_range1").required = true;
document.getElementById("seperaterequired").value = "disable";
return true;
}
else if((s_range2 == "" && s_amount2 != "") )
{
document.getElementById("s_range2").required = true;
document.getElementById("seperaterequired").value = "disable";
return true;
}
else if((s_range3 == "" && s_amount3 != "") )
{
document.getElementById("s_range3").required = true;
document.getElementById("seperaterequired").value = "disable";
return true;
}
else if((s_range4 == "" && s_amount4 != "") )
{
document.getElementById("s_range4").required = true;
document.getElementById("seperaterequired").value = "disable";
return true;
}
else if((s_range5 == "" && s_amount5 != "") )
{
document.getElementById("s_range5").required = true;
document.getElementById("seperaterequired").value = "disable";
return true;
}
else if((s_range2 != "" && s_amount2 != "") && (s_range1 == ""))
{
	document.getElementById("s_range1").required = true;
	document.getElementById("seperaterequired").value = "disable";
	return true;

}
else if((s_range3 != "" && s_amount3 != "") && (s_range2 == ""))
 {
	document.getElementById("s_range2").required = true;
	document.getElementById("seperaterequired").value = "disable";
	return true;

 }
else if((s_range4 != "" && s_amount4 != "") && (s_range3 == ""))
{
document.getElementById("s_range3").required = true;
document.getElementById("seperaterequired").value = "disable";
return true;

}
else if((s_range5 != "" && s_amount5 != "") && (s_range4 == ""))
{

document.getElementById("s_range4").required = true;
document.getElementById("seperaterequired").value = "disable";
return true;
}
}

	if(email == true)
	{
		if((e_range1 == "" && e_amount1 == "") && (e_range2 == "" && e_amount2 == "") && (e_range3 == "" && e_amount3 == "") && (e_range4 == "" && e_amount4 == "") && (e_range5 == "" && e_amount5 == "")  )
		{
			alert("Range and amount is mandatory");
			return false;
			}

		else if((e_range1 != "" && e_amount1 == "") )
			{
			document.getElementById("e_amount1").required = true;
			document.getElementById("seperaterequired").value = "disable";
			return true;
			}
		else if((e_range2 != "" && e_amount2 == "") )
		{
		document.getElementById("e_amount2").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}
		else if((e_range3 != "" && e_amount3 == "") )
		{
		document.getElementById("e_amount3").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}
		else if((e_range4 != "" && e_amount4 == "") )
		{
		document.getElementById("e_amount4").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}
		else if((e_range5 != "" && e_amount5 == "") )
		{
		document.getElementById("e_amount5").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}

		else if((e_range1 == "" && e_amount1 != "") )
		{
		document.getElementById("e_range1").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}
		else if((e_range2 == "" && e_amount2 != "") )
		{
		document.getElementById("e_range2").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}
		else if((e_range3 == "" && e_amount3 != "") )
		{
		document.getElementById("e_range3").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}
		else if((e_range4 == "" && e_amount4 != "") )
		{
		document.getElementById("e_range4").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}
		else if((e_range5 == "" && e_amount5 != "") )
		{
		document.getElementById("e_range5").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}
		else if((e_range2 != "" && e_amount2 != "") && (e_range1 == ""))
		{
			document.getElementById("e_range1").required = true;
			document.getElementById("seperaterequired").value = "disable";
			return true;

		}
		else if((e_range3 != "" && e_amount3 != "") && (e_range2 == ""))
		 {
			document.getElementById("e_range2").required = true;
			document.getElementById("seperaterequired").value = "disable";
			return true;

		 }
		else if((e_range4 != "" && e_amount4 != "") && (e_range3 == ""))
		{
		document.getElementById("e_range3").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;

		}
		else if((e_range5 != "" && e_amount5 != "") && (e_range4 == ""))
		{

		document.getElementById("e_range4").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}

	}
	if(app == true)
	{
		if((a_range1 == "" && a_amount1 == "") && (a_range2 == "" && a_amount2 == "") && (a_range3 == "" && a_amount3 == "") && (a_range4 == "" && a_amount4 == "") && (a_range5 == "" && a_amount5 == "")  )
		{
			alert("Range and amount is mandatory");
			return false;
			}

		else if((a_range1 != "" && a_amount1 == "") )
			{
			document.getElementById("a_amount1").required = true;
			document.getElementById("seperaterequired").value = "disable";
			return true;
			}
		else if((a_range2 != "" && a_amount2 == "") )
		{
		document.getElementById("a_amount2").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}
		else if((a_range3 != "" && a_amount3 == "") )
		{
		document.getElementById("a_amount3").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}
		else if((a_range4 != "" && a_amount4 == "") )
		{
		document.getElementById("a_amount4").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}
		else if((a_range5 != "" && a_amount5 == "") )
		{
		document.getElementById("a_amount5").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}

		else if((a_range1 == "" && a_amount1 != "") )
		{
		document.getElementById("a_range1").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}
		else if((a_range2 == "" && a_amount2 != "") )
		{
		document.getElementById("a_range2").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}
		else if((a_range3 == "" && a_amount3 != "") )
		{
		document.getElementById("a_range3").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}
		else if((a_range4 == "" && a_amount4 != "") )
		{
		document.getElementById("a_range4").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}
		else if((a_range5 == "" && a_amount5 != "") )
		{
		document.getElementById("a_range5").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}
		else if((a_range2 != "" && a_amount2 != "") && (a_range1 == ""))
		{
			document.getElementById("a_range1").required = true;
			document.getElementById("seperaterequired").value = "disable";
			return true;

		}
		else if((a_range3 != "" && a_amount3 != "") && (a_range2 == ""))
		 {
			document.getElementById("a_range2").required = true;
			document.getElementById("seperaterequired").value = "disable";
			return true;

		 }
		else if((a_range4 != "" && a_amount4 != "") && (a_range3 == ""))
		{
		document.getElementById("a_range3").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;

		}
		else if((a_range5 != "" && a_amount5 != "") && (a_range4 == ""))
		{

		document.getElementById("a_range4").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}
	}
}

else
	{
	if((range1 == "" && amount1 == "") && (range2 == "" && amount2 == "") && (range3 == "" && amount3 == "") && (range4 == "" && amount4 == "") && (range5 == "" && amount5 == "")  )
	{
		alert("Range and amount is mandatory");
		return false;
		}

	else if((range1 != "" && amount1 == "") )
		{
		document.getElementById("amount1").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;
		}
	else if((range2 != "" && amount2 == "") )
	{
	document.getElementById("amount2").required = true;
	document.getElementById("seperaterequired").value = "disable";
	return true;
	}
	else if((range3 != "" && amount3 == "") )
	{
	document.getElementById("amount3").required = true;
	document.getElementById("seperaterequired").value = "disable";
	return true;
	}
	else if((range4 != "" && amount4 == "") )
	{
	document.getElementById("amount4").required = true;
	document.getElementById("seperaterequired").value = "disable";
	return true;
	}
	else if((range5 != "" && amount5 == "") )
	{
	document.getElementById("amount5").required = true;
	document.getElementById("seperaterequired").value = "disable";
	return true;
	}

	else if((range1 == "" && amount1 != "") )
	{
	document.getElementById("range1").required = true;
	document.getElementById("seperaterequired").value = "disable";
	return true;
	}
	else if((range2 == "" && amount2 != "") )
	{
	document.getElementById("range2").required = true;
	document.getElementById("seperaterequired").value = "disable";
	return true;
	}
	else if((range3 == "" && amount3 != "") )
	{
	document.getElementById("range3").required = true;
	document.getElementById("seperaterequired").value = "disable";
	return true;
	}
	else if((range4 == "" && amount4 != "") )
	{
	document.getElementById("range4").required = true;
	document.getElementById("seperaterequired").value = "disable";
	return true;
	}
	else if((range5 == "" && amount5 != "") )
	{
	document.getElementById("range5").required = true;
	document.getElementById("seperaterequired").value = "disable";
	return true;
	}
	else if((range2 != "" && amount2 != "") && (range1 == ""))
	{
		document.getElementById("range1").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;

	}
	else if((range3 != "" && amount3 != "") && (range2 == ""))
	 {
		document.getElementById("range2").required = true;
		document.getElementById("seperaterequired").value = "disable";
		return true;

	 }
	else if((range4 != "" && amount4 != "") && (range3 == ""))
	{
	document.getElementById("range3").required = true;
	document.getElementById("seperaterequired").value = "disable";
	return true;

	}
	else if((range5 != "" && amount5 != "") && (range4 == ""))
	{

	document.getElementById("range4").required = true;
	document.getElementById("seperaterequired").value = "disable";
	return true;

	}
	}



}

$(document).ready(function(){
	$("#range1").keyup(function(){
		var value = $("#chargetype option:selected").val();
		//alert(value);
			if(value == "T") {
				//alert("hello");
		 var ran1  = document.getElementById("range1").value;
		 var ran2 = document.getElementById("range2").value;
		 if(ran2 != "" && ran1 != "")
			 {
		 if(Number(ran2) > Number(ran1))
			 {

			 document.getElementById("range2").style.color = "black";
			 document.getElementById("rangevali").value = "";


			 }
		 else
			 {

			 document.getElementById("range1").style.color = "red";
			 document.getElementById("rangevali").value = "error";

			 }
			 }

		 return true;
			}
	});
	$("#range2").keyup(function(){
		var value = $("#chargetype option:selected").val();
		if(value == "T") {
		var ran2 = document.getElementById("range2").value;
		 var ran1  = document.getElementById("range1").value;
		 var ran3  = document.getElementById("range3").value;

		 var rem = (Number(ran2)+Number(ran1))/2;

		 if(ran2 != "" && ran1 != "")
			 {

		 if(Number(rem) > Number(ran1))
			 {
			document.getElementById("rangevali").value = "";
			 document.getElementById("range2").style.color = "black";

			 }
		 else
			 {
			document.getElementById("rangevali").value = "error";
			 document.getElementById("range2").style.color = "red";
			 }
			 }
		 if(ran2 != "" && ran3 != "")
		 {
	 if(Number(ran3) > Number(ran2))
		 {

		 document.getElementById("range3").style.color = "black";
		 document.getElementById("rangevali").value = "";
		}
	 else
		 {

		 document.getElementById("range3").style.color = "red";
		 document.getElementById("rangevali").value = "error";

		 }
		 }
		 return true;
		}
	});
	$("#range3").keyup(function(){
		var value = $("#chargetype option:selected").val();
		if(value == "T") {
		var ran2 = document.getElementById("range2").value;
		 var ran3  = document.getElementById("range3").value;
		 var ran4 = document.getElementById("range4").value;
		 var rem = (Number(ran2)+Number(ran3))/2;
		 if(ran2 != "" && ran3 != "")
			 {
		 if(Number(rem) > Number(ran2))
			 {
			document.getElementById("rangevali").value = "";
			 document.getElementById("range3").style.color = "black";


			 }
		 else
			 {
			 document.getElementById("rangevali").value = "error";
			 document.getElementById("range3").style.color = "red";

			 }
			 }
		 if(ran4 != "" && ran3 != "")
		 {
	 if(Number(ran4) > Number(ran3))
		 {

		 document.getElementById("range4").style.color = "black";
		 document.getElementById("rangevali").value = "";
		}
	 else
		 {

		 document.getElementById("range4").style.color = "red";
		 document.getElementById("rangevali").value = "error";

		 }
		 }
		 return true;

		}
	});
	$("#range4").keyup(function(){
		var value = $("#chargetype option:selected").val();
		if(value == "T") {
	var ran3 = document.getElementById("range3").value;
		 var ran4  = document.getElementById("range4").value;
		 var ran5 = document.getElementById("range5").value;
		 var rem = (Number(ran3)+Number(ran4))/2;
		 if(ran3 != "" && ran4 != "")
			 {

		 if(Number(rem) > Number(ran3))
			 {

			document.getElementById("rangevali").value = "";
			 document.getElementById("range4").style.color = "black";


			 }
		 else
			 {

			 document.getElementById("rangevali").value = "error";
			 document.getElementById("range4").style.color = "red";

			 }
			 }
		 if(ran4 != "" && ran5 != "")
		 {
	 if(Number(ran5) > Number(ran4))
		 {

		 document.getElementById("range5").style.color = "black";
		 document.getElementById("rangevali").value = "";
		}
	 else
		 {

		 document.getElementById("range5").style.color = "red";
		 document.getElementById("rangevali").value = "error";

		 }
		 }
		 return true;

		}
	});
	$("#range5").keyup(function(){
		var value = $("#chargetype option:selected").val();
		if(value == "T") {
		var ran5 = document.getElementById("range5").value;
		 var ran4  = document.getElementById("range4").value;
		 var rem = (Number(ran5)+Number(ran4))/2;
		 if(ran5 != "" && ran4 != "")
			 {

		 if(Number(rem) > Number(ran4))
			 {
			 document.getElementById("range5").style.color = "black";

			 }
		 else
			 {
			 document.getElementById("range5").style.color = "red";
			 }
			 }
		return true;
		}
	});
$("#s_range1").keyup(function(){
	var value = $("#chargetype option:selected").val();
	if(value == "T") {
 var s_ran1  = document.getElementById("s_range1").value;
 var s_ran2 = document.getElementById("s_range2").value;
 if(s_ran2 != "" && s_ran1 != "")
	 {
 if(Number(s_ran2) > Number(s_ran1))
	 {

	 document.getElementById("s_range2").style.color = "black";
	 document.getElementById("rangevali").value = "";


	 }
 else
	 {

	 document.getElementById("s_range1").style.color = "red";
	 document.getElementById("rangevali").value = "error";

	 }
	 }

 return true;
	}
});
$("#s_range2").keyup(function(){
	var value = $("#chargetype option:selected").val();
	if(value == "T") {
var s_ran2 = document.getElementById("s_range2").value;
 var s_ran1  = document.getElementById("s_range1").value;
 var s_ran3  = document.getElementById("s_range3").value;

 var s_rem = (Number(s_ran2)+Number(s_ran1))/2;

 if(s_ran2 != "" && s_ran1 != "")
	 {

 if(Number(s_rem) > Number(s_ran1))
	 {
	document.getElementById("rangevali").value = "";
	 document.getElementById("s_range2").style.color = "black";

	 }
 else
	 {
	document.getElementById("rangevali").value = "error";
	 document.getElementById("s_range2").style.color = "red";
	 }
	 }
 if(s_ran2 != "" && s_ran3 != "")
 {
if(Number(s_ran3) > Number(s_ran2))
 {

 document.getElementById("s_range3").style.color = "black";
 document.getElementById("rangevali").value = "";
}
else
 {

 document.getElementById("s_range3").style.color = "red";
 document.getElementById("rangevali").value = "error";

 }
 }
 return true;
}
});
$("#s_range3").keyup(function(){
	var value = $("#chargetype option:selected").val();
	if(value == "T") {
var s_ran2 = document.getElementById("s_range2").value;
 var s_ran3  = document.getElementById("s_range3").value;
 var s_ran4 = document.getElementById("s_range4").value;
 var s_rem = (Number(s_ran2)+Number(s_ran3))/2;
 if(s_ran2 != "" && s_ran3 != "")
	 {
 if(Number(s_rem) > Number(s_ran2))
	 {
	document.getElementById("rangevali").value = "";
	 document.getElementById("s_range3").style.color = "black";


	 }
 else
	 {
	 document.getElementById("rangevali").value = "error";
	 document.getElementById("s_range3").style.color = "red";

	 }
	 }
 if(s_ran4 != "" && s_ran3 != "")
 {
if(Number(s_ran4) > Number(s_ran3))
 {

 document.getElementById("s_range4").style.color = "black";
 document.getElementById("rangevali").value = "";
}
else
 {

 document.getElementById("s_range4").style.color = "red";
 document.getElementById("rangevali").value = "error";

 }
 }
 return true;

}
});
$("#s_range4").keyup(function(){
	var value = $("#chargetype option:selected").val();
	if(value == "T") {
var s_ran3 = document.getElementById("s_range3").value;
 var s_ran4  = document.getElementById("s_range4").value;
 var s_ran5 = document.getElementById("s_range5").value;
 var s_rem = (Number(s_ran3)+Number(s_ran4))/2;
 if(s_ran3 != "" && s_ran4 != "")
	 {

 if(Number(s_rem) > Number(s_ran3))
	 {

	document.getElementById("rangevali").value = "";
	 document.getElementById("s_range4").style.color = "black";


	 }
 else
	 {

	 document.getElementById("rangevali").value = "error";
	 document.getElementById("s_range4").style.color = "red";

	 }
	 }
 if(s_ran4 != "" && s_ran5 != "")
 {
if(Number(s_ran5) > Number(s_ran4))
 {

 document.getElementById("s_range5").style.color = "black";
 document.getElementById("rangevali").value = "";
}
else
 {

 document.getElementById("s_range5").style.color = "red";
 document.getElementById("rangevali").value = "error";

 }
 }
 return true;

}
});
$("#s_range5").keyup(function(){
	var value = $("#chargetype option:selected").val();
	if(value == "T") {
var s_ran5 = document.getElementById("s_range5").value;
 var s_ran4  = document.getElementById("s_range4").value;
 var s_rem = (Number(s_ran5)+Number(s_ran4))/2;
 if(s_ran5 != "" && s_ran4 != "")
	 {

 if(Number(s_rem) > Number(s_ran4))
	 {
	 document.getElementById("s_range5").style.color = "black";

	 }
 else
	 {
	 document.getElementById("s_range5").style.color = "red";
	 }
	 }
return true;
}
});

$("#e_range1").keyup(function(){
	var value = $("#chargetype option:selected").val();
	if(value == "T") {
 var e_ran1  = document.getElementById("e_range1").value;
 var e_ran2 = document.getElementById("e_range2").value;
 if(e_ran2 != "" && e_ran1 != "")
	 {
 if(Number(e_ran2) > Number(e_ran1))
	 {

	 document.getElementById("e_range2").style.color = "black";
	 document.getElementById("rangevali").value = "";


	 }
 else
	 {

	 document.getElementById("e_range1").style.color = "red";
	 document.getElementById("rangevali").value = "error";

	 }
	 }

 return true;
	}
});
$("#e_range2").keyup(function(){
	var value = $("#chargetype option:selected").val();
	if(value == "T") {
var e_ran2 = document.getElementById("e_range2").value;
 var e_ran1  = document.getElementById("e_range1").value;
 var e_ran3  = document.getElementById("e_range3").value;

 var e_rem = (Number(e_ran2)+Number(e_ran1))/2;

 if(e_ran2 != "" && e_ran1 != "")
	 {

 if(Number(e_rem) > Number(e_ran1))
	 {
	document.getElementById("rangevali").value = "";
	 document.getElementById("e_range2").style.color = "black";

	 }
 else
	 {
	document.getElementById("rangevali").value = "error";
	 document.getElementById("e_range2").style.color = "red";
	 }
	 }
 if(e_ran2 != "" && e_ran3 != "")
 {
if(Number(e_ran3) > Number(e_ran2))
 {

 document.getElementById("e_range3").style.color = "black";
 document.getElementById("rangevali").value = "";
}
else
 {

 document.getElementById("e_range3").style.color = "red";
 document.getElementById("rangevali").value = "error";

 }
 }
 return true;
}
});
$("#e_range3").keyup(function(){
	var value = $("#chargetype option:selected").val();
	if(value == "T") {
var e_ran2 = document.getElementById("e_range2").value;
 var e_ran3  = document.getElementById("e_range3").value;
 var e_ran4 = document.getElementById("e_range4").value;
 var e_rem = (Number(e_ran2)+Number(e_ran3))/2;
 if(e_ran2 != "" && e_ran3 != "")
	 {
 if(Number(e_rem) > Number(e_ran2))
	 {
	document.getElementById("rangevali").value = "";
	 document.getElementById("e_range3").style.color = "black";


	 }
 else
	 {
	 document.getElementById("rangevali").value = "error";
	 document.getElementById("e_range3").style.color = "red";

	 }
	 }
 if(e_ran4 != "" && e_ran3 != "")
 {
if(Number(e_ran4) > Number(e_ran3))
 {

 document.getElementById("e_range4").style.color = "black";
 document.getElementById("rangevali").value = "";
}
else
 {

 document.getElementById("e_range4").style.color = "red";
 document.getElementById("rangevali").value = "error";

 }
 }
 return true;

}
});
$("#e_range4").keyup(function(){
	var value = $("#chargetype option:selected").val();
	if(value == "T") {
var e_ran3 = document.getElementById("e_range3").value;
 var e_ran4  = document.getElementById("e_range4").value;
 var e_ran5 = document.getElementById("e_range5").value;
 var e_rem = (Number(e_ran3)+Number(e_ran4))/2;
 if(e_ran3 != "" && e_ran4 != "")
	 {

 if(Number(e_rem) > Number(e_ran3))
	 {

	document.getElementById("rangevali").value = "";
	 document.getElementById("e_range4").style.color = "black";


	 }
 else
	 {

	 document.getElementById("rangevali").value = "error";
	 document.getElementById("e_range4").style.color = "red";

	 }
	 }
 if(e_ran4 != "" && e_ran5 != "")
 {
if(Number(e_ran5) > Number(e_ran4))
 {

 document.getElementById("e_range5").style.color = "black";
 document.getElementById("rangevali").value = "";
}
else
 {

 document.getElementById("e_range5").style.color = "red";
 document.getElementById("rangevali").value = "error";

 }
 }
 return true;

}
});
$("#e_range5").keyup(function(){
	var value = $("#chargetype option:selected").val();
	if(value == "T") {
var e_ran5 = document.getElementById("e_range5").value;
 var e_ran4  = document.getElementById("e_range4").value;
 var e_rem = (Number(e_ran5)+Number(e_ran4))/2;
 if(e_ran5 != "" && e_ran4 != "")
	 {

 if(Number(e_rem) > Number(e_ran4))
	 {
	 document.getElementById("e_range5").style.color = "black";

	 }
 else
	 {
	 document.getElementById("e_range5").style.color = "red";
	 }
	 }
return true;
}
});

$("#a_range1").keyup(function(){
	var value = $("#chargetype option:selected").val();
	if(value == "T") {
 var a_ran1  = document.getElementById("a_range1").value;
 var a_ran2 = document.getElementById("a_range2").value;
 if(a_ran2 != "" && a_ran1 != "")
	 {
 if(Number(a_ran2) > Number(a_ran1))
	 {

	 document.getElementById("a_range2").style.color = "black";
	 document.getElementById("rangevali").value = "";


	 }
 else
	 {

	 document.getElementById("a_range1").style.color = "red";
	 document.getElementById("rangevali").value = "error";

	 }
	 }

 return true;
	}
});
$("#a_range2").keyup(function(){
	var value = $("#chargetype option:selected").val();
	if(value == "T") {
var a_ran2 = document.getElementById("a_range2").value;
 var a_ran1  = document.getElementById("a_range1").value;
 var a_ran3  = document.getElementById("a_range3").value;

 var a_rem = (Number(a_ran2)+Number(a_ran1))/2;

 if(a_ran2 != "" && a_ran1 != "")
	 {

 if(Number(a_rem) > Number(a_ran1))
	 {
	document.getElementById("rangevali").value = "";
	 document.getElementById("a_range2").style.color = "black";

	 }
 else
	 {
	document.getElementById("rangevali").value = "error";
	 document.getElementById("a_range2").style.color = "red";
	 }
	 }
 if(a_ran2 != "" && a_ran3 != "")
 {
if(Number(a_ran3) > Number(a_ran2))
 {

 document.getElementById("a_range3").style.color = "black";
 document.getElementById("rangevali").value = "";
}
else
 {

 document.getElementById("a_range3").style.color = "red";
 document.getElementById("rangevali").value = "error";

 }
 }
 return true;
}
});
$("#a_range3").keyup(function(){
	var value = $("#chargetype option:selected").val();
	if(value == "T") {
var a_ran2 = document.getElementById("a_range2").value;
 var a_ran3  = document.getElementById("a_range3").value;
 var a_ran4 = document.getElementById("a_range4").value;
 var a_rem = (Number(a_ran2)+Number(a_ran3))/2;
 if(a_ran2 != "" && a_ran3 != "")
	 {
 if(Number(a_rem) > Number(a_ran2))
	 {
	document.getElementById("rangevali").value = "";
	 document.getElementById("a_range3").style.color = "black";


	 }
 else
	 {
	 document.getElementById("rangevali").value = "error";
	 document.getElementById("a_range3").style.color = "red";

	 }
	 }
 if(a_ran4 != "" && a_ran3 != "")
 {
if(Number(a_ran4) > Number(a_ran3))
 {

 document.getElementById("a_range4").style.color = "black";
 document.getElementById("rangevali").value = "";
}
else
 {

 document.getElementById("a_range4").style.color = "red";
 document.getElementById("rangevali").value = "error";

 }
 }
 return true;

}
});
$("#a_range4").keyup(function(){
	var value = $("#chargetype option:selected").val();
	if(value == "T") {
var a_ran3 = document.getElementById("a_range3").value;
 var a_ran4  = document.getElementById("a_range4").value;
 var a_ran5 = document.getElementById("a_range5").value;
 var a_rem = (Number(a_ran3)+Number(a_ran4))/2;
 if(a_ran3 != "" && a_ran4 != "")
	 {

 if(Number(a_rem) > Number(a_ran3))
	 {

	document.getElementById("rangevali").value = "";
	 document.getElementById("a_range4").style.color = "black";


	 }
 else
	 {

	 document.getElementById("rangevali").value = "error";
	 document.getElementById("a_range4").style.color = "red";

	 }
	 }
 if(a_ran4 != "" && a_ran5 != "")
 {
if(Number(a_ran5) > Number(a_ran4))
 {

 document.getElementById("a_range5").style.color = "black";
 document.getElementById("rangevali").value = "";
}
else
 {

 document.getElementById("a_range5").style.color = "red";
 document.getElementById("rangevali").value = "error";

 }
 }
 return true;

}
});
$("#a_range5").keyup(function(){
	var value = $("#chargetype option:selected").val();
	if(value == "T") {
var a_ran5 = document.getElementById("a_range5").value;
 var a_ran4  = document.getElementById("a_range4").value;
 var a_rem = (Number(a_ran5)+Number(a_ran4))/2;
 if(a_ran5 != "" && a_ran4 != "")
	 {

 if(Number(a_rem) > Number(a_ran4))
	 {
	 document.getElementById("a_range5").style.color = "black";

	 }
 else
	 {
	 document.getElementById("a_range5").style.color = "red";
	 }
	 }
return true;
}
});
});
