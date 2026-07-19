<%@ page import="java.sql.*" %>
<%@ page import="com.apptwo.dao.*" %>
<%@ page import="java.util.*" %>
<%
String name=request.getParameter("name");
if(name==null)
{
%>
<jsp:forward page='/getSubjectAddForm' />
<%
return;
}
%>