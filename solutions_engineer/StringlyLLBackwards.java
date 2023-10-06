class StringlyLLBackwards {
    static Node head;
    static class Node {
        int data;
        Node next;

        public Node(int d) {
            data = d;
            next = null;
        }
    }

    Node ReverseIterative(Node node) {
        Node prev = null, next = null, curr = node;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        node = prev;
        return node;
    }

    void PrintList(Node node) {
        while (node != null) {
            System.out.print(node.data + " ");
            node = node.next;
        }
        System.out.print(" ");
    }

    public static void main(String[] args) {
        StringlyLLBackwards list = new StringlyLLBackwards();
        list.head = new Node(85);
        list.head.next = new Node(15);
        list.head.next.next = new Node(4);
        list.head.next.next.next = new Node(20);

        System.out.print("Given linked list ");
        list.PrintList(head);
        head = list.ReverseIterative(head);
        System.out.println(" ");
        System.out.print("Reversed linked list ");
        list.PrintList(head);
    }
}