package com.apptwo.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DAOConnection
{
private static final String DRIVER = "com.mysql.cj.jdbc.Driver"; 
private static final String URL = "jdbc:mysql://localhost:3306/app_two_db"
 + "?useSSL=false" + "&serverTimezone=UTC" + "&allowPublicKeyRetrieval=true";
private static final String USER = "app_two"; 
private static final String PASSWORD = "app_two";
private static Connection connection = null;
private DAOConnection() {} 
static
{
try
{
Class.forName(DRIVER);
}
catch (ClassNotFoundException e)
{
throw new ExceptionInInitializerError( "MySQL JDBC driver not found on classpath: " + e.getMessage());
}
}
public static Connection getConnection() throws SQLException
{
if (connection == null || connection.isClosed())
{ connection = DriverManager.getConnection(URL, USER, PASSWORD);
}
return connection;
}
public static void closeConnection() throws SQLException
{ if (connection != null && !connection.isClosed())
{
connection.close();
}
connection = null;
}
}