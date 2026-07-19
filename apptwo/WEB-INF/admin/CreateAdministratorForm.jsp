<%
if(request.getAttribute("kachumber00")==null)
{
if(session.getAttribute("administrator")==null)
{
%>
<jsp:forward page='/index.jsp' />
<%>
return;
}
}
%>
<!DOCTYPE HTML>
<html lang='en'>
<head>
<title>Application Two (Administrator)</title>
<script>
function validateForm(frm)
{
var vName=frm.name.value.trim();
var vUsername=frm.username.value.trim();
var vPassword=frm.password.value.trim();
var vRePassword=frm.rePassword.value.trim();
var isValid=true;
if(vName.length==0)
{
isValid=false; 
document.getElementById('nameError').innerHTML='Required';
}
if(vUsername.length==0)
{
isValid=false; 
document.getElementById('usernameError').innerHTML='Required';
}
if(vPassword.length==0)
{
isValid=false; 
document.getElementById('passwordError').innerHTML='Required';
}
if(vRePassword.length==0)
{
isValid=false; 
document.getElementById('rePasswordError').innerHTML='Required';
}
if(vPassword!=vRePassword)
{
isValid=false; 
document.getElementById('rePasswordError').innerHTML='Password not retyped correctly';
}
return isValid;
}
</script>
</head>
<body> 
<jsp:include page='/WEB-INF/admin/unmapped/AdministratorTopPanel.jsp' />
<h1>Create Administrator</h1>
<span style='color:red'>${formError}</span><br/> 
<form method='post' action='/apptwo/createAdministrator' onsubmit='return validateForm(this)'>
<%String formId=java.util.UUID.randomUUID().toString();
session.setAttribute(formId,formId);
%> 
<input type='hidden' name='formId' id='formId' value='<%=formId%>'>
<table>
<tr>
<td>Name</td>
<td> <input type='text' name='name' id='name' maxlength='25' value='${name}'>
<span id='nameError' style='color:darkred'></span>
</td>
</tr>
<tr>
<td>Username</td>
<td> 
<input type='text' name='username' id='username' maxlength='15' value='${username}'> 
<span id='usernameError' style='color:darkred'></span>
</td>
</tr>
<tr>
<td>Password</td>
<td> 
<input type='password' name='password' id='password' maxlength='15'> 
<span id='passwordError' style='color:darkred'></span>
</td>
</tr>
<tr>
<td>Retype Password</td>
<td> 
<input type='password' name='rePassword' id='rePassword' maxlength='15'> 
<span id='rePasswordError' style='color:darkred'></span>
</td>
</tr>
<tr>
<td colspan='2' align='center'>
<button type='submit'>Create administrator</button>
</td>
</tr>
</table>
</form>
<br/>
</body>
</html>