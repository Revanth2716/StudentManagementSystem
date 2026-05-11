package com.sms.service;

import com.sms.dao.StudentDAO;
import com.sms.dao.StudentDAOImpl;
import com.sms.model.Student;

import java.util.List;

public class StudentService {

    private final StudentDAO dao;

    public StudentService() {
        this.dao = new StudentDAOImpl();
        dao.initializeTable();
    }

    public void addStudent(String name, String email, String phone, String department, double cgpa, int year) {
        if (name == null || name.isBlank()) { System.out.println("[!] Name cannot be empty."); return; }
        if (!email.contains("@"))           { System.out.println("[!] Invalid email address."); return; }
        if (cgpa < 0 || cgpa > 10)          { System.out.println("[!] CGPA must be between 0 and 10."); return; }
        if (year < 1 || year > 4)           { System.out.println("[!] Year must be between 1 and 4."); return; }
        dao.addStudent(new Student(name, email, phone, department, cgpa, year));
    }

    public void viewAllStudents() {
        List<Student> students = dao.getAllStudents();
        if (students.isEmpty()) { System.out.println("[!] No students found."); return; }
        printTable(students);
    }

    public void searchStudent(String name) {
        List<Student> students = dao.searchByName(name);
        if (students.isEmpty()) { System.out.println("[!] No students found matching: " + name); return; }
        printTable(students);
    }

    public void viewByDepartment(String dept) {
        List<Student> students = dao.getStudentsByDepartment(dept);
        if (students.isEmpty()) { System.out.println("[!] No students in department: " + dept); return; }
        printTable(students);
    }

    public void updateStudent(int id, String name, String email, String phone, String department, double cgpa, int year) {
        Student existing = dao.getStudentById(id);
        if (existing == null) { System.out.println("[!] Student not found with ID: " + id); return; }
        dao.updateStudent(new Student(id, name, email, phone, department, cgpa, year));
    }

    public void deleteStudent(int id) {
        dao.deleteStudent(id);
    }

    public void viewStudent(int id) {
        Student s = dao.getStudentById(id);
        if (s == null) { System.out.println("[!] Student not found with ID: " + id); return; }
        printHeader();
        System.out.println(s);
        printFooter();
    }

    private void printTable(List<Student> students) {
        printHeader();
        students.forEach(System.out::println);
        printFooter();
        System.out.println("Total: " + students.size() + " student(s).\n");
    }

    private void printHeader() {
        System.out.println("\n" + "=".repeat(100));
        System.out.printf("| %-4s | %-20s | %-25s | %-12s | %-12s | %-5s | %-4s |%n",
                "ID", "Name", "Email", "Phone", "Department", "CGPA", "Year");
        System.out.println("=".repeat(100));
    }

    private void printFooter() {
        System.out.println("=".repeat(100));
    }
}
