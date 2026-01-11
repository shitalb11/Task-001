package org.example.util;

public class ValidationUtils {

    public static boolean isValidAge(int age) {
        return age > 0;
    }

    public static boolean isValidGrade(String grade) {
        return grade.matches("[A-F]");
    }

    public static boolean isValidName(String name) {
        return name != null && name.matches("[A-Za-z ]+");
    }

    public static boolean isValidContact(String contact) {
        return contact.matches("\\d{10}");
    }
}
