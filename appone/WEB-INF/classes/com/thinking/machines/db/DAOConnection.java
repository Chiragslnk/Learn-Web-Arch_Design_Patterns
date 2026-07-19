package com.thinking.machines.db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/** * Provides a single, lazily-initialised JDBC {@link Connection} to the
 * {@code j2ee_7_30_mwf_db} MySQL database.
 *
 * <p>Usage pattern:
 * <pre> * Connection con = DAOConnection.getConnection();
 * // use con â¦ * DAOConnection.closeConnection(); // call once when done
 * </pre>
 * * <p>The class is not thread-safe by design â it is intended for single-threaded * desktop / servlet-per-request scenarios where one connection per request
 * is sufficient.
 */
public class DAOConnection
{
  private static final String DRIVER = "com.mysql.cj.jdbc.Driver"; 
private static final String URL = "jdbc:mysql://localhost:3306/j2ee_7_30_mwf_db"+ "?useSSL=false" + "&serverTimezone=UTC" + "&allowPublicKeyRetrieval=true"; 
private static final String USER = "j2ee_7_30_mwf"; private static final String PASSWORD = "j2ee_password";
  private static Connection connection = null;
 private DAOConnection() {} // ââ Static initialiser â load driver once ââââââââââââââââ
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
 {
 connection = DriverManager.getConnection(URL, USER, PASSWORD);
 }
 return connection;
 }
public static void closeConnection() throws SQLException
 { 
if (connection != null && !connection.isClosed())
 {
 connection.close();
 }
 connection = null;
 }
}