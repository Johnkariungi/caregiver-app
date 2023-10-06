class IsPalindroneSinglyLlASCII {
    /** if singly LL is palindrome */
    Node head, slow_ptr, fast_ptr, second_half;
    class Node {
        int data;
        Node next;
        private Node(int d) {
            data = d;
            next = null;
        }
    }

    boolean isPalindrome(Node head) {
        slow_ptr = head;
        fast_ptr = head;
        Node prev_of_slow_ptr = head;
        Node mid_node = null; /** for odd size ll */
        boolean res = true; /** initialize result */

        /** if LL isn't null, base cases */
        if (head != null && head.next != null) {
            /** 1st is null even LL && 2nd null is odd LL */
            while(fast_ptr != null && fast_ptr.next != null) {
                /** initialize fast pointer, move twice as fast as slow */
                fast_ptr = fast_ptr.next.next;
                /** prev of slow_ptr as special case for LL with odd elements */
                prev_of_slow_ptr = slow_ptr;
                slow_ptr = slow_ptr.next;
            }
        }
    }

    void reverse() {
        Node prev = null;
        Node current = second_half;
        Node next;
        while(current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        second_half = prev;
    }

    public static void main(String[] args) {

    }
}