class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
    }
}

public class BST {

    Node root;

    Node insert(Node root, int data) {

        if(root == null)
            return new Node(data);

        if(data < root.data)
            root.left = insert(root.left, data);
        else
            root.right = insert(root.right, data);

        return root;
    }

    void inorder(Node root) {
        if(root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {

        BST tree = new BST();

        tree.root = tree.insert(tree.root, 50);
        tree.insert(tree.root, 30);
        tree.insert(tree.root, 70);

        tree.inorder(tree.root);
    }
}