/**
 * Tata InnoVent Week 1 - Day 3: Java Fundamentals
 * Student: THESANTH V (7376251CS454)
 *
 * Covers:
 * 1. Java program structure & 2. Main method
 * 3. Variables, 4. int, 5. double, 6. float, 7. char, 8. String, 9. boolean
 * 10. Type casting (widening & narrowing)
 * 11. Scanner input
 * 12. System.out.println
 * 13. Arithmetic operators
 * 14. Comparison operators
 * 15. Logical operators
 */

import java.util.Scanner;

public class Basics {
    public static void main(String[] args) {
        System.out.println("=== 1-9. Java Structure, Variables & Data Types ===");
        int year = 2;
        double cgpa = 8.75;
        float pi = 3.14f;
        char grade = 'A';
        String studentName = "THESANTH V";
        boolean isActive = true;

        System.out.println("Student: " + studentName);
        System.out.println("Year (int): " + year);
        System.out.println("CGPA (double): " + cgpa);
        System.out.println("Pi (float): " + pi);
        System.out.println("Grade (char): " + grade);
        System.out.println("Active (boolean): " + isActive);

        System.out.println("\n=== 10. Type Casting ===");
        int intVal = 24;
        double widened = intVal; // Implicit widening: int -> double
        double rawScore = 96.8;
        int narrowed = (int) rawScore; // Explicit narrowing: double -> int
        System.out.println("Widened int to double: " + widened);
        System.out.println("Narrowed double to int: " + narrowed);

        System.out.println("\n=== 13. Arithmetic Operators ===");
        int a = 15, b = 4;
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));

        System.out.println("\n=== 14. Comparison Operators ===");
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a <= 15: " + (a <= 15));

        System.out.println("\n=== 15. Logical Operators ===");
        boolean hasJava = true;
        boolean hasGit = true;
        boolean hasBug = false;
        System.out.println("hasJava && hasGit: " + (hasJava && hasGit));
        System.out.println("hasJava || hasBug: " + (hasJava || hasBug));
        System.out.println("!hasBug: " + (!hasBug));

        System.out.println("\n=== 11 & 12. Scanner Input & System.out.println ===");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your favorite topic: ");
        String topic = scanner.hasNextLine() ? scanner.nextLine() : "Java OOP";
        System.out.println("You entered: " + topic);
        scanner.close();
    }
}
