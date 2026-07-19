package com.thinking.machines.student.dao; 
import com.thinking.machines.student.dto.StudentDTO; 
import com.thinking.machines.student.exception.DAOException;
import java.util.List;
public interface StudentDAOInterface
{
 
void addStudent(StudentDTO student) throws DAOException;
StudentDTO getStudentById(int studentId) throws DAOException;
StudentDTO getStudentByEmail(String emailId) throws DAOException;
boolean emailExists(String emailId) throws DAOException;
 List<StudentDTO> getAllStudents() throws DAOException;
 void updateStudent(StudentDTO student) throws DAOException;
 void deleteStudent(int studentId) throws DAOException;
 boolean studentIdExists(int studentId) throws DAOException;
}