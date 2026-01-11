package org.example.service;

import org.example.model.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentManager {

    private final List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("✅ Student added successfully.");
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("⚠ No students found.");
            return;
        }

        System.out.printf("%-10s %-15s %-5s %-8s %-12s%n",
                "ID", "Name", "Age", "Grade", "Contact");
        System.out.println("------------------------------------------------");

        for (Student s : students) {
            System.out.println(s);
        }
    }

    public Student searchById(int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                return s;
            }
        }
        return null;
    }

    public Student searchByName(String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }

    public boolean deleteStudent(int id) {
        Student student = searchById(id);
        if (student != null) {
            students.remove(student);
            return true;
        }
        return false;
    }
}
