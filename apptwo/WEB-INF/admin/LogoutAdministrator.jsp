<%
if(session.getAttribute("administrator")==null)
{
%>
<jsp:forward page='/index.jsp' />
<%
return;
}
session.removeAttribute("administrator"); 
request.setAttribute("message","You have been logged out"); 
request.setAttribute("messageActionPath","index.jsp");
%> 
<jsp:forward page='/WEB-INF/admin/AdministratorMessage.jsp' />