<%
if(session.getAttribute("administrator")!=null)
{
%>
<table width='100%'>	
<tr>
<td>
Administrator :
<span style='color:white;background:black'> &nbsp;&nbsp;&nbsp;${administrator.name}&nbsp;&nbsp;&nbsp;
</span>
</td>
<td style='text-align:right'>
<a href='/apptwo/logoutAdministrator'>Logout</a>
</td>
</tr>
</table>
<%
}
%>