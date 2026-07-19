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
HttpSession ss;
ss=request.getSession(false);
if(ss==null)
{
pw.println("Kuch gadbad hai");
System.out.println("Kuch gadbad hai");
}
else
{
String nn=(String)ss.getAttribute("nm");
String cc=(String)ss.getAttribute("ct");
pw.println(nn);
pw.println(cc);
}
}
catch(Exception e)
{
System.out.println(e);
} 
}
}