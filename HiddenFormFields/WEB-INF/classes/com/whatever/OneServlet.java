package com.whatever;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class OneServlet extends HttpServlet
{
public void processRequest(HttpServletRequest request,HttpServletResponse response)
{
try
{
String nn=request.getParameter("nm");
nn=(nn==null)?"":nn.trim();
System.out.print("name : "+nn); 

response.setContentType("text/html");
PrintWriter pw=response.getWriter();
pw.println("<!DOCTYPE html>");
pw.println("<html>");
pw.println("<body>");
pw.println("<form action='two' method='POST'>");
pw.println("<input type='hidden' name='nm' value='"+nn+"'>");
pw.println("City");
pw.println("<input type='text' name='city'>");
pw.println("<br/><br/>");
pw.println("<button type='submit'>Submit</button>");
pw.println("</form>");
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