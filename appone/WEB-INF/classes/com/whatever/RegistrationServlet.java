package com.whatever;
//import javax.servlet.*;	// till tomcat9
//import javax.servlet.http.*; // till tomcat9
import com.thinking.machines.db.*;
import com.thinking.machines.student.dto.*;
import com.thinking.machines.student.dao.*;
import com.thinking.machines.student.exception.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*; // for PrintWriter
import java.text.*;
import java.util.*;
import java.math.*;
public class RegistrationServlet extends HttpServlet
{
// our custom method 
public void processRequest(HttpServletRequest request,HttpServletResponse response)
{
try
{
response.setContentType("text/html");
PrintWriter pw=response.getWriter();
String formId=request.getParameter("formId");
if(formId==null)
{
pw.println("<!DOCTYPE HTML>");
pw.println("<html lang='en'>");
pw.println("<head>");
pw.println("<title>Application One</title>");
pw.println("</head>");
pw.println("<body>");
pw.println("<form action='/appone/login'>");
pw.println("Username");
pw.println("<input type='text' id='username' name='username'>");
pw.println("<br>");
pw.println("Password <input type='password' id='password' name='password'>");
pw.println("<br/>");
pw.println("<button type='submit'>Login</button>");
pw.println("</form>");
pw.println("<br/>");
pw.println("<a href='/appone/registrationForm'>Register</a>");
pw.println("</body>");
pw.println("</html>");
return;
}
HttpSession session=request.getSession(); 
String sessionFormId=(String)session.getAttribute(formId);
if(sessionFormId==null)
{
pw.println("<!DOCTYPE HTML>");
pw.println("<html lang='en'>");
pw.println("<head>");
pw.println("<title>Application One</title>");
pw.println("</head>");
pw.println("<body>"); 
pw.println("<!-- some more attributes of form will be introduced later -->");
pw.println("<form action='/appone/index.html'> "); 
pw.println("<span style='color:darkred'>Form resumbmission not allowed<br/>");
pw.println("<button type='submit'>OK</button>");
pw.println("</form>");
pw.println("</body>");
pw.println("</html>");
return;
}

String emailId=request.getParameter("emailId");
String password=request.getParameter("password"); 
String password2=request.getParameter("password2");
String name=request.getParameter("name"); 
String familyIncomeString=request.getParameter("familyIncome");
String dateOfBirthString=request.getParameter("dateOfBirth");
String gender=request.getParameter("gender"); 
String [] hobbies=request.getParameterValues("hobbies"); 
String [] subjects=request.getParameterValues("subjects");
String address=request.getParameter("address");
String country=request.getParameter("country");

if(emailId==null) emailId="";
else emailId=emailId.trim();
if(password==null) password="";
else password=password.trim();
if(password2==null) password2="";
else password2=password2.trim();
name=(name==null)?"":name.trim(); 
familyIncomeString=(familyIncomeString==null)?"":familyIncomeString.trim();
if(familyIncomeString.length()==0) familyIncomeString="0";
dateOfBirthString=(dateOfBirthString==null)?"":dateOfBirthString.trim();
gender=(gender==null)?"":gender.trim();
if(hobbies==null) hobbies=new String[0];
if(subjects==null) subjects=new String[0];
address=(address==null)?"":address.trim();
country=(country==null)?"":country.trim();

//------Just for Checking, later on remove all SOPs.
System.out.print("email id : "+emailId);
System.out.print("password : "+password);
System.out.print("password2 : "+password2);
System.out.print("name : "+name); 
System.out.print("family income : "+familyIncomeString);
System.out.print("date of birth : "+dateOfBirthString);
System.out.println("Hobbies");
for(String h:hobbies) System.out.println(h);
System.out.println("Subjects");
for(String s:subjects) System.out.println(s);
System.out.print("address : "+address);
System.out.print("country : "+country);
System.out.print("gender : "+gender);

boolean isValid=true;
String emailIdError="";  //---check Email Id length
if(emailId.length()==0)
{		
isValid=false;
emailIdError="Required";
}
else if(emailId.length()<=5)
{
isValid=false;
emailIdError="Invalid email Id";
}
else if(emailId.length()>100)
{
isValid=false;
emailIdError="cannot exceet 100 characters";
}
String passwordError="";  //---Password length Check
if(password.length()==0)
{
isValid=false;
passwordError="Required";
}
else if(password.length()<=5)
{
isValid=false;
passwordError="Should be grater than 5";
}
else if(password.length()>15)
{
isValid=false;
passwordError="cannot exceet 15 characters";
}
String password2Error="";  //---Password2 length check
if(password2.length()==0)
{
isValid=false;
password2Error="Required";
}
else if(password2.length()<=5)
{
password2Error="Should be greater than 5";
isValid=false;
}
else if(password2.length()>15)
{
isValid=false;
password2Error="cannot exceet 15 characters";
}
else if(password.equals(password2)==false)
{
password2Error="Password Does not match";
}
String nameError="";
if(name.length()==0)
{
nameError="Required";
isValid=false;
}else if(name.length()>50)
{
isValid=false;
nameError="cannot exceet 50 character";
}

BigDecimal familyIncome=new BigDecimal("0");  //---check family income length
String familyIncomeError="";
if(familyIncomeString.equals("0"))
{
isValid=false;
familyIncomeError="Should be grater than 0";
}
else
{
try
{
familyIncome=new BigDecimal(familyIncomeString);
if(familyIncome.compareTo(BigDecimal.ZERO)<=0)
{
isValid=false;
familyIncomeError="Number should be greater than 0";
}
}catch(NumberFormatException numberformatException)
{
isValid=false;
familyIncomeError="Numebr should be greater than 0";
}
}
java.util.Date dateOfBirth=null;    //---Check Date Of Birth length
String dateOfBirthError="";
if(dateOfBirthString.length()==0)
{
isValid=false;
dateOfBirthError="Required";
}
else
{
SimpleDateFormat simpleDateFormat; 
simpleDateFormat=new SimpleDateFormat("yyyy-MM-dd");
try
{
dateOfBirth=simpleDateFormat.parse(dateOfBirthString);
}catch(ParseException parseException)
{
isValid=false;
dateOfBirthError="Invalid date format";
}
}
String genderError="";   //----Check Gender length
if(gender.length()==0)
{
isValid=false;
genderError="Required";
}
else
{
if(gender.equals("M")==false && gender.equals("F")==false)
{
isValid=false;
genderError="Invalid gender";
}
}
String countryError="";  //----Check Country length
if(country.length()==0 || country.equals("-1"))
{
countryError="Required";
isValid=false;
}
else
{
Set<String>countries=new HashSet<>();
countries.add("india");
countries.add("usa");
countries.add("singapore");
if(!countries.contains(country))
{
countryError="Invalid Country";
isValid=false;
}
}
/*
Some validation required for
Hobbies : none selected, thats allright
but if the length of hobbies array is greater than 0 
then the values must be either (swimming, reading, movies)
Subjects : required + whatever done for hobbies
Country : required + whatever done for hobbies
Think about the logic and try to implement it
*/
String addressError="";  //Check Address length
if(address.length()==0)
{
isValid=false;
addressError="Required";
}else if(address.length()>400)
{
isValid=false;
addressError="cannot exceet 400 characters";
}
Set<String> hobbiesSet=new HashSet<>();  
hobbiesSet.add("sketching");
hobbiesSet.add("cube");
hobbiesSet.add("cricket");
String HobbiesError="";
for(String h:hobbies)
{
if(!hobbiesSet.contains(h))
{
isValid=false;
HobbiesError="invalid hobbies";
break;
}
}
String subjectsError="";
if(subjects.length==0)
{
subjectsError="Required";
isValid=false;
}
else
{
Set<String> subjectsSet=new HashSet<>();
subjectsSet.add("physics");
subjectsSet.add("chemistry");
subjectsSet.add("math");
subjectsSet.add("english");
for(String h:subjects)
{
if(!subjectsSet.contains(h))
{
isValid=false;
subjectsError="invalid subjects";
break;
}
}
} //else end
Set<String> selectedHobbies=new HashSet<>();  
for(String i:hobbies) selectedHobbies.add(i);
Set<String> selectedSubjects=new HashSet<>();  
for(String i:subjects) selectedSubjects.add(i);
String formErrorMessage="";
if(isValid)
{
StudentDAO studentDAO=new StudentDAO();
try
{
if(studentDAO.emailExists(emailId))
{
isValid=false;
emailIdError="Email Id. exists";
}
}catch(DAOException daoException)
{
formErrorMessage="Unable to process now, try after some time.";
}
if(isValid)
{
StudentDTO studentDTO=new StudentDTO();
studentDTO.setEmailId(emailId);
studentDTO.setName(name);
studentDTO.setPassword(password);
studentDTO.setFamilyIncome(familyIncome);
studentDTO.setDateOfBirth(dateOfBirth);
studentDTO.setGender(gender.charAt(0));
studentDTO.setAddress(address);
studentDTO.setCountry(country);
studentDTO.setHobbies(selectedHobbies);
studentDTO.setSubjects(selectedSubjects);
try
{
studentDAO.addStudent(studentDTO);
}catch(DAOException daoException)
{
isValid=false;
formErrorMessage=daoException.getMessage();
}
}
}

//code to check if emailId exists
if(isValid==false)
{
pw.println("<!DOCTYPE HTML>");
pw.println("<html lang='en'>");
pw.println("<head>");
pw.println("<title>Application One</title>");
pw.println("</head>");
pw.println("<body>");
pw.println("<h1>Register</h1>");
if(formErrorMessage.length()>0)
{
pw.println("<span style='color:red'>"+formErrorMessage+"</span>");
}
pw.println("<form action='/appone/register' method='POST'>"); 
pw.println("<input type='hidden' name='formId' id='formId' value='"+formId+"'>");


pw.println("Email id"); //--------------------EmailID--------------------
pw.println("<input type='email' name='emailId' id='emailId' value='"+emailId+"'>");
pw.println("<span style='color:red'>"+emailIdError+"</span>");
pw.println("<br/>");



pw.println("Password <input type='password' name='password' id='password'>"); //--------Password--------
pw.println("<span style='color:red'>"+passwordError+"</span>");
pw.println("<br/>");
pw.println("Retype password <input type='password' name='password2' id='password2'>");
pw.println("<span style='color:red'>"+password2Error+"</span>");
pw.println("<br/>");



pw.println("Name"); //----------------Name-----------------------
pw.println("<input type='text' name='name' id='name' value='"+name+"'>");
pw.println("<span style='color:red'>"+nameError+"</span>");
pw.println("<br/>");





pw.println("Family income "); //------------------FamilyIncome----------------------
pw.println("<input type='number' name='familyIncome' id='familyIncome' value='"+familyIncomeString+"'>");
pw.println("<span style='color:red'>"+familyIncomeError+"</span>");
pw.println("<br/>");



pw.println("Date of birth"); // -------------------DateOfBirth-------------------
pw.println("<input type='date' name='dateOfBirth' id='dateOfBirth' value='"+dateOfBirthString+"'>"); 
pw.println("<span style='color:red'>"+dateOfBirthError+"</span>");
pw.println("<br/>");



pw.println("Gender"); //-------------Gender----------------------
if(gender.equals("M") && gender.equals("F"))
{
pw.println("Male <input type='radio' name='gender' id='male' value='M'>");
pw.println("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;");
pw.println("Female <input type='radio' name='gender' id='female' value='F'>");
}
else if(gender.equals("M"))
{
pw.println("Male <input type='radio' name='gender' id='male' value='M' checked='true'>");
pw.println("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;");
pw.println("Female <input type='radio' name='gender' id='female' value='F'>");
}
else
{
pw.println("Male <input type='radio' name='gender' id='male' value='M'>");
pw.println("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;");
pw.println("Female <input type='radio' name='gender' id='female' value='F' checked='true'>");
}
pw.println("<span style='color:red'>"+genderError+"</span>");
pw.println("<br/>");



pw.println("Hobbies"); //------------Hobbies----------- 
String sketchingChecked="";
String cubeChecked="";
String cricketChecked="";
if(selectedHobbies.contains("sketching")) sketchingChecked="checked";
if(selectedHobbies.contains("cube")) cubeChecked="checked";
if(selectedHobbies.contains("cricket")) cricketChecked="checked";
pw.println("Sketching <input type='checkbox' name='hobbies' id='sketching' value='sketching' "+sketchingChecked+">");
pw.println("Cube <input type='checkbox' name='hobbies' id='cube' value='cube' "+cubeChecked+">");
pw.println("Cricket <input type='checkbox' name='hobbies' id='cricket' value='cricket' "+cricketChecked+">");
pw.println("<span style='color:red'>"+HobbiesError+"</span>");
pw.println("<br/>");



pw.println("Subjects<Br/>"); //------------------Subjects------------------------
pw.println("<select multiple name='subjects' id='subjects'>");
String physicsSelected="";
String chemistrySelected="";
String mathSelected="";
String englishSelected="";
if(selectedSubjects.contains("physics")) physicsSelected="selected";
if(selectedSubjects.contains("chemistry")) chemistrySelected="selected";
if(selectedSubjects.contains("math")) mathSelected="selected";
if(selectedSubjects.contains("english")) englishSelected="selected";
pw.println("<option value='physics' "+physicsSelected+">Physics</option>");
pw.println("<option value='chemistry' "+chemistrySelected+">Chemistry</option>");
pw.println("<option value='math' "+mathSelected+">Math</option>");
pw.println("<option value='english' "+englishSelected+">English</option>");
pw.println("</select>");
pw.println("<span style='color:red'>"+subjectsError+"</span>");
pw.println("<br/>");



pw.println("Address<br/>"); //--------------------Address-----------------------
pw.println("<textarea name='address' id='address' rows='5' columns='30'>"+address+"</textarea>");
pw.println("<span style='color:red'>"+addressError+"</span>");
pw.println("<br/>");



pw.println("Country"); //-----------------------Countrys----------------------
pw.println("<select name='country' id='country'>");
pw.println("<option value='-1'>&lt;Select country&gt;</option>");
if(country.equals("india"))
{
pw.println("<option value='india' selected>India</option>");
}
else
{
pw.println("<option value='india'>India</option>");
}
if(country.equals("usa"))
{
pw.println("<option value='usa' selected>U.S.A</option>");
}
else
{
pw.println("<option value='usa'>U.S.A.</option>");
}
if(country.equals("singapore"))
{
pw.println("<option value='singapore' selected>Singapore</option>");
}
else
{
pw.println("<option value='singapore'>Singapore</option>");
}
pw.println("</select>");
pw.println("<span style='color:red'>"+countryError+"</span>");
pw.println("<br/>");
pw.println("<button type='submit'>Register</button>");
pw.println("</form>");
pw.println("</body>");
pw.println("</html>");
}


//code to store data in Database
pw.println("<!DOCTYPE html>");
pw.println("<html lang='en'>");
pw.println("<head>");
pw.println("<title>Application One</title>");
pw.println("</head>");
pw.println("<body>");
pw.println("<h1>You have been registered</h1>"); 
pw.println("<a href='/appone/index.html'>Proceed to login</a>");
pw.println("</body>");
pw.println("</html>");
session.removeAttribute(formId);
}catch(Exception e)
{
System.out.println(e);
}
}
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
processRequest(request,response);
}
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
processRequest(request,response);
}
}