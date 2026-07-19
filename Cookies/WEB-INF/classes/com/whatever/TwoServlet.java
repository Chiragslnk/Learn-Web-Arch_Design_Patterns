package com.whatever;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
public class TwoServlet extends HttpServlet
{
public void doGet(HttpServletRequest request, HttpServletResponse response)
{
try
{
response.setContentType("text/html");
PrintWriter pw=response.getWriter();
pw.println("<html>");
pw.println("<body>");
Cookie c[] = request.getCookies();
if(c == null)
{
pw.println("No cookies received");
}
else
{
for(int i=0;i<c.length;i++)
{
Cookie cookie=c[i];
//pw.println(cookie.getName());
pw.println("<br>");
pw.println(cookie.getValue());
pw.println("<br>");
//System.out.println(cookie.getName());
System.out.println(cookie.getValue());
}
}
pw.println("</body>");
pw.println("</html>");
}
catch(Exception e)
{
System.out.println(e);
} 
}
}