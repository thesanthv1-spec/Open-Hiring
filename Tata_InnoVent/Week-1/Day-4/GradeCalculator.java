/**
 * GradeCalculator.java
 * Calculates letter grade from numeric marks (0-100) using if-else-if.
 */
public class GradeCalculator {
    public static String calculateGrade(int marks) {
        if (marks < 0 || marks > 100) {
            return "Invalid marks (must be 0-100)";
        } else if (marks >= 90) {
            return "O (Outstanding)";
        } else if (marks >= 80) {
            return "A+ (Excellent)";
        } else if (marks >= 70) {
            return "A (Very Good)";
        } else if (marks >= 60) {
            return "B+ (Good)";
        } else if (marks >= 50) {
            return "B (Average)";
        } else {
            return "F (Needs Improvement)";
        }
    }

    public static void main(String[] args) {
        int[] testMarks = {95, 84, 72, 65, 50, 38, -5, 105};
        System.out.println("=== Grade Calculator ===");
        for (int m : testMarks) {
            System.out.println("Marks: " + m + " -> Grade: " + calculateGrade(m));
        }
    }
}
