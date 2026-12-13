package Trees;

public class BSTMinMax {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node insert(Node root, int value) {

        if (root == null)
            return new Node(value);

        if (value < root.data)
            root.left = insert(root.left, value);

        else if (value > root.data)
            root.right = insert(root.right, value);

        return root;
    }

    static int minimum(Node root) {

        if (root == null)
            throw new IllegalStateException("Tree is empty");

        while (root.left != null)
            root = root.left;

        return root.data;
    }

    static int maximum(Node root) {

        if (root == null)
            throw new IllegalStateException("Tree is empty");

        while (root.right != null)
            root = root.right;

        return root.data;
    }

    public static void main(String[] args) {

        Node root = null;

        int[] values = {50, 30, 70, 20, 40, 60, 80};

        for (int value : values)
            root = insert(root, value);

        System.out.println("Minimum: " + minimum(root));
        System.out.println("Maximum: " + maximum(root));
    }
}