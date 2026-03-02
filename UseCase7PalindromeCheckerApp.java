/**
 * ===============================================================
 * MAIN CLASS - UseCase7PalindromeCheckerApp
 * ===============================================================
 *
 * Use Case 7: Deque-Based Optimized Palindrome Checker
 *
 * Description:
 * This class checks whether a given string is a
 * palindrome using a Deque (Double Ended Queue).
 *
 * Characters are inserted into the deque and then
 * compared by removing elements from both ends.
 *
 * This method efficiently checks palindrome
 * without requiring separate data structures
 * for reversal.
 *
 * @author Developer
 * @version 1.0
 */

import java.util.Scanner;
import java.util.ArrayDeque;
import java.util.Deque;

public class UseCase7PalindromeCheckerApp {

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

        Deque<Character> deque = new ArrayDeque<>();

        // Insert characters into deque
        for (char c : input.toCharArray()) {
            deque.add(c);
        }

        boolean isPalindrome = true;

        // Compare front and rear characters
        while (deque.size() > 1) {

            char first = deque.removeFirst();
            char last = deque.removeLast();

            if (first != last) {
                isPalindrome = false;
                break;
            }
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