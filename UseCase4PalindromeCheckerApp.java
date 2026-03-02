/**
 * ===============================================================
 * MAIN CLASS - UseCase4PalindromeCheckerApp
 * ===============================================================
 *
 * Use Case 4: Character Array Based Palindrome Check
 *
 * Description:
 * This class checks whether a given string is a
 * palindrome by converting the string into a
 * character array and comparing characters
 * using the two-pointer technique.
 *
 * This method avoids creating additional
 * string objects and improves efficiency.
 *
 * @author Developer
 * @version 1.0
 */

import java.util.Scanner;

public class UseCase4PalindromeCheckerApp {

    /**
     * Application entry point.
     *
     * @param args Command-line arguments
     */

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the Palindrome Checker Management System");
        System.out.println("Version : 1.0");
        System.out.println("System initialized successfully.");

        System.out.print("\nEnter a string: ");
        String input = sc.nextLine();

        // Convert string to character array
        char[] chars = input.toCharArray();

        int start = 0;
        int end = chars.length - 1;

        boolean isPalindrome = true;

        // Two-pointer comparison
        while (start < end) {

            if (chars[start] != chars[end]) {
                isPalindrome = false;
                break;
            }

            start++;
            end--;
        }

        // Display result
        if (isPalindrome) {
            System.out.println("\nResult: The string is a Palindrome.");
        } else {
            System.out.println("\nResult: The string is NOT a Palindrome.");
        }

        sc.close();
    }
}