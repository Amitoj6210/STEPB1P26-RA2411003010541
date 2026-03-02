/**
 * ===============================================================
 * MAIN CLASS - UseCase8PalindromeCheckerApp
 * ===============================================================
 *
 * Use Case 8: Linked List Based Palindrome Checker
 *
 * Description:
 * This class checks whether a given string is a
 * palindrome using a Singly Linked List.
 *
 * Steps:
 * 1. Convert string characters into linked list nodes
 * 2. Find the middle using fast and slow pointers
 * 3. Reverse the second half of the list
 * 4. Compare both halves
 *
 * @author Developer
 * @version 1.0
 */

import java.util.Scanner;

public class UseCase8PalindromeCheckerApp {

    // Node class for linked list
    static class Node {
        char data;
        Node next;

        Node(char data) {
            this.data = data;
            this.next = null;
        }
    }

    // Function to reverse linked list
    static Node reverse(Node head) {

        Node prev = null;
        Node current = head;

        while (current != null) {

            Node next = current.next;
            current.next = prev;

            prev = current;
            current = next;
        }

        return prev;
    }

    // Function to check palindrome
    static boolean isPalindrome(Node head) {

        if (head == null || head.next == null) {
            return true;
        }

        Node slow = head;
        Node fast = head;

        // Find middle
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Reverse second half
        Node secondHalf = reverse(slow);

        Node firstHalf = head;

        // Compare halves
        while (secondHalf != null) {

            if (firstHalf.data != secondHalf.data) {
                return false;
            }

            firstHalf = firstHalf.next;
            secondHalf = secondHalf.next;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the Palindrome Checker Management System");
        System.out.println("Version : 1.0");
        System.out.println("System initialized successfully.");

        System.out.print("\nEnter a string: ");
        String input = sc.nextLine();

        Node head = null;
        Node tail = null;

        // Convert string to linked list
        for (char c : input.toCharArray()) {

            Node newNode = new Node(c);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        boolean result = isPalindrome(head);

        if (result) {
            System.out.println("\nResult: The string is a Palindrome.");
        } else {
            System.out.println("\nResult: The string is NOT a Palindrome.");
        }

        sc.close();
    }
}