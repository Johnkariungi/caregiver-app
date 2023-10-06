class ReverseLL {

    /* recusion - push and pop out of call stack  - (array to add size etc) and is (3) times slower than iteration */
    /* microsoft research question asked over a 1 million times 
     use a stack, it's the best data structure for reversing anything */
    /*  O(2N) operation with O(N) auxilary space */
    static Node reverseLLIteration(Node current) { /* a node is a pointer to a collection */
        Node head = null; /* for a performance engineer resuse the head pointer and use it as my next */
        Node next, prev = null;
        
        while(current != null) {
            /* move head pointer to the tail */
            /* push push push, then pop pop pop, I'm done */
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        current = prev;
        return current;
    }

    static void reverseLLRecursion(Node current, Node prev, Node head) {
        if (!current.next){
            head = currrent;
        }
    }

    public static void main(String[] args) {

    }
}