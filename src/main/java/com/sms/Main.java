package com.sms;

import com.sms.service.StudentService;

import java.util.Scanner;

public class Main {

    private static final StudentService service = new StudentService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║     STUDENT MANAGEMENT SYSTEM v1.0       ║");
        System.out.println("║     Java + SQLite Backend                 ║");
        System.out.println("╚══════════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1  -> addStudent();
                case 2  -> service.viewAllStudents();
                case 3  -> searchStudent();
                case 4  -> viewByDepartment();
                case 5  -> viewById();
                case 6  -> updateStudent();
                case 7  -> deleteStudent();
                case 0  -> { running = false; System.out.println("\n👋 Goodbye! Exiting SMS..."); }
                default -> System.out.println("[!] Invalid choice. Try again.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n┌─────────────────────────────┐");
        System.out.println("│         MAIN MENU            │");
        System.out.println("├─────────────────────────────┤");
        System.out.println("│  1. Add Student              │");
        System.out.println("│  2. View All Students        │");
        System.out.println("│  3. Search by Name           │");
        System.out.println("│  4. Filter by Department     │");
        System.out.println("│  5. View Student by ID       │");
        System.out.println("│  6. Update Student           │");
        System.out.println("│  7. Delete Student           │");
        System.out.println("│  0. Exit                     │");
        System.out.println("└─────────────────────────────┘");
    }

    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        String name   = readString("Full Name       : ");
        String email  = readString("Email           : ");
        String phone  = readString("Phone           : ");
        String dept   = readString("Department      : ");
        double cgpa   = readDouble("CGPA (0-10)     : ");
        int    year   = readInt   ("Year (1-4)      : ");
        service.addStudent(name, email, phone, dept, cgpa, year);
    }

    private static void searchStudent() {
        String name = readString("Enter name to search: ");
        service.searchStudent(name);
    }

    private static void viewByDepartment() {
        String dept = readString("Enter department name: ");
        service.viewByDepartment(dept);
    }

    private static void viewById() {
        int id = readInt("Enter Student ID: ");
        service.viewStudent(id);
    }

    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        int    id    = readInt   ("Student ID      : ");
        String name  = readString("Full Name       : ");
        String email = readString("Email           : ");
        String phone = readString("Phone           : ");
        String dept  = readString("Department      : ");
        double cgpa  = readDouble("CGPA (0-10)     : ");
        int    year  = readInt   ("Year (1-4)      : ");
        service.updateStudent(id, name, email, phone, dept, cgpa, year);
    }

    private static void deleteStudent() {
        int id = readInt("Enter Student ID to delete: ");
        System.out.print("Are you sure? (yes/no): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
            service.deleteStudent(id);
        } else {
            System.out.println("[!] Delete cancelled.");
        }
    }

    // ── Input helpers ──────────────────────────────────────────
    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int val = Integer.parseInt(scanner.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("[!] Please enter a valid number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[!] Please enter a valid decimal number.");
            }
        }
    }
}
