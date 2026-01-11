package org.example.model;

public class Student {

    private int studentId;
    private String name;
    private int age;
    private String grade;
    private String contact;

    public Student(int studentId, String name, int age, String grade, String contact) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.contact = contact;
    }

    // Getters & Setters
    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    @Override
    public String toString() {
        return String.format(
                "%-10d %-15s %-5d %-8s %-12s",
                studentId, name, age, grade, contact
        );
    }
}
