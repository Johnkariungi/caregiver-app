class CircularLL {
    /** don't memorize, nothing to memorize but repeat to know how it's done, database question */
    static class Node {
        Node next;
        int data;
        /* private Node(int d) {
            data = d;
            next = null;
        } */
    }
    static Node head = null;
    /** Check if LL is circular
     *  while (fast != null && fast != slow) {
     *  and when slow meets == fast => circular 
     * }
     * return false if fast == null
     * In SQL it's the deadlock so find where they meet to remove this deadlock */

     static boolean isCircularLL(Node node) {
         /** check if head is empty */
         if (head == null) {
             head = node; /** assign node to head */
         }
         /** both start at head */
        Node fast_ptr = node.next, slow_ptr = node;

        while(fast_ptr != null && fast_ptr != slow_ptr) {
            /** depending on the # elements, 
             * it's not true that they meet in the middle of the circle, 
             * odd or even */
            if (slow_ptr == fast_ptr) {
                /** it's not where the loop meets */
                return true;
                /** Distance travelled probelm, keep the slow at the begining, the head then, 
                 * move the fast where they met then keep moving both at the common speed */

                 /** it works coz of the distance formula 
                  * 
                 */
            }
        }
        /** loop stoped cause it's circular */
        return (fast_ptr == node);
     }

     static Node insertNode(int data) {
        Node temp = new Node();
        temp.data = data;
        temp.next = null;
        return temp;
     }

     static void main(String[] args) {
        Node head = new insertNode(1);
        head.next = insertNode(2);
        head.next.next = insertNode(3);
        head.next.next.next = insertNode(4);

        System.out.print(isCircularLL(head) ? "Yes\n" : "No\n");

        /** make linked list circular */
        head.next.next.next.next = head;
        System.out.print(isCircularLL(head) ? "Yes\n" : "No\n");
     }
} 
