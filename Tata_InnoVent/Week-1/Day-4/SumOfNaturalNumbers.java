/**
 * SumOfNaturalNumbers.java
 * Computes the sum of first N natural numbers using a for loop.
 */
public class SumOfNaturalNumbers {
    public static long sumNatural(int n) {
        if (n <= 0) {
            return 0;
        }
        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] tests = {10, 1, 0, -5, 100};
        System.out.println("=== Sum of Natural Numbers ===");
        for (int n : tests) {
            System.out.println("N = " + n + " -> Sum = " + sumNatural(n));
        }
    }
}
