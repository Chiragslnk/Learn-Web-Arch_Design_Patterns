<%@ page import="java.sql.*" %>
<%@ page import="com.apptwo.dao.*" %>
<%@ page import="com.apptwo.bean.*" %>
<%@ page import="java.util.*" %>
<%
Vector<SubjectBean> subjects=null;
try
{
subjects=new Vector<SubjectBean>();
Connection connection;
connection=DAOConnection.getConnection();
Statement statement;
statement=connection.createStatement();
ResultSet resultSet; 
resultSet=statement.executeQuery("select * From subject order by name");
int code;
String name;
SubjectBean subjectBean;
while(resultSet.next())
{
code=resultSet.getInt("code");
name=resultSet.getString("name").trim();
subjectBean=new SubjectBean(code,name);
subjects.add(subjectBean);
}
resultSet.close();
statement.close();
connection.close();
Collections.sort(subjects);
application.setAttribute("subjects",subjects);
}catch(Exception exception)
{
System.out.println(exception);
}
%>