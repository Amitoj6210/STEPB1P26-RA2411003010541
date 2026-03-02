/**
 * ===============================================================
 * INTERFACE : PalindromeStrategy
 * ===============================================================
 *
 * Description:
 * This interface defines the contract for different
 * palindrome checking strategies.
 *
 * Any class implementing this interface must provide
 * an implementation of the isPalindrome() method.
 *
 */

public interface PalindromeStrategy {

    /**
     * Checks whether the given input string is a palindrome.
     *
     * @param input String to validate
     * @return true if palindrome, false otherwise
     */

    boolean isPalindrome(String input);
}