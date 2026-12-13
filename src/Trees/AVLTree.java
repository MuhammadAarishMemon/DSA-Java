package Trees;

public class AVLTree {

    static class Node {
        int key, height;
        Node left, right;

        Node(int key) {
            this.key = key;
            height = 1;
        }
    }

    static int height(Node node) {
        return node == null ? 0 : node.height;
    }

    static int balanceFactor(Node node) {
        return node == null ? 0 :
                height(node.left) - height(node.right);
    }

    static void updateHeight(Node node) {
        node.height = 1 + Math.max(
                height(node.left),
                height(node.right)
        );
    }

    static Node rightRotate(Node y) {

        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        updateHeight(y);
        updateHeight(x);

        return x;
    }

    static Node leftRotate(Node x) {

        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        updateHeight(x);
        updateHeight(y);

        return y;
    }

    static Node insert(Node root, int key) {

        if (root == null)
            return new Node(key);

        if (key < root.key)
            root.left = insert(root.left, key);

        else if (key > root.key)
            root.right = insert(root.right, key);

        else
            return root;

        updateHeight(root);

        int balance = balanceFactor(root);

        // LL Case
        if (balance > 1 && key < root.left.key)
            return rightRotate(root);

        // RR Case
        if (balance < -1 && key > root.right.key)
            return leftRotate(root);

        // LR Case
        if (balance > 1 && key > root.left.key) {

            root.left = leftRotate(root.left);

            return rightRotate(root);
        }

        // RL Case
        if (balance < -1 && key < root.right.key) {

            root.right = rightRotate(root.right);

            return leftRotate(root);
        }

        return root;
    }

    static void preorder(Node root) {

        if (root == null) return;

        System.out.print(root.key + " ");

        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {

        Node root = null;

        int[] values = {10, 20, 30, 40, 50, 25};

        for (int value : values) {
            root = insert(root, value);
        }

        System.out.print("AVL Preorder: ");
        preorder(root);
    }
}
