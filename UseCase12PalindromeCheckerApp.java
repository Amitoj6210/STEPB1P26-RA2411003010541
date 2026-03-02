/**
 * ===============================================================
 * MAIN CLASS - UseCase12PalindromeCheckerApp
 * ===============================================================
 *
 * Use Case 12: Strategy Pattern for Palindrome Algorithms
 *
 * Description:
 * This class represents the entry point of the
 * Palindrome Checker Management System.
 *
 * At this stage the application:
 * - Accepts input string from user
 * - Allows user to choose palindrome strategy
 * - Executes selected algorithm
 * - Displays the result
 *
 * The goal is to demonstrate the Strategy Design Pattern.
 *
 * @author Developer
 * @version 1.0
 */

import java.util.Scanner;

public class UseCase12PalindromeCheckerApp {

    /**
     * Application entry point.
     *
     * This is the first method executed by the JVM
     * when the program starts.
     *
     * @param args Command-line arguments
     */

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the Palindrome Checker Management System");
        System.out.println("Version : 1.0");
        System.out.println("System initialized successfully.");

        System.out.print("\nEnter string to check: ");
        String input = sc.nextLine();

        System.out.println("\nChoose Strategy:");
        System.out.println("1. Stack Strategy");
        System.out.println("2. Deque Strategy");

        int choice = sc.nextInt();
        sc.nextLine();

        PalindromeStrategy strategy;

        if(choice == 1) {
            strategy = new StackStrategy();
        }
        else {
            strategy = new DequeStrategy();
        }

        boolean result = strategy.isPalindrome(input);

        System.out.println("\nPalindrome? " + result);

        sc.close();
    }
}