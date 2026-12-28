/**
 * ArmstrongNumber.java
 * Checks if a non-negative integer is an Armstrong (narcissistic) number.
 */
public class ArmstrongNumber {
    public static boolean isArmstrong(int num) {
        if (num < 0) {
            return false;
        }
        int digits = String.valueOf(num).length();
        int temp = num;
        int sum = 0;
        while (temp > 0) {
            int d = temp % 10;
            sum += (int) Math.pow(d, digits);
            temp /= 10;
        }
        return sum == num;
    }

    public static void main(String[] args) {
        int[] tests = {153, 370, 9474, 123, 0, 1, -153};
        System.out.println("=== Armstrong Number Checker ===");
        for (int n : tests) {
            System.out.println("Input: " + n + " -> " + (isArmstrong(n) ? "Armstrong" : "Not Armstrong"));
        }
    }
}
