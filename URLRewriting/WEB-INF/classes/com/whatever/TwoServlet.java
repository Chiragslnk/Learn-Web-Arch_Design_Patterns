package com.whatever;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
public class TwoServlet extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
try
{
String nn=request.getParameter("nm");
String cc=request.getParameter("ct");
System.out.println("Two servlet : "+nn);
System.out.println("Two servlet : "+cc);
PrintWriter pw=response.getWriter();
response.setContentType("text/html");
pw.println("<!DOCTYPE HTML>");
pw.println("<html lang='en'>");
pw.println("<head>");
pw.println("<title>Application One</title>");
pw.println("</head>");
pw.println("<body>");
pw.println("Data Saved<br/>");
pw.println("Name : "+nn+"<br/>");
pw.println("City : "+cc+"<br/>");
pw.println("</body>");
pw.println("</html>");
}catch(Exception exception)
{
System.out.println(exception);
}
}
}