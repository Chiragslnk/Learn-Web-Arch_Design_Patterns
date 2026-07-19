package com.apptwo.bean; 
public class PaginationBean implements java.io.Serializable
{
private int pageSize;
public PaginationBean()
{
this.pageSize=5;
}
public void setPageSize(int pageSize)
{
this.pageSize=pageSize;
}
public int getPageSize()
{
return this.pageSize;
}
}