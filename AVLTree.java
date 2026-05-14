class Node {
    int data, height;
    Node left, right;

    Node(int data) {
        this.data = data;
        height = 1;
    }
}

public class AVLTree {

    Node root;

    int height(Node n) {
        if(n == null)
            return 0;
        return n.height;
    }

    int max(int a, int b) {
        return (a > b) ? a : b;
    }

    Node rightRotate(Node y) {

        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;

        return x;
    }

    Node leftRotate(Node x) {

        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;

        return y;
    }

    int getBalance(Node n) {
        if(n == null)
            return 0;

        return height(n.left) - height(n.right);
    }

    Node insert(Node node, int data) {

        if(node == null)
            return new Node(data);

        if(data < node.data)
            node.left = insert(node.left, data);
        else if(data > node.data)
            node.right = insert(node.right, data);
        else
            return node;

        node.height = 1 + max(height(node.left), height(node.right));

        int balance = getBalance(node);

        if(balance > 1 && data < node.left.data)
            return rightRotate(node);

        if(balance < -1 && data > node.right.data)
            return leftRotate(node);

        return node;
    }

    void preorder(Node node) {
        if(node != null) {
            System.out.print(node.data + " ");
            preorder(node.left);
            preorder(node.right);
        }
    }

    public static void main(String[] args) {

        AVLTree tree = new AVLTree();

        tree.root = tree.insert(tree.root, 10);
        tree.root = tree.insert(tree.root, 20);
        tree.root = tree.insert(tree.root, 30);

        tree.preorder(tree.root);
    }
}