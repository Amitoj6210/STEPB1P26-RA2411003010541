/**
 * ===============================================================
 * MAIN CLASS - UseCase9PalindromeCheckerApp
 * ===============================================================
 *
 * Use Case 9: Recursive Palindrome Checker
 *
 * Description:
 * This class checks whether a given string is a
 * palindrome using recursion.
 *
 * The recursive function compares characters from
 * the beginning and end of the string until
 * the base condition is reached.
 *
 * @author Developer
 * @version 1.0
 */

import java.util.Scanner;

public class UseCase9PalindromeCheckerApp {

    /**
     * Recursive method to check palindrome
     */
    public static boolean checkPalindrome(String str, int start, int end) {

        // Base condition
        if (start >= end) {
            return true;
        }

        // If characters do not match
        if (str.charAt(start) != str.charAt(end)) {
            return false;
        }

        // Recursive call
        return checkPalindrome(str, start + 1, end - 1);
    }

    /**
     * Application entry point
     */

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the Palindrome Checker Management System");
        System.out.println("Version : 1.0");
        System.out.println("System initialized successfully.");

        System.out.print("\nEnter a string: ");
        String input = sc.nextLine();

        boolean result = checkPalindrome(input, 0, input.length() - 1);

        if (result) {
            System.out.println("\nResult: The string is a Palindrome.");
        } else {
            System.out.println("\nResult: The string is NOT a Palindrome.");
        }

        sc.close();
    }
}