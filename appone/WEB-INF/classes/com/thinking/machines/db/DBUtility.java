package com.thinking.machines.db;
public class DBUtility
{
private DBUtility(){} static public java.util.Date toUtilDate(java.sql.Date sqlDate)
{
return new java.util.Date(sqlDate.getYear(),sqlDate.getMonth(),sqlDate.getDate());
}
static public java.sql.Date toSQLDate(java.util.Date utilDate)
{
return new java.sql.Date(utilDate.getYear(),utilDate.getMonth(),utilDate.getDate());
}
}