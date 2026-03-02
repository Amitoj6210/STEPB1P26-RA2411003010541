/**
 * ===============================================================
 * CLASS : DequeStrategy
 * ===============================================================
 *
 * Description:
 * This class provides a Deque based implementation
 * of the PalindromeStrategy interface.
 *
 * It compares characters from both ends
 * using removeFirst() and removeLast().
 *
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeStrategy implements PalindromeStrategy {

    /**
     * Implements palindrome validation using Deque.
     *
     * @param input String to validate
     * @return true if palindrome, false otherwise
     */

    public boolean isPalindrome(String input) {

        Deque<Character> deque = new ArrayDeque<>();

        // Add characters to deque
        for(char c : input.toCharArray()) {
            deque.add(c);
        }

        // Compare from both ends
        while(deque.size() > 1) {

            if(deque.removeFirst() != deque.removeLast()) {
                return false;
            }
        }

        return true;
    }
}