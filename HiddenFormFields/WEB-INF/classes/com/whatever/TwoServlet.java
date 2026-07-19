package com.whatever;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
public class TwoServlet extends HttpServlet
{
public void processRequest(HttpServletRequest request,HttpServletResponse response)
{
try
{
String name=request.getParameter("nm");
name=(name==null)?"":name.trim();
String city=request.getParameter("city");
city=(city==null)?"":city.trim();
System.out.println("Name : "+name);
System.out.println("City : "+city);
response.setContentType("text/html");
PrintWriter pw=response.getWriter();
pw.println("<!DOCTYPE HTML>");
pw.println("<html lang='en'>");
pw.println("<head>");
pw.println("<title>Application Session Track</title>");
pw.println("</head>");
pw.println("<body>");
pw.println("<h1>Hidden form field of session tracking</h1>");
pw.println("<h3>Name : "+name+"</h3>");
pw.println("<h3>City : "+city+"</h3>");
pw.println("<a href='HiddenFormFields/index.html'>Go to Home</a>");
pw.println("</body>");
pw.println("</html>");
}
catch(Exception e)
{
System.out.println(e);
}
}
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
processRequest(request,response);
}
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
processRequest(request,response);
}
}