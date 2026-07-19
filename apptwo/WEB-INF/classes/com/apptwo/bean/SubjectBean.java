package com.apptwo.bean;
public class SubjectBean implements java.io.Serializable,Comparable<SubjectBean>
{
private int code;
private String name;
public SubjectBean()
{
this.code=0;
this.name="";
}
public SubjectBean(int code,String name)
{
this.code=code;
this.name=name;
}
public void setCode(int code)
{
this.code=code;
}
public void setName(String name)
{
this.name=name;
}
public int getCode()
{
return this.code;
}
public String getName()
{
return this.name;
}
public boolean equals(Object object)
{
if(!(object instanceof SubjectBean)) return false;
SubjectBean other=(SubjectBean)object;
return this.code==other.code;
}
public int compareTo(SubjectBean other)
{
return this.name.compareToIgnoreCase(other.name);
}
}