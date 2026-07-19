<%@ page import="java.sql.*" %>
<%@ page import="com.apptwo.dao.*" %>
<%@ page import="com.apptwo.bean.*" %>
<%@ page import="java.security.*" %>
<%@ page import="java.util.*" %>
<%@ page import="java.nio.charset.*" %>
<%
String username=request.getParameter("username");
String password=request.getParameter("password");
try
{
Connection connection=DAOConnection.getConnection();
PreparedStatement preparedStatement; 
preparedStatement=connection.prepareStatement("select name,password from administrator where username=?");
preparedStatement.setString(1,username);
ResultSet resultSet;
resultSet=preparedStatement.executeQuery();
if(resultSet.next()==false)
{
resultSet.close();
preparedStatement.close();
connection.close(); 
request.setAttribute("formError","Invalid username/password");
%> 
<jsp:forward page='/WEB-INF/admin/AdministratorLoginForm.jsp' />
<%
return;
}
String dbName=resultSet.getString("name").trim(); 
String dbPassword=resultSet.getString("password").trim();
resultSet.close();
preparedStatement.close();
connection.close();
String encryptedPassword; 
MessageDigest messageDigest=MessageDigest.getInstance("SHA-256"); // getInstance is a factory method 
byte[] encodedHash=messageDigest.digest(password.getBytes(StandardCharsets.UTF_8)); encryptedPassword=Base64.getEncoder().encodeToString(encodedHash);
if(dbPassword.equals(encryptedPassword)==false)
{
request.setAttribute("formError","Invalid username/password");
%> 
<jsp:forward page='/WEB-INF/admin/AdministratorLoginForm.jsp' />
<%
return;
}
// credentials are valid
AdministratorBean administratorBean;
administratorBean=new AdministratorBean();
administratorBean.setName(dbName);
administratorBean.setUsername(username);
administratorBean.setPassword(dbPassword); 
session.setAttribute("administrator",administratorBean);
%> 
<jsp:forward page='/WEB-INF/admin/AdministratorHome.jsp' />
<%
}catch(Exception exception)
{
request.setAttribute("formError","Unable to login, right now, try after some time");
%> 
<jsp:forward page='/WEB-INF/admin/AdministratorLoginForm.jsp' />
return;
<%
}
%>