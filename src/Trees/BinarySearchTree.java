package Trees;

public class BinarySearchTree {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node insert(Node root, int value) {

        if (root == null) {
            return new Node(value);
        }

        if (value < root.data) {
            root.left = insert(root.left, value);
        }
        else if (value > root.data) {
            root.right = insert(root.right, value);
        }

        return root;
    }

    static boolean search(Node root, int key) {

        if (root == null) return false;

        if (root.data == key) return true;

        if (key < root.data) {
            return search(root.left, key);
        }

        return search(root.right, key);
    }

    static void inorder(Node root) {

        if (root == null) return;

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {

        Node root = null;

        int[] values = {50, 30, 70, 20, 40, 60, 80};

        for (int value : values) {
            root = insert(root, value);
        }

        System.out.print("BST Inorder: ");
        inorder(root);

        System.out.println("\nSearch 40: " + search(root, 40));
        System.out.println("Search 90: " + search(root, 90));
    }
}
