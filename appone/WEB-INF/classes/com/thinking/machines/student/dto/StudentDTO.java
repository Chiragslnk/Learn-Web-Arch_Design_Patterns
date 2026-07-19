package com.thinking.machines.student.dto;
import java.math.BigDecimal;
//import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
public class StudentDTO implements java.io.Serializable
{
 // student table fields
 private int studentId;
 private String emailId;
 private String password;

 // student_details fields
 private String name;
 private BigDecimal familyIncome;
 private java.util.Date dateOfBirth; //Change the field 
 private char gender;
 private String address;
 private String country;
 
// student_hobbies
 private Set<String> hobbies;

 // student_subjects
 private Set<String> subjects;

 public StudentDTO()
 {
 this.hobbies = new HashSet<>();
 this.subjects = new HashSet<>();
 }
 
 public int getStudentId()
 {
 return studentId;
 }
 public void setStudentId(int studentId)
 {
 this.studentId = studentId;
 }
 
 public String getEmailId()
 {
 return emailId;
 }
 public void setEmailId(String emailId)
 {
 this.emailId = emailId;
 }
 
 public String getPassword()
 {
 return password;
 }
 public void setPassword(String password)
 {
 this.password = password;
 }
 
 public String getName()
 {
 return name;
 }
 public void setName(String name)
 {
 this.name = name;
 }
 
 public BigDecimal getFamilyIncome()
 {
 return familyIncome;
 } public void setFamilyIncome(BigDecimal familyIncome)
 {
 this.familyIncome = familyIncome;
 }
 
//Change the getter
 public java.util.Date getDateOfBirth()
{
    return dateOfBirth;
}
 //Change the setter
public void setDateOfBirth(java.util.Date dateOfBirth)
{
    this.dateOfBirth = dateOfBirth;
}
 
 public char getGender()
 {
 return gender;
 }
 public void setGender(char gender)
 {
 this.gender = gender;
 }
 
 public String getAddress()
 {
 return address;
 }
 public void setAddress(String address)
 {
 this.address = address;
 }
 
 public String getCountry()
 {
 return country;
 }
 public void setCountry(String country)
 {
 this.country = country;
 }
 
 public Set<String> getHobbies()
 {
 return hobbies;
 }
 public void setHobbies(Set<String> hobbies)
 { 
 this.hobbies = (hobbies != null) ? hobbies : new HashSet<>();
 }
 public void addHobby(String hobby)
 {
 if (hobby != null && !hobby.isBlank())
 this.hobbies.add(hobby.trim());
 }
 public void removeHobby(String hobby)
 {
 this.hobbies.remove(hobby);
 }
 public Set<String> getSubjects()
 {
 return subjects;
 }
 public void setSubjects(Set<String> subjects)
 { this.subjects = (subjects != null) ? subjects : new HashSet<>();
 }
 public void addSubject(String subject)
 {
 if (subject != null && !subject.isBlank())
 this.subjects.add(subject.trim());
 }
 public void removeSubject(String subject)
 {
 this.subjects.remove(subject);
 }
 
 @Override
 public String toString()
 {
 return "StudentDTO{"
 + "studentId=" + studentId
 + ", emailId='" + emailId + '\''
 + ", name='" + name + '\''
 + ", familyIncome=" + familyIncome
 + ", dateOfBirth=" + dateOfBirth
 + ", gender=" + gender
 + ", country='" + country + '\''
 + ", hobbies=" + hobbies
 + ", subjects=" + subjects
 + '}';
 }
}