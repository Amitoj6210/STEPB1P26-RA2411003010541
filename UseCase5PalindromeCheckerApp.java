/**
 * ===============================================================
 * MAIN CLASS - UseCase5PalindromeCheckerApp
 * ===============================================================
 *
 * Use Case 5: Stack-Based Palindrome Checker
 *
 * Description:
 * This class checks whether a given string is a
 * palindrome using a Stack data structure.
 *
 * Characters are pushed onto the stack and then
 * popped to compare with the original string.
 *
 * @author Developer
 * @version 1.0
 */

import java.util.Scanner;
import java.util.Stack;

public class UseCase5PalindromeCheckerApp {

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

        Stack<Character> stack = new Stack<>();

        // Push characters into stack
        for (char c : input.toCharArray()) {
            stack.push(c);
        }

        boolean isPalindrome = true;

        // Pop and compare characters
        for (char c : input.toCharArray()) {

            if (c != stack.pop()) {
                isPalindrome = false;
                break;
            }
        }

        // Print result
        if (isPalindrome) {
            System.out.println("\nResult: The string is a Palindrome.");
        } else {
            System.out.println("\nResult: The string is NOT a Palindrome.");
        }

        sc.close();
    }
}