class SumOfValuesInTree {
    static int divideAndConquerSumOfValuesInTree(Node node) {
        /* base case */
        if (node == null) return 0;
        /* recursive case */
        return divideAndConquerSumOfValuesInTree(node.left + node.value + node.right);
    }

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree(key);
        tree.root = new Node(1);
        tree.root.left = new Node(2);
        tree.node.right = new Node(3);
        tree.node.left.left = new Node(4); 
    }
}
/* class node containing left and right child */
class Node {
    int value;
    Node left, right;
    public Node(int item) {
        key = item;
        left = right = null;
    }
}

class BinaryTree {
    /* root of binary tree */
    Node root;
    /* constructors */
    public BinaryTree() {
        root = null;
    }
    public TreeNode(int key) { /* key is the data */
        root = new Node(key); /* start at the root */
    }

}