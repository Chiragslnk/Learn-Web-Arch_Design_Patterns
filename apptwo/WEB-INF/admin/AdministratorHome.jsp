<%
// backdoor entry check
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
</head>
<body>
<h1>Administrator Home</h1> 
<jsp:include page='/WEB-INF/admin/unmapped/AdministratorTopPanel.jsp' />
<br/>
<br/> 
<a href='/apptwo/getAdministratorCreationForm'>Create Administrator</a>
<br/> 
<a href='/apptwo/subjectMaster'>Subject Master</a><br/>
</body>
</html>