/**
 * ===============================================================
 * MAIN CLASS - UseCase13PalindromeCheckerApp
 * ===============================================================
 *
 * Use Case 13: Performance Comparison
 *
 * Description:
 * This class compares the execution time of
 * different palindrome checking approaches.
 *
 * Algorithms compared:
 * 1. String Reverse Method
 * 2. Stack Based Method
 *
 * Execution time is measured using System.nanoTime().
 *
 * @author Developer
 * @version 1.0
 */

import java.util.Scanner;
import java.util.Stack;

public class UseCase13PalindromeCheckerApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the Palindrome Checker Performance Analyzer");
        System.out.println("Version : 1.0");

        System.out.print("\nEnter a string: ");
        String input = sc.nextLine();

        // ---------- Algorithm 1 : String Reverse ----------

        long start1 = System.nanoTime();

        String reversed = "";
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed += input.charAt(i);
        }

        boolean result1 = input.equals(reversed);

        long end1 = System.nanoTime();

        long timeReverse = end1 - start1;

        // ---------- Algorithm 2 : Stack ----------

        long start2 = System.nanoTime();

        Stack<Character> stack = new Stack<>();

        for (char c : input.toCharArray()) {
            stack.push(c);
        }

        boolean result2 = true;

        for (char c : input.toCharArray()) {
            if (c != stack.pop()) {
                result2 = false;
                break;
            }
        }

        long end2 = System.nanoTime();

        long timeStack = end2 - start2;

        // ---------- Display Results ----------

        System.out.println("\nReverse Method Result: " + result1);
        System.out.println("Execution Time (Reverse): " + timeReverse + " ns");

        System.out.println("\nStack Method Result: " + result2);
        System.out.println("Execution Time (Stack): " + timeStack + " ns");

        sc.close();
    }
}