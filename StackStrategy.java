/**
 * ===============================================================
 * CLASS : StackStrategy
 * ===============================================================
 *
 * Description:
 * This class provides a Stack based implementation
 * of the PalindromeStrategy interface.
 *
 * It uses LIFO behavior to reverse characters
 * and compare them with the original sequence.
 *
 */

import java.util.Stack;

public class StackStrategy implements PalindromeStrategy {

    /**
     * Implements palindrome validation using Stack.
     *
     * @param input String to validate
     * @return true if palindrome, false otherwise
     */

    public boolean isPalindrome(String input) {

        // Create a stack to store characters
        Stack<Character> stack = new Stack<>();

        // Push characters onto stack
        for(char c : input.toCharArray()) {
            stack.push(c);
        }

        // Compare by popping from stack
        for(char c : input.toCharArray()) {
            if(c != stack.pop()) {
                return false;
            }
        }

        return true;
    }
}