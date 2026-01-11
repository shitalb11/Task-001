package org.example.main;

import org.example.model.Student;
import org.example.service.StudentManager;
import org.example.util.ValidationUtils;

import java.util.Scanner;

public class StudentInformationSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {
            System.out.println("\n===== STUDENT INFORMATION SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Search Student by Name");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("❌ Invalid input!");
                scanner.next();
                continue;
            }

            switch (choice) {

                case 1 -> {
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    if (!ValidationUtils.isValidName(name)) {
                        System.out.println("❌ Invalid name.");
                        break;
                    }

                    System.out.print("Enter Age: ");
                    int age = scanner.nextInt();
                    if (!ValidationUtils.isValidAge(age)) {
                        System.out.println("❌ Invalid age.");
                        break;
                    }

                    scanner.nextLine();
                    System.out.print("Enter Grade (A-F): ");
                    String grade = scanner.nextLine().toUpperCase();
                    if (!ValidationUtils.isValidGrade(grade)) {
                        System.out.println("❌ Invalid grade.");
                        break;
                    }

                    System.out.print("Enter Contact (10 digits): ");
                    String contact = scanner.nextLine();
                    if (!ValidationUtils.isValidContact(contact)) {
                        System.out.println("❌ Invalid contact.");
                        break;
                    }

                    manager.addStudent(new Student(id, name, age, grade, contact));
                }

                case 2 -> manager.viewStudents();

                case 3 -> {
                    System.out.print("Enter Student ID: ");
                    int id = scanner.nextInt();
                    Student s = manager.searchById(id);
                    System.out.println(s != null ? s : "❌ Student not found.");
                }

                case 4 -> {
                    scanner.nextLine();
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    Student s = manager.searchByName(name);
                    System.out.println(s != null ? s : "❌ Student not found.");
                }

                case 5 -> {
                    System.out.print("Enter Student ID: ");
                    int id = scanner.nextInt();
                    boolean removed = manager.deleteStudent(id);
                    System.out.println(removed ? "✅ Deleted successfully." : "❌ Student not found.");
                }

                case 6 -> {
                    System.out.println("👋 Exiting system...");
                    return;
                }

                default -> System.out.println("❌ Invalid choice.");
            }
        }
    }
}
