package com.whatever;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.net.*;
public class OneServlet extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
try
{
String nn=request.getParameter("nm");
String cc=request.getParameter("ct");

nn=(nn==null)?"":nn.trim();
cc=(cc==null)?"":cc.trim();

System.out.println("One Servlet Name: "+nn);
System.out.println("One Servlet City: "+cc);

HttpSession ss;
ss=request.getSession();
ss.setMaxInactiveInterval(60);
System.out.println(ss);
ss.setAttribute("nm", nn);
ss.setAttribute("ct", cc);
response.setContentType("text/html");
PrintWriter pw=response.getWriter();
pw.println("<a href='/HttpSessionObject/two'> Go to next</a>");
}catch(Exception e)
{
System.out.println(e);
}
}

}