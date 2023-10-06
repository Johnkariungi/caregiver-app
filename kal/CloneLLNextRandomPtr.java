import java.util.HashMap;
import java.util.Map;

class Node {
    Node next, random;
    int data;
    public Node(int _data) {
        data = _data;
        next = null;
        random = null;
    }
}

/** every node has a random pointer */
class CloneLLNextRandomPtr {
    
    static Node CopyListWithRandPtr(Node head) {
        /* Line 1: The first number N is the number of nodes in the list. 
        Then N numbers follow each corresponding to label of the nodes in order. 
        Then N more numbers follow corresponding to the index of the random node. 
        If index > N, index %= (N+1); if index == N, 
        then random pointer points to NULL.*/
        if (head == null)  { return null; }

        /** traverse orig LL */
        Node current = head;
        while (current != null) {
            /** take ptr to next node of orig list */
            Node next = current.next;
            /** duplicate each node of LL */
            Node duplicate = new Node(current.data);
            /** assoc each duplicate node with next child of orig node */
            current.next = duplicate;
            duplicate.next = next;

            /** adv to next node of orig list */
            current = (current.next).next;
        }
        /** update the random pointers of duplicated nodes */
        current = head;
        while (current != null) {
            /** if rand ptr 4 orig node exists, set it 4 clone */
            if (current.random != null) {
                (current.next).random = (current.random).next;
            } 
        }
    }

    static void printList(Node head) {
        while(head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
        System.out.print(" ");
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        /** assign rand ptrs */
        head.random = head.next.next.next;
        head.next.next.random = head.next;

        System.out.print("Orig list: ");
        printList(head);
        
        Node clone = CopyListWithRandPtr(head);
        System.out.print("\nCloned list: ");
        printList(clone);
    }
}