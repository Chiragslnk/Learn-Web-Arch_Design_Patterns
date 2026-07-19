package com.whatever;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
public class SomethingImportant extends HttpServlet
{
public void doGet(HttpServletRequest request, HttpServletResponse response)
{
try
{
response.setContentType("text/html");
PrintWriter pw = response.getWriter();
HttpSession session = request.getSession(false);
if(session==null||session.getAttribute("username")==null)
{
pw.println("<h3>Session Expired</h3>");
return;
}
String username = (String)session.getAttribute("username");
pw.println("<html><body>");
pw.println("<h3>Email: " + username + "</h3>");
pw.println("<h2>Bank Account: 1234567890</h2>");
pw.println("<a href='/appone/home'>Home</a><br><br>");
pw.println("<a href='/appone/logout'>Logout</a>");
pw.println("</body></html>");

}catch(Exception e)
{
System.out.println(e);
}
}
}