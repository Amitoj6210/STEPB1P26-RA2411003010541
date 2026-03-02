/**
 * ===============================================================
 * MAIN CLASS - UseCase3PalindromeCheckerApp
 * ===============================================================
 *
 * Use Case 3: Palindrome Check Using String Reverse
 *
 * Description:
 * This class checks whether a given string is a
 * palindrome by reversing the string and comparing
 * it with the original.
 *
 * At this stage, the application:
 * - Uses a loop to reverse the string
 * - Compares the original and reversed strings
 * - Displays whether the string is a palindrome
 *
 * @author Developer
 * @version 1.0
 */

import java.util.Scanner;

public class UseCase3PalindromeCheckerApp {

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

        // Reverse the string
        String reversed = "";

        for (int i = input.length() - 1; i >= 0; i--) {
            reversed = reversed + input.charAt(i);
        }

        // Compare original and reversed strings
        if (input.equals(reversed)) {
            System.out.println("\nResult: The string is a Palindrome.");
        } else {
            System.out.println("\nResult: The string is NOT a Palindrome.");
        }

        sc.close();
    }
}