class Node {
    int data;
    Node left, right;
    public Node(int d) {
        data = d;
        left = right = null;
    }
}

/** wrapper function to modify height across recursive calls */
class Height {
    int height = 0;
}

class BalancedBinaryTree {
    Node root;

    boolean isBalanced(Node root, Height height) {
        /** if tree is empty return true */
        if (root == null) {
            height.height = 0;
            return true;
        }
        /** get the height of left and right */
        Height lHeight = new Height(), rHeight = new Height(); 
        boolean l = isBalanced(root.left, lHeight);
        boolean r = isBalanced(root.right, rHeight);
        int lh = lHeight.height, rh =rHeight.height;

        /** Height of current node = height of left and right subtrees + 1 */
        height.height = (lh > rh ? lh : rh) + 1;
        /** if left - right subtrees >= 2, the tree isn't balanced return 0 */
        if ((lh - rh >= 2) || (rh - lh >= 2)) return false;
        /** node is balanced, return true */
        else return l && r;
    }

    /* static void print(Node head) {
        while(head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
        System.out.println(" ");
    } */
    public static void main(String[] args) {
        Height height = new Height();

        BalancedBinaryTree tree = new BalancedBinaryTree();
        tree.root = new Node(1);
        tree.root.left = new Node(2);
        tree.root.right = new Node(3);
        tree.root.left.left = new Node(4);
        tree.root.right.right = new Node(5);
        tree.root.left.left.left = new Node(6);
        tree.root.right.right.right = new Node(7);

        if (tree.isBalanced(tree.root, height)) 
            System.out.println("Tree is balanced");
        else
            System.out.println("Tree isn't balanced");
    }
}