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

Cookie c1=new Cookie("nm",nn);
Cookie c2=new Cookie("ct",cc);
response.addCookie(c1);
response.addCookie(c2);
System.out.println("One Servlet CookieName: "+c1);
System.out.println("One Servlet CookieCity: "+c2);

response.setContentType("text/html");
PrintWriter pw=response.getWriter();
pw.println("<a href='/Cookies/two'> Go to next</a>");

}catch(Exception e)
{
System.out.println(e);
}
}

}