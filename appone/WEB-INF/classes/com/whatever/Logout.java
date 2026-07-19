package com.whatever;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
public class Logout extends HttpServlet
{
public void doGet(HttpServletRequest request, HttpServletResponse response)
throws IOException
{
response.setContentType("text/html");
PrintWriter pw = response.getWriter();
HttpSession session = request.getSession(false);
if(session != null) session.invalidate();
pw.println("<!DOCTYPE HTML>");
pw.println("<html>");
pw.println("<head>");
pw.println("<title>Login</title>");
pw.println("<script>");
pw.println("function validateForm(frm)");
pw.println("{");
pw.println("var isValid=true;");
pw.println("var u=frm.username.value.trim();");
pw.println("var p=frm.password.value.trim();");
pw.println("document.getElementById('userErr').innerHTML='';");
pw.println("document.getElementById('passErr').innerHTML='';");
pw.println("if(u.length==0)");
pw.println("{");
pw.println("document.getElementById('userErr').innerHTML='Required';");
pw.println("isValid=false;");
pw.println("}");
pw.println("if(p.length==0)");
pw.println("{");
pw.println("document.getElementById('passErr').innerHTML='Required';");
pw.println("isValid=false;");
pw.println("}");
pw.println("return isValid;");
pw.println("}");
pw.println("</script>");
pw.println("</head>");
pw.println("<body>");
pw.println("<h2>Login</h2>");
pw.println("<form method='POST' action='/appone/login' onsubmit='return validateForm(this)'>");
pw.println("Username <input type='text' name='username'>");
pw.println("<span id='userErr' style='color:red'></span>");
pw.println("<br>");
pw.println("Password <input type='password' name='password'>");
pw.println("<span id='passErr' style='color:red'></span>");
pw.println("<br>");
pw.println("<button type='submit'>Login</button>");
pw.println("</form>");
pw.println("<br>");
pw.println("<a href='/appone/registrationForm'>Register</a>");
pw.println("</body>");
pw.println("</html>");
}
}