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
PaginationBean paginationBean; 
paginationBean=(PaginationBean)session.getAttribute("paginationBean");
if(paginationBean==null)
{
paginationBean=new PaginationBean(); 
session.setAttribute("paginationBean",paginationBean);
}
int pageSize=paginationBean.getPageSize();
int oldPageSize=pageSize; 
String pageNumberString=request.getParameter("pageNumber"); 
String pageSizeString=request.getParameter("pageSize");
if(pageSizeString!=null)
{
try
{
pageSize=Integer.parseInt(pageSizeString);
paginationBean.setPageSize(pageSize); 
}catch(NumberFormatException numberFormatException)
{
}
}
int pageNumber=1;
if(pageNumberString!=null)
{
try
{
pageNumber=Integer.parseInt(pageNumberString); 
}catch(NumberFormatException numberFormatException)
{
}
}
if(oldPageSize!=pageSize)
{
// adjust the pagenumber so that the records
// that were visibile on the page will still be
// visible, even after changing the pageSize
int oldStartRowIndex;
oldStartRowIndex=(pageNumber-1)*oldPageSize; 
pageNumber=(oldStartRowIndex+pageSize)/pageSize;
}
String subjectToSearch=request.getParameter("subjectToSearch");
String subjectSearchError="";
int subjectIndex=-1; 
if(subjectToSearch!=null && subjectToSearch.trim().length()>=2)
{
Vector<SubjectBean> sb=(Vector<SubjectBean>)application.getAttribute("subjects");
if(sb!=null)
{
subjectToSearch=subjectToSearch.trim().toLowerCase();
int low=0;
int high=sb.size()-1;
int mid;
String vSubject;
while(low<=high)
{
mid=(low+high)/2; 
vSubject=sb.get(mid).getName().trim().toLowerCase();
if(vSubject.startsWith(subjectToSearch))
{
subjectIndex=mid;
break;
}
else
{
if(subjectToSearch.compareTo(vSubject)<0)
{
high=mid-1;
}
else
{
low=mid+1;
}
}
}
if(subjectIndex!=-1)
{
pageNumber=(subjectIndex+pageSize)/pageSize;
}
else
{
subjectSearchError="Not found";
}
} // sb!=null
}
%>
<!DOCTYPE HTML>
<html lang='en'>
<head>
<title>Application Two (Administrator)</title>
<script>
var subjectsTableBody;
// following event onload gets fired
// when DOM (Document Object Model) gets created
window.addEventListener("load",function(){ subjectsTableBody=document.getElementById("subjectsTableBody");
subjectsTableBody.greenRow=null;
});
function confirmSubjectDeletion(code,name)
{
var result=confirm("Delete "+name+" ?");
if(result==true)
{
var frm=document.getElementById("subjectDeleteConfirmationForm");
frm.code.value=code;
frm.submit();
}
}
function onPageSizeChanged()
{
document.getElementById("pageSizeSelectionForm").submit();
}
function validateSearchSubjectForm(frm)
{
var str=frm.subjectToSearch.value.trim();
if(str.length<2)
{
document.getElementById("subjectToSearchError").innerHTML="Atleast 2 characters required";
return false;
}
str=str.toLowerCase();
var rowCount=subjectsTableBody.rows.length;
var i;
var found=false;
var subject;
for(i=0;i<rowCount;++i)
{
subject=subjectsTableBody.rows[i].cells[1].innerText;
subject=subject.toLowerCase();
if(subject.startsWith(str))
{
found=true;
break;
}
}
if(!found)
{
if(subjectsTableBody.greenRow) subjectsTableBody.greenRow.style.color="black";
subjectsTableBody.greenRow=null;
return true;
}
else
{
document.getElementById("subjectToSearchError").innerHTML=""; 
if(subjectsTableBody.greenRow) subjectsTableBody.greenRow.style.color="black"; subjectsTableBody.greenRow=subjectsTableBody.rows[i].cells[1]; subjectsTableBody.rows[i].cells[1].style.color="green";
return false;
}
}
</script>
</head>
<body> 
<jsp:include page='/WEB-INF/admin/unmapped/AdministratorTopPanel.jsp' />
<br/>
<h1>Subject Master</h1>
<br/>
<table border='0' width='100%'>
<tr>
<td>
Page Number : <%=pageNumber%>
</td>
<td> 
<form action='/apptwo/subjectMaster' id='subjectSearchForm' onsubmit='return validateSearchSubjectForm(this)' method='get'> 
<input type='hidden' id='indexOfGreenRow' name='indexOfGreenRow' value='<%=subjectIndex%>'> 
<input type='hidden' id='pageNumber' name='pageNumber' value='<%=pageNumber%>'>
Search Subject 
<input type='text' id='subjectToSearch' name='subjectToSearch' maxlength='50'> 
<span style='color:red' id='subjectToSearchError'><%=subjectSearchError%></span>
</form>
</td>
<td> 
<a href='/apptwo/getSubjectMasterAddForm' style='float:right'>Add</a>
</td>
</tr>
</table> 
<table width='100%' border='1' cellspacing='0' id='subjectsTable'>
<thead>
<tr>
<th>S.No.</th>
<th>Subject</th>
<th>Edit</th>
<th>Delete</th>
</tr>
</thead>
<tbody id='subjectsTableBody'>
<%
Vector<SubjectBean> subjects=null; 
subjects=(Vector<SubjectBean>)application.getAttribute("subjects");
if(subjects==null)
{
%> 
<jsp:include page='/WEB-INF/admin/unmapped/SetupSubjects.jsp' />
<%subjects=(Vector<SubjectBean>)application.getAttribute("subjects");
}
int startRowIndex;
int endRowIndex;
startRowIndex=(pageNumber-1)*pageSize;
endRowIndex=startRowIndex+pageSize-1; 
if(endRowIndex>=subjects.size()) endRowIndex=subjects.size()-1;
int numberOfPages;
int numberOfRows=subjects.size();
numberOfPages=numberOfRows/pageSize;
if(numberOfRows%pageSize!=0) numberOfPages++;
if(pageNumber>numberOfPages)
{
pageNumber=numberOfPages;
}
int sno=startRowIndex+1;
SubjectBean subjectBean;
int numberOfPageNumberLinksToShow=10; 
int startingPageNumber=((int)((pageNumber-1)/numberOfPageNumberLinksToShow))*10+1; 
int endingPageNumber=startingPageNumber+numberOfPageNumberLinksToShow-1; 
if(endingPageNumber>numberOfPages) endingPageNumber=numberOfPages;
for(int i=startRowIndex;i<=endRowIndex;++i)
{
subjectBean=subjects.get(i);
if(sno%2==0)
{
%>
<tr style='background:#bbbbbb;color:black'>
<%
}
else
{
%>
<tr>
<%
}
%>
<td><%=sno%></td>
<%
if(subjectIndex==-1)
{
%>
<td><%=subjectBean.getName()%></td>
<%
}
else
{
if(subjectIndex==i)
{
%> 
<td style='color:green'><%=subjectBean.getName()%></td>
<%
}
else
{
%>
<td><%=subjectBean.getName()%></td>
<%
}
}
%> 
<td>
<a href='/editSubject?code=<%=subjectBean.getCode()%>'>Edit</a>
</td> 
<td>
<a href='/deleteSubject?code=<%=subjectBean.getCode()%>'>Delete</a>
</td> 
<td>
<a href='javascript:confirmSubjectDeletion(<%=subjectBean.getCode()%>,"<%=subjectBean.getName()%>")'>Delete</a>
</td>
</tr>
<%
sno++;
}
%>
</tbody>
</table>
<center>
<table>
<tr>
<td> 
<form action='/apptwo/subjectMaster' id='pageSizeSelectionForm' method='post'> 
<input type='hidden' id='indexOfGreenRow' name='indexOfGreenRow' value='<%=subjectIndex%>'> 
<input type='hidden' id='pageNumber' name='pageNumber' value='<%=pageNumber%>'>
Page size 
<select id='pageSize' name='pageSize' onchange='onPageSizeChanged()'>
<%
for(int i=5;i<=100;++i)
{
%> 
<option <%=(i==pageSize?"selected":"")%> value='<%=i%>'>&nbsp;<%=i%>&nbsp;</option>
<%
}
%>
</select>
</form>
</td>
<td> 
<form action='/apptwo/subjectMaster' id='goToPageForm' method='post'>
&nbsp;&nbsp;&nbsp;
Go to page 
<input type='number' id='pageNumber' name='pageNumber' min='1' max='<%=numberOfPages%>' value='<%=pageNumber%>'>
</form>
</td>
</tr>
</table>
<br>
<%
if(startingPageNumber!=1)
{
%> 
<a href='/apptwo/subjectMaster?pageNumber=<%=startingPageNumber-1%>'>&lt;&lt</a>
<%
}
for(int pageLink=startingPageNumber;pageLink<=endingPageNumber;++pageLink)
{
if(pageLink==pageNumber)
{
%>
[<b><%=pageLink%></b>]&nbsp;&nbsp;
<%
}
else
{
%> 
<a href='/apptwo/subjectMaster?pageNumber=<%=pageLink%>'><%=pageLink%></a>&nbsp;&nbsp;
<%
}
}
if(endingPageNumber!=numberOfPages)
{
%> 
<a href='/apptwo/subjectMaster?pageNumber=<%=endingPageNumber+1%>'>&gt;&gt;</a>
<%
}
%>
</center>
<form action='/deleteSubject' id='subjectDeleteConfirmationForm' method='get'> 
<input type='hidden' id='pageNumber' name='pageNumber' value='<%=pageNumber%>'>
<input type='hidden' id='code' name='code'>
</form>
</body>
</html>