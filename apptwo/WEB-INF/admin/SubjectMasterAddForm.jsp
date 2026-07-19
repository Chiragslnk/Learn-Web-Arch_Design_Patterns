<%@ page import='java.sql.*' %>
<%@ page import='com.apptwo.dao.*' %>
<%@ page import='com.apptwo.bean.*' %>
<%@ page import='java.util.*' %> 
<jsp:include page='/WEB-INF/admin/unmapped/SetupDummyAdministrator.jsp' />
<%
if(session.getAttribute("administrator")==null)
{
%>
<jsp:forward page='/index.jsp' />
<%
return;
}
%>
<!DOCTYPE HTML>
<html lang='en'>
<head>
<title>Application Two (Administrator)</title>
<script>
function cancelClicked()
{
document.getElementById("nameError").innerHTML="";
var vName=document.getElementById("name");
vName.value='';
vName.focus();
}
function validateForm(frm)
{
var nameInputField=document.getElementById("name");
if(nameInputField.value.trim().length==0)
{
document.getElementById("nameError").innerHTML="Required";
nameInputField.focus();
return false;
}
else
{
document.getElementById("nameError").innerHTML="";
return true;
}
}
</script>
</head>
<body> 
<jsp:include page='/WEB-INF/admin/unmapped/AdministratorTopPanel.jsp' />
<br/>
<h1>Add Subject</h1> 
<div id='formError' style='color:red'>${formError}</div>
<form action='/apptwo/addSubject' onsubmit='return validateForm(this)' method='post'>
Subject 
<input type='text' id='name' name='name' maxlength='50' value='${name}'> 
<span id='nameError' style='color:red'></span><br/><br/>
<button type='submit'>Add</button>&nbsp;&nbsp; 
<button type='button' onclick='cancelClicked()'>Cancel</button>
</form>
</body>
</html>