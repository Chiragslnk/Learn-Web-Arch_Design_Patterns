package com.thinking.machines.student.dao;
import com.thinking.machines.db.*;
import com.thinking.machines.db.DAOConnection; 
import com.thinking.machines.student.dto.StudentDTO; 
import com.thinking.machines.student.exception.DAOException;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** * JDBC-based implementation of {@link StudentDAOInterface}.
 * * <p>All multi-table writes (add / update / delete) are wrapped in explicit * transactions so the database is never left in a partially-written state.
 */ 
public class StudentDAO implements StudentDAOInterface
{
 // SQL constants
 private static final String INSERT_STUDENT = "INSERT INTO student (email_id, password) VALUES (?, ?)"; 
 private static final String UPDATE_STUDENT_CREDENTIALS = "UPDATE student SET email_id = ?, password = ? WHERE student_id = ?";
 private static final String DELETE_STUDENT = "DELETE FROM student WHERE student_id = ?"; 
 private static final String SELECT_STUDENT_BY_ID = "SELECT student_id, email_id, password FROM student WHERE student_id = ?"; 
 private static final String SELECT_STUDENT_BY_EMAIL = "SELECT student_id, email_id, password FROM student WHERE email_id = ?"; 
 private static final String SELECT_ALL_STUDENTS = "SELECT student_id, email_id, password FROM student ORDER BY student_id";
 private static final String COUNT_BY_ID = "SELECT student_id FROM student WHERE student_id = ?";
 private static final String COUNT_BY_EMAIL = "SELECT student_id FROM student WHERE email_id = ?";
 private static final String INSERT_DETAILS ="INSERT INTO student_details "+ "(student_id, name, family_income, date_of_birth, gender, address, country) "+ "VALUES (?, ?, ?, ?, ?, ?, ?)";
 private static final String UPDATE_DETAILS ="UPDATE student_details " + "SET name = ?, family_income = ?, date_of_birth = ?, gender = ?, " + " address = ?, country = ? "+ "WHERE student_id = ?";
 private static final String DELETE_DETAILS = "DELETE FROM student_details WHERE student_id = ?"; 
 private static final String SELECT_DETAILS_BY_ID = "SELECT name, family_income, date_of_birth, gender, address, country " + "FROM student_details WHERE student_id = ?";
 private static final String INSERT_HOBBY = "INSERT INTO student_hobbies (student_id, hobby) VALUES (?, ?)";
 private static final String DELETE_HOBBIES = "DELETE FROM student_hobbies WHERE student_id = ?";
 private static final String SELECT_HOBBIES = "SELECT hobby FROM student_hobbies WHERE student_id = ?";
 private static final String INSERT_SUBJECT = "INSERT INTO student_subjects (student_id, subject) VALUES (?, ?)";
 private static final String DELETE_SUBJECTS = "DELETE FROM student_subjects WHERE student_id = ?";
 private static final String SELECT_SUBJECTS = "SELECT subject FROM student_subjects WHERE student_id = ?";
 // Public interface methods
 /**
 * {@inheritDoc}
 * * <p>Inserts rows into {@code student}, {@code student_details}, * {@code student_hobbies} 
 * and {@code student_subjects} in one transaction. * 
 * The auto-generated {@code student_id} is written back to {@code student}.
 */


 @Override 
public void addStudent(StudentDTO student) throws DAOException  //-----add student----
 {
 if (student == null) throw new DAOException("StudentDTO must not be null.");
 validateForWrite(student, false);
 Connection con = null;
 try
 {
 con = DAOConnection.getConnection();
 con.setAutoCommit(false);

 // 1. Insert into student â capture generated key

 int generatedId; 
 try (PreparedStatement ps = con.prepareStatement( INSERT_STUDENT, Statement.RETURN_GENERATED_KEYS))
 {
 ps.setString(1, student.getEmailId());
 ps.setString(2, student.getPassword());
 ps.executeUpdate(); 
 try (ResultSet keys = ps.getGeneratedKeys())
 {
 if (keys.next())
 generatedId = keys.getInt(1);
 else 
 throw new DAOException("Failed to retrieve generated student_id.");
 }
 }
 student.setStudentId(generatedId);

 // 2. Insert into student_details
 insertDetails(con, student);

 // 3. Insert hobbies 
 insertHobbies(con, generatedId, student.getHobbies());

 // 4. Insert subjects 
 insertSubjects(con, generatedId, student.getSubjects());
 con.commit();
 }
 catch (DAOException de)
 {
 rollback(con);
 throw de;
 }
 catch (SQLException e)
 {
 rollback(con); 
 throw new DAOException("addStudent failed: " + e.getMessage(), e);
 }
 finally
 {
 resetAutoCommit(con);
 }
 }
 /** {@inheritDoc} */


 @Override 
public StudentDTO getStudentById(int studentId) throws DAOException
 {
 try
 { 
    Connection con = DAOConnection.getConnection();
 StudentDTO student = null; 
 try (PreparedStatement ps = con.prepareStatement(SELECT_STUDENT_BY_ID))
 {
 ps.setInt(1, studentId);
 try 
 (ResultSet rs = ps.executeQuery())
 {
 if (rs.next())
 student = mapStudentRow(rs);
 }
 }
 if (student != null)
 populateChildData(con, student);
 return student;
 }
 catch (SQLException e)
 { 
    throw new DAOException("getStudentById failed: " + e.getMessage(), e);
 }
 }
 /** {@inheritDoc} */


 @Override
 public StudentDTO getStudentByEmail(String emailId) throws DAOException
 {
 if (emailId == null || emailId.isBlank()) 
 throw new DAOException("emailId must not be null or blank.");
 try
 { 
    Connection con = DAOConnection.getConnection();
 StudentDTO student = null; 
 try (PreparedStatement ps = con.prepareStatement(SELECT_STUDENT_BY_EMAIL))
 {
 ps.setString(1, emailId.trim());
 try (ResultSet rs = ps.executeQuery())
 {
 if (rs.next())
 student = mapStudentRow(rs);
 }
 }
 if (student != null)
 populateChildData(con, student);
 return student;
 }
 catch (SQLException e)
 { 
    throw new DAOException("getStudentByEmail failed: " + e.getMessage(), e);
 }
 }
 /** {@inheritDoc} */


 @Override
 public List<StudentDTO> getAllStudents() throws DAOException
 {
 List<StudentDTO> list = new ArrayList<>();
 try
 { 
    Connection con = DAOConnection.getConnection(); 
    try (PreparedStatement ps = con.prepareStatement(SELECT_ALL_STUDENTS);
 ResultSet rs = ps.executeQuery())
 {
 while (rs.next())
 list.add(mapStudentRow(rs));
 }
 for (StudentDTO s : list)
 populateChildData(con, s);
 return list;
 }
 catch (SQLException e)
 { 
    throw new DAOException("getAllStudents failed: " + e.getMessage(), e);
 }
 }


 /**
 * {@inheritDoc}
 * * <p>Updates {@code student} and {@code student_details}, then fully
 * replaces hobbies and subjects (delete + re-insert).
 */


 @Override
 public void updateStudent(StudentDTO student) throws DAOException  //----update student----
 {
 if (student == null) 
 throw new DAOException("StudentDTO must not be null.");
 if (!studentIdExists(student.getStudentId()))
 throw new DAOException( "No student found with id " + student.getStudentId());
 validateForWrite(student, true);
 Connection con = null;
 try
 {
 con = DAOConnection.getConnection();
 con.setAutoCommit(false);
 // 1. Update student credentials 
try (PreparedStatement ps = con.prepareStatement(UPDATE_STUDENT_CREDENTIALS))
 {
 ps.setString(1, student.getEmailId());
 ps.setString(2, student.getPassword());
 ps.setInt(3, student.getStudentId());
 ps.executeUpdate();
 }



 // 2. Update student_details----------------------------------------------------------------------
 try (PreparedStatement ps = con.prepareStatement(UPDATE_DETAILS))
 {
 ps.setString(1, student.getName()); 
 ps.setBigDecimal(2, student.getFamilyIncome()); 
 ps.setDate(3, DBUtility.toSQLDate(student.getDateOfBirth())); 
 ps.setString(4, String.valueOf(student.getGender()));
 ps.setString(5, student.getAddress());
 ps.setString(6, student.getCountry());
 ps.setInt(7, student.getStudentId());
 ps.executeUpdate();
 }


 // 3. Replace hobbies------------------------------------------------------------------------------------
 try (PreparedStatement ps = con.prepareStatement(DELETE_HOBBIES))
 {
 ps.setInt(1, student.getStudentId());
 ps.executeUpdate();
 }
 insertHobbies(con, student.getStudentId(), student.getHobbies());


// 4. Replace subjects-----------------------------------------------------------------------------------
try (PreparedStatement ps = con.prepareStatement(DELETE_SUBJECTS))
 {
 ps.setInt(1, student.getStudentId());
 ps.executeUpdate();
 }
 insertSubjects(con, student.getStudentId(), student.getSubjects());
 con.commit();
 }
 catch (SQLException e)
 {
 rollback(con); 
 throw new DAOException("updateStudent failed: " + e.getMessage(), e);
 }
    finally
    {   
        resetAutoCommit(con);
    }
 }


 @Override 
public void deleteStudent(int studentId) throws DAOException   //----delete student----
 {
 if (!studentIdExists(studentId)) 
 throw new DAOException("No student found with id " + studentId);
 Connection con = null;
 try
 {
 con = DAOConnection.getConnection();
 con.setAutoCommit(false);
 // Delete child rows first (FK order) 
deleteByStudentId(con, DELETE_HOBBIES, studentId); 
deleteByStudentId(con, DELETE_SUBJECTS, studentId); 
deleteByStudentId(con, DELETE_DETAILS, studentId); 
deleteByStudentId(con, DELETE_STUDENT, studentId);
 con.commit();
 }
 catch (SQLException e)
 {
 rollback(con); 
 throw new DAOException("deleteStudent failed: " + e.getMessage(), e);
 }
    finally
    {
        resetAutoCommit(con);
    }
 }

 @Override 
public boolean emailExists(String emailId) throws DAOException
 {
 if (emailId == null || emailId.isBlank())
 return false;
 try
 { 
Connection con = DAOConnection.getConnection(); 
 try (PreparedStatement ps = con.prepareStatement(COUNT_BY_EMAIL))
 {
 ps.setString(1, emailId.trim());
 try (ResultSet rs = ps.executeQuery())
 {
    return rs.next();
 }
 }
 }
 catch (SQLException e)
 { 
throw new DAOException("emailExists check failed: " + e.getMessage(), e);
 }
 }

 @Override 
public boolean studentIdExists(int studentId) throws DAOException
 {
 try
 { 
Connection con = DAOConnection.getConnection(); 
 try (PreparedStatement ps = con.prepareStatement(COUNT_BY_ID))
 {
 ps.setInt(1, studentId);
 try (ResultSet rs = ps.executeQuery())
 {
 return rs.next();
 }
 }
 }
 catch (SQLException e)
 { 
    throw new DAOException("studentIdExists check failed: " + e.getMessage(), e);
 }
 }

 /** Maps a single row from the {@code student} table to a new DTO. */ 
private StudentDTO mapStudentRow(ResultSet rs) throws SQLException
 {
 StudentDTO s = new StudentDTO();
 s.setStudentId(rs.getInt("student_id"));
 s.setEmailId(rs.getString("email_id"));
 s.setPassword(rs.getString("password"));
 return s;	
} 
//Fills in {@code student_details}, {@code student_hobbies} and * {@code student_subjects} for a DTO that already has its {@code student_id}.

 private void populateChildData(Connection con, StudentDTO student)
 throws SQLException
 {
 int id = student.getStudentId();
 // details
 try (PreparedStatement ps = con.prepareStatement(SELECT_DETAILS_BY_ID))
 {
 ps.setInt(1, id);
 try (ResultSet rs = ps.executeQuery())
 {
 if (rs.next())
 {
 student.setName(rs.getString("name")); 
 student.setFamilyIncome(rs.getBigDecimal("family_income"));
 Date dob = rs.getDate("date_of_birth");
 if (dob != null) student.setDateOfBirth(DBUtility.toUtilDate(dob));
 String gStr = rs.getString("gender");
 if (gStr != null && !gStr.isEmpty())
 student.setGender(gStr.charAt(0)); 
 student.setAddress(rs.getString("address")); 
 student.setCountry(rs.getString("country"));
 }
 }
 }


 // hobbies---------------------------------------------------------------------------------------
 Set<String> hobbies = new HashSet<>(); 
 try (PreparedStatement ps = con.prepareStatement(SELECT_HOBBIES))
 {
 ps.setInt(1, id);
 try (ResultSet rs = ps.executeQuery())
 {
 while (rs.next()) hobbies.add(rs.getString("hobby").trim());
 }
 }
 student.setHobbies(hobbies);
 // subjects
 Set<String> subjects = new HashSet<>(); 
try (PreparedStatement ps = con.prepareStatement(SELECT_SUBJECTS))
 {
 ps.setInt(1, id);
 try (ResultSet rs = ps.executeQuery())
 {
 while (rs.next()) subjects.add(rs.getString("subject").trim());
 }
 }
 student.setSubjects(subjects);
 }
 private void insertDetails(Connection con, StudentDTO student)
 throws SQLException
 { 
try (PreparedStatement ps = con.prepareStatement(INSERT_DETAILS))
 {
 ps.setInt(1, student.getStudentId());
 ps.setString(2, student.getName()); 
 ps.setBigDecimal(3, student.getFamilyIncome()); 
 ps.setDate(4, DBUtility.toSQLDate(student.getDateOfBirth())); 
 ps.setString(5, String.valueOf(student.getGender()));
 ps.setString(6, student.getAddress());
 ps.setString(7, student.getCountry());
 ps.executeUpdate();
 }
 }
 /** Inserts all hobbies for a student. */ 
private void insertHobbies(Connection con, int studentId, Set<String> hobbies)
 throws SQLException
 {
 if (hobbies == null || hobbies.isEmpty()) return; 
 try (PreparedStatement ps = con.prepareStatement(INSERT_HOBBY))
 {
 for (String hobby : hobbies)
 {
 ps.setInt(1, studentId);
 ps.setString(2, hobby.trim());
 ps.addBatch();
 }
 ps.executeBatch();
 }
}
 /** Inserts all subjects for a student. */ 
private void insertSubjects(Connection con, int studentId, Set<String> subjects)
 throws SQLException
 {
 if (subjects == null || subjects.isEmpty()) return; 
 try (PreparedStatement ps = con.prepareStatement(INSERT_SUBJECT))
 {
 for (String subject : subjects)
 {
 ps.setInt(1, studentId);
 ps.setString(2, subject.trim());
 ps.addBatch();
 }
 ps.executeBatch();
 }
 }

 /** Generic helper for single-parameter DELETE statements. */ 
 private void deleteByStudentId(Connection con, String sql, int studentId)
 throws SQLException
 { 
    try (PreparedStatement ps = con.prepareStatement(sql))
 {
 ps.setInt(1, studentId);
 ps.executeUpdate();
 }
}
 private void rollback(Connection con)
 {
 if (con != null)
 {
 try 
{ 
con.rollback(); 
}
 catch (SQLException ignored) {}
 }
 }
 private void resetAutoCommit(Connection con)
 {
 if (con != null)
 {
 try 
{ 
con.setAutoCommit(true); 
}
 catch (SQLException ignored) {}
 }
}
 private void validateForWrite(StudentDTO student, boolean isUpdate)
 throws DAOException
 {
if (isUpdate && student.getStudentId() <= 0) 
throw new DAOException("studentId must be > 0 for an update."); 
if (student.getEmailId() == null || student.getEmailId().isBlank()) 
throw new DAOException("emailId must not be null or blank."); 
if (student.getPassword() == null || student.getPassword().isBlank()) 
throw new DAOException("password must not be null or blank."); 
if (student.getName() == null || student.getName().isBlank()) 
throw new DAOException("name must not be null or blank.");
if (student.getFamilyIncome() == null || student.getFamilyIncome().compareTo(BigDecimal.ZERO) < 0) 
throw new DAOException("familyIncome must be a non-negative value.");
if (student.getDateOfBirth() == null) 
throw new DAOException("dateOfBirth must not be null."); 
if (student.getDateOfBirth().compareTo(new java.util.Date())>0) 
throw new DAOException("dateOfBirth cannot be in the future."); 
char g = Character.toUpperCase(student.getGender());
if (g != 'M' && g != 'F') throw new DAOException("gender must be M or F"); 
 if (student.getAddress() == null || student.getAddress().isBlank()) throw new DAOException("address must not be null or blank."); 
 if (student.getCountry() == null || student.getCountry().isBlank()) throw new DAOException("country must not be null or blank.");
 }
}