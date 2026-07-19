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
String codeString=request.getParameter("code");
if(codeString==null)
{
%>
<jsp:forward page='/subjectMaster' />
<%
return;
}
codeString=codeString.trim();
int code;
try
{
code=Integer.parseInt(codeString); 
}catch(NumberFormatException numberFormatException)
{
%>
<jsp:forward page='/subjectMaster' />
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
Map<Integer,SubjectBean> subjectsMap=(Map<Integer,SubjectBean>application.getAttribute("subjectsMap");
/*
extract page number using request.getParameter
*/
SubjectBean subjectBean=subjectsMap.get(code);
if(subjectBean==null)
{
/*
forward request to subject master but make sure that,
with request you need to send pageNumber using the
param tag concept
*/
}
/*
establish connection
prepare Statement
delete from subject where code=?
replace ? with code
fire sql
close resources binary search to search subjectBean.getName() in subjects
 and remove it from vector
	and
 subjectsMap.remove(code)
forward request to subject master but make sure that,
with request you need to send pageNumber using the
param tag concept
*/
%>