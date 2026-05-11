package com.sms.dao;

import com.sms.model.Student;
import java.util.List;

public interface StudentDAO {
    void addStudent(Student student);
    Student getStudentById(int id);
    List<Student> getAllStudents();
    List<Student> searchByName(String name);
    List<Student> getStudentsByDepartment(String department);
    void updateStudent(Student student);
    void deleteStudent(int id);
    void initializeTable();
}
