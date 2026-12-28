/**
 * NumberPattern.java
 * Prints a right-angled triangle number pattern using nested for loops.
 */
public class NumberPattern {
    public static void printPattern(int rows) {
        if (rows <= 0) {
            System.out.println("Rows must be positive.");
            return;
        }
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Number Pattern (5 rows) ===");
        printPattern(5);
    }
}
