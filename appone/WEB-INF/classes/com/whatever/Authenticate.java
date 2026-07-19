package com.whatever;
import com.thinking.machines.student.dao.*;
import com.thinking.machines.student.dto.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
public class Authenticate extends HttpServlet
{
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
try
{
response.setContentType("text/html");
PrintWriter pw=response.getWriter();

String username=request.getParameter("username");
String password=request.getParameter("password");
boolean isValid=true;
if(username==null||username.trim().length()==0) isValid=false;
if(password==null||password.trim().length()==0) isValid=false;
System.out.println("Entered username: " + username);
System.out.println("Entered password: " + password);

StudentDTO studentDTO=null;
if(isValid)
{
try
{
StudentDAO studentDAO=new StudentDAO();
studentDTO=studentDAO.getStudentByEmail(username);
if(studentDTO==null) isValid=false;
}
catch(Exception e)
{
isValid=false;
}
}
if(isValid)
{
if(!studentDTO.getPassword().equals(password))
{
isValid=false;
}
}
if(isValid==false)
{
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
return;
}


if(studentDTO != null)
{
System.out.println("DB email: " + studentDTO.getEmailId());
System.out.println("DB password: " + studentDTO.getPassword());
}
else
{
System.out.println("Student NOT FOUND");
}


HttpSession session = request.getSession();
session.setAttribute("username", username);
pw.println("<html><body>");
pw.println("<h3>Email: " + username + "</h3>");
pw.println("<a href='/appone/important'>Something Important</a><br><br>");
pw.println("<a href='/appone/logout'>Logout</a>");
pw.println("</body></html>");
}catch(Exception e)
{
System.out.println(e);
}
}
}