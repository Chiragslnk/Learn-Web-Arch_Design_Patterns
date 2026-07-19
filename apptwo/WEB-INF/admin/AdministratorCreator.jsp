<%@ page import="java.sql.*" %>
<%@ page import="com.apptwo.dao.*" %>
<%@ page import="java.security.*" %>
<%@ page import="java.util.*" %>
<%@ page import="java.nio.charset.*" %>
<%
// ideally server side checks are required,
// but I am not doing it
String formId=request.getParameter("formId");
if(formId==null)
{
request.setAttribute("message","Unable to process request");
request.setAttribute("messageActionPath","index.jsp");
%>
<jsp:forward page='/WEB-INF/admin/AdministratorMessage.jsp'/>
<%
}
String sessionFormId=(String)session.getAttribute(formId);
if(sessionFormId==null)
{
request.setAttribute("message","Form resubmission not allow");
request.setAttribute("messageActionPath","kachumber.jsp");
%>
<jsp:forward page='/WEB-INF/admin/AdministratorMessage.jsp'/>
<%
}
session.removeAttribute(formId);
String username=request.getParameter("username");
String password=request.getParameter("password");
String name=request.getParameter("name");
try
{
Connection connection=DAOConnection.getConnection();
PreparedStatement preparedStatement; 
preparedStatement=connection.prepareStatement("select count(*) as cnt from administrator where username=?");
preparedStatement.setString(1,username);
ResultSet resultSet;
resultSet=preparedStatement.executeQuery();
resultSet.next();
int cnt=resultSet.getInt("cnt");
resultSet.close();
preparedStatement.close();
if(cnt>0)
{
connection.close(); 
request.setAttribute("formError","Administrator already exists");
request.setAttribute("name",name);
request.setAttribute("username",username);
%> 
<jsp:forward page='/WEB-INF/admin/CreateAdministratorForm.jsp'/>
<%
return;
}
String encryptedPassword; 
MessageDigest messageDigest=MessageDigest.getInstance("SHA-256"); // getInstance is a factory method 
byte[] encodedHash=messageDigest.digest(password.getBytes(StandardCharsets.UTF_8)); 
encryptedPassword=Base64.getEncoder().encodeToString(encodedHash); 
preparedStatement=connection.prepareStatement("insert into administrator values (?,?,?)");
preparedStatement.setString(1,username);
preparedStatement.setString(2,name);
preparedStatement.setString(3,encryptedPassword);
preparedStatement.executeUpdate();
preparedStatement.close();
connection.close();
request.setAttribute("message","Administrator created"); 
request.setAttribute("messageActionPath","kachumber00.jsp");
%> 
<jsp:forward page='/WEB-INF/admin/AdministratorMessage.jsp'/>
<%
return;
}catch(Exception exception)
{
request.setAttribute("formError","Unable to create administrator right now");
request.setAttribute("name",name);
request.setAttribute("username",username);
%> 
<jsp:forward page='/WEB-INF/admin/CreateAdministratorForm.jsp'/>
return;
<%
}
%>