/**
 * PalindromeNumber.java
 * Checks whether an integer is a palindrome using a while loop.
 */
public class PalindromeNumber {
    public static boolean isPalindrome(int num) {
        if (num < 0) {
            return false; // Negative numbers are not palindromes
        }
        int original = num;
        int reversed = 0;
        while (num > 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;
        }
        return original == reversed;
    }

    public static void main(String[] args) {
        int[] tests = {121, 12321, 123, 0, 7, -121};
        System.out.println("=== Palindrome Number Checker ===");
        for (int n : tests) {
            System.out.println("Input: " + n + " -> " + (isPalindrome(n) ? "Palindrome" : "Not Palindrome"));
        }
    }
}
