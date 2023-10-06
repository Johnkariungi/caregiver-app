class PalindromeLL {
    /** dont' memorize but understand the problem, doing it over and over for muscle memory */
    class Node {
        Node next;
        int data;
        private Node(int d) {
            data = d;
            next = null;
        }
    }
 
    /** using a stack, find the mid point using 2 pointers that start at the begining */
    static boolean isPalidrome(Node node) {
        Node slow_ptr = node, fast_ptr = node;
        slow_ptr = fast_ptr; 
        fast_ptr = slow_ptr + (slow_ptr);
        while (fast_ptr != null && fast_ptr.next != null) {

        }
    }
}