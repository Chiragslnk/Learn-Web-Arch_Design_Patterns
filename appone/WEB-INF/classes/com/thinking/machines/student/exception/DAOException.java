package com.thinking.machines.student.exception;
public class DAOException extends Exception
{
 public DAOException()
 {
 super();
 }
 public DAOException(String message)
 {
 super(message);
 } public DAOException(String message, Throwable cause)
 {
 super(message, cause);
 }
 public DAOException(Throwable cause)
 {
 super(cause);
 }
}