<%@ page import="java.sql.*" %>
<%@ page import="com.apptwo.dao.*" %>
<%@ page import="com.apptwo.bean.*" %>
<%@ page import="java.util.*" %>
<%
if(session.getAttribute("administrator")==null)
{
%>
<jsp:forward page='/index.jsp' />
<%
return;
}
String name=request.getParameter("name");
if(name==null)
{
%>
<jsp:forward page='/getSubjectAddForm' />
<%
return;
}
/*
1) trim name and check length, if 0 or exceeds 50
	forward to subject master add form
1.5) check if ds exists in application scope
		if not include setup subjects
2) check if the subject exists in data structure
		if yes, then set formError and
		forward to subject master add form
3) establish connection with db
4) create prepared statement
5) fire statement
6) extract alloted code 6.5) close prepared statement and connection and result set
7) create subject bean, populate it with data
8) insert subject bean in data structure
9) ?????????
*/

name=name.trim();
if(name.length()==0)
{
request.setAttribute("formError","Name required");
%>
<jsp:forward page='/getSubjectMasterAddForm' />
<%
return;
}
if(name.length()>50)
{
request.setAttribute("formError","Name cannot exceed 50 characters");
%>
<jsp:forward page='/getSubjectMasterAddForm' />
<%
return;
}
Vector<SubjectBean> subjects; 
subjects=(Vector<SubjectBean>)application.getAttribute("subjects");
if(subjects==null)
{
%> 
<jsp:include page='/WEB-INF/admin/unmapped/SetupSubjects.jsp' />
<%subjects=(Vector<SubjectBean>)application.getAttribute("subjects");
}
SubjectBean subjectBean;
subjectBean=new SubjectBean(0,name);
int index=Collections.binarySearch(subjects,subjectBean);
if(index>=0)
{
request.setAttribute("formError",name+" exists.");
%>
<jsp:forward page='/getSubjectMasterAddForm' />
<%
return;
}
Connection connection=DAOConnection.getConnection();
PreparedStatement preparedStatement; 
preparedStatement=connection.prepareStatement("insert into subject (name) values (?)",Statement.RETURN_GENERATED_KEYS);
preparedStatement.setString(1,name);
preparedStatement.executeUpdate(); 
ResultSet resultSet=preparedStatement.getGeneratedKeys();
resultSet.next();
int code=resultSet.getInt(1);
resultSet.close();
preparedStatement.close();
connection.close();
subjectBean.setCode(code);
subjects.add(-(index+1),subjectBean);
%>
<jsp:forward page='/subjectMaster'> 	
<jsp:param name='subjectToSearch' value='<%=name%>' />
</jsp:forward>