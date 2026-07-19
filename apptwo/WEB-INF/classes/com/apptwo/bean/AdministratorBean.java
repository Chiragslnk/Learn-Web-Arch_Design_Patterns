package com.apptwo.bean; 
public class AdministratorBean implements java.io.Serializable
{
private String name;
private String username;
private String password;
public AdministratorBean()
{
this.username="";
this.password="";
this.name="";
}
public void setUsername(String username)
{
this.username=username;
}
public void setPassword(String password)
{
this.password=password;
}
public void setName(String name)
{
this.name=name;
}
public String getName()
{
return this.name;
}
public String getUsername()
{
return this.username;
}
public String getPassword()
{
return this.password;
}
public boolean equals(Object object)
{
if(!(object instanceof AdministratorBean))
{
return false;
}
AdministratorBean other=(AdministratorBean)object; 
return this.username.equals(other.username) && this.password.equals(other.password);
}
}