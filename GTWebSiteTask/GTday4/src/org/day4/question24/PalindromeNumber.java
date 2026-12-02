package org.day4.question24;

/*
Description: Verify the number is palindrome number or not

Example:
--------
Input  = 141
Output = Palindrome
*/

public class PalindromeNumber {

    public static void checkPalindrome(int num) {
        int original = num;        // Save the original number before modifying it
        int rev = 0;

        while (num > 0) {          // Negative numbers (e.g., -141) are not palindromes
            int digit = num % 10;
            rev = rev * 10 + digit;
            num /= 10;
        }

        if (original == rev) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }

    public static void main(String[] args) {
        checkPalindrome(141); // Output: Palindrome
        checkPalindrome(123); // Output: Not Palindrome
    }
}
