<%@ page import="com.apptwo.bean.*" %>
<%
AdministratorBean administratorBean;
administratorBean=new AdministratorBean();
administratorBean.setName("Raju Singh");
administratorBean.setUsername("raju");
administratorBean.setPassword("raju"); 
session.setAttribute("administrator",administratorBean);
%>