<!DOCTYPE HTML>
<html lang='en'>
<head>
<title>Application two</title>
<script>
function validateForm(frm)
{
var username=frm.username.value.trim();
var password=frm.password.value.trim();
var isValid=true;
if(username.length==0)
{
document.getElementById("usernameErrorSection").innerHTML="Required";
isValid=false;
}
if(password.length==0)
{
document.getElementById("passwordErrorSection").innerHTML="Required";
isValid=false;
}
return isValid;
}
</script>
</head>
<body>
<h1>Administrator</h1> 
<span style='color:red'>${formError}</span><br>
<form action='/apptwo/authenticateAdministrator' onsubmit='return validateForm(this)'>
<table border='0'>
<tr>
<td>
Username
</td>
<td>
<input type='text' id='username' name='username'>
</td>
<td> 
<span id='usernameErrorSection' style='color:darkred'></span>
</td>
</tr>
<tr>
<td>
Password
</td>
<td> 
<input type='password' id='password' name='password'>
</td>
<td> 
<span id='passwordErrorSection' style='color:darkred'></span>
</td>
</tr>
<tr>
<td colspan='2' align='center'>
<div style="text-align: left;">
<button type="submit">Login</button>
</div>
</td>
<td>
</td>
</tr>
</table>
</form>
</body>
</html>