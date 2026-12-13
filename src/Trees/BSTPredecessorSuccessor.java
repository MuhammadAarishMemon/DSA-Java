package Trees;

public class BSTPredecessorSuccessor {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node insert(Node root, int value) {
        if (root == null) return new Node(value);

        if (value < root.data)
            root.left = insert(root.left, value);
        else if (value > root.data)
            root.right = insert(root.right, value);

        return root;
    }

    static void findPredecessorSuccessor(Node root, int key) {
        Node predecessor = null;
        Node successor = null;
        Node current = root;
        boolean found = false;

        while (current != null) {
            if (key < current.data) {
                successor = current;
                current = current.left;
            } else if (key > current.data) {
                predecessor = current;
                current = current.right;
            } else {
                found = true;

                Node temp = current.left;
                while (temp != null) {
                    predecessor = temp;
                    temp = temp.right;
                }

                temp = current.right;
                while (temp != null) {
                    successor = temp;
                    temp = temp.left;
                }
                break;
            }
        }

        if (!found) {
            System.out.println("Key not found in BST");
            return;
        }

        System.out.println("Predecessor: " +
                (predecessor == null ? "None" : predecessor.data));

        System.out.println("Successor: " +
                (successor == null ? "None" : successor.data));
    }

    public static void main(String[] args) {
        Node root = null;

        int[] values = {50, 30, 70, 20, 40, 60, 80};

        for (int value : values)
            root = insert(root, value);

        findPredecessorSuccessor(root, 50);
    }
}