class AddTwoNumbers {
    static Node head1, head2;

    static class Node {
        int data;
        Node next;
    
        public Node(int d) {
            data = d;
            next = null;
        }
    }
     /* Add the data of 2 LL and return the head node of the resultant list */
    Node addTwoNumbersReturnLL(Node l1, Node l2) {
        Node head = null, prev = null,temp = null;
        int curry = 0, sum;
        
        /* check if both lists have data */
        while (l1 != null && l2 != null) { 
            /* sum both lists that have data */
            sum = curry + (l1 != null ? l1.data : 0) + (l2 != null ? l2.data : 0);
            /** update curry */
            curry = (sum >= 10) ? 1 : 0;
            /** udate sum if greater than 10 */
            sum = sum % 10;
            /** create new node with sum as data */
            temp = new Node(sum);
            /** set head node */
            if (head == null) head = temp;
            else { prev.next = temp; } /** add if not head */
            /** set prev for next insert */
            prev = temp;
            /** move 1st and 2nd pointers to next node */
            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }
        if (curry > 0) temp.next = new Node(curry);
        return head;
    }

    void insert(int data) {
        Node head = null;
        /** create node and add data */
        Node newNode = new Node(data);
        /** make next as head */
        newNode.next = head;
        /** move head to point to new node */
        head = newNode;
    }

    void print(Node head) {
        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
        System.out.println(" ");
    }
    public static void main(String[] args) {
        AddTwoNumbers list = new AddTwoNumbers();
        /** create 1st LL */
        list.head1 = new Node(2);
        list.head1.next = new Node(4);
        list.head1.next.next = new Node(3);
        /** print LL */
        System.out.print("1st LL: ");
        list.print(head1);
        /** create 2nd LL */
        list.head2 = new Node(5);
        list.head2.next = new Node(6);
        list.head2.next.next = new Node(4);
        /** print LL */
        System.out.print("2nd LL: ");
        list.print(head2);
        /** add two LL */
        Node result = list.addTwoNumbersReturnLL(head1, head2);
        System.out.print("Result LL: ");
        list.print(result);
    }
}