<%@ page import='java.sql.*' %>
<%@ page import='com.apptwo.dao.*' %>
<%
int cnt=0;
try
{
Connection connection;
connection=DAOConnection.getConnection();
Statement statement;
statement=connection.createStatement();
ResultSet resultSet; 
resultSet=statement.executeQuery("select count(*) as cc from administrator");
resultSet.next();
cnt=resultSet.getInt("cc");
resultSet.close();
statement.close();
connection.close();
}catch(Exception e)
{
System.out.println(e);
}
if(cnt==0)
{
request.setAttribute("kachumber00","xwf23r");
%> 
<jsp:forward page='/WEB-INF/admin/CreateAdministratorForm.jsp' />
<%
}
else
{
%> 
<jsp:forward page='/WEB-INF/admin/AdministratorLoginForm.jsp' />
<%
}
%>