/**
 * ===============================================================
 * MAIN CLASS - UseCase2PalindromeCheckerApp
 * ===============================================================
 *
 * Use Case 2: Print a Hardcoded Palindrome Result
 *
 * Description:
 * This class checks whether a hardcoded string
 * is a palindrome and prints the result.
 *
 * At this stage, the application:
 * - Uses a predefined string
 * - Checks whether it reads the same forward and backward
 * - Displays the result on the console
 *
 * @author Developer
 * @version 1.0
 */

public class UseCase2PalindromeCheckerApp {

    /**
     * Application entry point.
     *
     * @param args Command-line arguments
     */

    public static void main(String[] args) {

        // Hardcoded string
        String word = "madam";

        // Reverse the string
        String reversed = "";

        for (int i = word.length() - 1; i >= 0; i--) {
            reversed += word.charAt(i);
        }

        // Check palindrome condition
        if (word.equals(reversed)) {
            System.out.println("Word: " + word);
            System.out.println("Result: It is a Palindrome.");
        } else {
            System.out.println("Word: " + word);
            System.out.println("Result: It is NOT a Palindrome.");
        }

    }
}