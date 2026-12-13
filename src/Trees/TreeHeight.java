package Trees;

public class TreeHeight {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static int height(Node root) {

        if (root == null) return 0;

        return 1 + Math.max(
                height(root.left),
                height(root.right)
        );
    }

    static int countNodes(Node root) {

        if (root == null) return 0;

        return 1
                + countNodes(root.left)
                + countNodes(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(50);

        root.left = new Node(30);
        root.right = new Node(70);

        root.left.left = new Node(20);
        root.left.right = new Node(40);

        System.out.println("Height: " + height(root));
        System.out.println("Total Nodes: " + countNodes(root));
    }
}