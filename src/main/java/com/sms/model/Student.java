package com.sms.model;

public class Student {
    private int id;
    private String name;
    private String email;
    private String phone;
    private String department;
    private double cgpa;
    private int year;

    public Student() {}

    public Student(String name, String email, String phone, String department, double cgpa, int year) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.cgpa = cgpa;
        this.year = year;
    }

    public Student(int id, String name, String email, String phone, String department, double cgpa, int year) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.cgpa = cgpa;
        this.year = year;
    }

    // Getters
    public int getId()           { return id; }
    public String getName()      { return name; }
    public String getEmail()     { return email; }
    public String getPhone()     { return phone; }
    public String getDepartment(){ return department; }
    public double getCgpa()      { return cgpa; }
    public int getYear()         { return year; }

    // Setters
    public void setId(int id)                  { this.id = id; }
    public void setName(String name)            { this.name = name; }
    public void setEmail(String email)          { this.email = email; }
    public void setPhone(String phone)          { this.phone = phone; }
    public void setDepartment(String department){ this.department = department; }
    public void setCgpa(double cgpa)            { this.cgpa = cgpa; }
    public void setYear(int year)               { this.year = year; }

    @Override
    public String toString() {
        return String.format("| %-4d | %-20s | %-25s | %-12s | %-12s | %-5.2f | %-4d |",
                id, name, email, phone, department, cgpa, year);
    }
}
