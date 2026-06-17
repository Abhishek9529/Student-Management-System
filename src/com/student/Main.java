package com.student;

import java.util.List;
import java.util.Scanner;

// Main class - Menu driven application
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();
        int choice;

        System.out.println("==========================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM");
        System.out.println("==========================================");

        do {
            System.out.println("\n---------- MAIN MENU ----------");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            // Handle invalid input
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number (1-6).");
                sc.next(); // clear invalid input
                choice = 0;
                continue;
            }
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    // Add Student
                    System.out.println("\n--- Add New Student ---");
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age;
                    try {
                        age = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid age! Please enter a valid number.");
                        break;
                    }

                    Student newStudent = new Student(name, email, course, age);
                    boolean added = dao.addStudent(newStudent);

                    if (added) {
                        System.out.println("Student added successfully!");
                    } else {
                        System.out.println("Failed to add student. Please try again.");
                    }
                    break;

                case 2:
                    // View All Students
                    System.out.println("\n--- All Students ---");
                    List<Student> students = dao.getAllStudents();

                    if (students.isEmpty()) {
                        System.out.println("No students found in the database.");
                    } else {
                        System.out.println("------------------------------------------------------------");
                        for (Student s : students) {
                            System.out.println(s);
                        }
                        System.out.println("------------------------------------------------------------");
                        System.out.println("Total Students: " + students.size());
                    }
                    break;

                case 3:
                    // Search Student By ID
                    System.out.println("\n--- Search Student ---");
                    System.out.print("Enter Student ID: ");
                    int searchId;
                    try {
                        searchId = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID! Please enter a valid number.");
                        break;
                    }

                    Student found = dao.getStudentById(searchId);
                    if (found != null) {
                        System.out.println("Student Found:");
                        System.out.println(found);
                    } else {
                        System.out.println("Student with ID " + searchId + " not found.");
                    }
                    break;

                case 4:
                    // Update Student
                    System.out.println("\n--- Update Student ---");
                    System.out.print("Enter Student ID to update: ");
                    int updateId;
                    try {
                        updateId = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID! Please enter a valid number.");
                        break;
                    }

                    // Check if student exists
                    Student existing = dao.getStudentById(updateId);
                    if (existing == null) {
                        System.out.println("Student with ID " + updateId + " not found.");
                        break;
                    }

                    System.out.println("Current Details: " + existing);
                    System.out.println("Enter new details:");

                    System.out.print("Enter Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String newEmail = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String newCourse = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int newAge;
                    try {
                        newAge = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid age! Please enter a valid number.");
                        break;
                    }

                    Student updatedStudent = new Student(updateId, newName, newEmail, newCourse, newAge);
                    boolean updated = dao.updateStudent(updatedStudent);

                    if (updated) {
                        System.out.println("Student updated successfully!");
                    } else {
                        System.out.println("Failed to update student.");
                    }
                    break;

                case 5:
                    // Delete Student
                    System.out.println("\n--- Delete Student ---");
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId;
                    try {
                        deleteId = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID! Please enter a valid number.");
                        break;
                    }

                    // Confirm before deleting
                    Student toDelete = dao.getStudentById(deleteId);
                    if (toDelete == null) {
                        System.out.println("Student with ID " + deleteId + " not found.");
                        break;
                    }

                    System.out.println("Are you sure you want to delete: " + toDelete.getName() + "? (yes/no)");
                    String confirm = sc.nextLine();

                    if (confirm.equalsIgnoreCase("yes")) {
                        boolean deleted = dao.deleteStudent(deleteId);
                        if (deleted) {
                            System.out.println("Student deleted successfully!");
                        } else {
                            System.out.println("Failed to delete student.");
                        }
                    } else {
                        System.out.println("Delete operation cancelled.");
                    }
                    break;

                case 6:
                    System.out.println("\nThank you for using Student Management System!");
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter a number between 1 and 6.");
            }

        } while (choice != 6);

        sc.close();
    }
}
