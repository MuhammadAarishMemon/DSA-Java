package Trees;

public class BinaryTree {
    private Object root;
    BinaryTree left, right;

    // --- Constructors & Getters/Setters ---

    public BinaryTree(Object root){
        this.root = root;
    }

    public BinaryTree(Object root, BinaryTree left, BinaryTree right){
        this.root = root;
        this.left = left;
        this.right = right;
    }

    public void setRoot(Object root){
        this.root = root;
    }

    public Object getRoot(){
        return root;
    }

    public void setLeft(BinaryTree left){
        this.left = left;
    }

    public BinaryTree getLeft(){
        return left;
    }

    public void setRight(BinaryTree right){
        this.right = right;
    }

    public BinaryTree getRight(){
        return right;
    }

    // --- Traversals ---

    // Pre-order: Root -> Left -> Right (your toString)
    public String toString(){
        StringBuffer sb = new StringBuffer();
        sb.append(root);
        if(left != null){
            sb.append(left.toString());
        }
        if(right != null){
            sb.append(right.toString());
        }
        return sb.toString() + " ";
    }

    // Post-order: Left -> Right -> Root
    public String PostOrder(){
        StringBuffer sb = new StringBuffer();
        if(left != null){
            sb.append(left.PostOrder());
        }
        if(right != null){
            sb.append(right.PostOrder());
        }
        sb.append(root);
        return sb.toString() + " ";
    }

    // In-order: Left -> Root -> Right
    public String InOrder(){
        StringBuffer s = new StringBuffer();
        if(left != null){
            s.append(left.InOrder());
        }
        s.append(root);
        if(right != null){
            s.append(right.InOrder());
        }
        return s.toString() + " ";
    }

    // --- Utilities ---

    public boolean isLeaf(){
        if(left == null && right == null){
            return true;
        }
        return false;
    }

    public int size(){
        if(left == null && right == null){
            return 1;
        }
        if(left == null){
            return 1 + right.size();
        }
        if(right == null){
            return 1 + left.size();
        }
        return 1 + left.size() + right.size();
    }

    public int height(){
        if(root == null){
            return -1;
        }
        int lefts = 0, rights = 0;
        if(left != null){
            lefts = 1 + left.height();
        }
        if(right != null){
            rights = 1 + right.height();
        }
        return lefts > rights ? lefts : rights;
    }

    public boolean contains(String key){
        if(root != null && root.equals(key)){
            return true;
        }
        if(left != null){
            if(left.contains(key)){
                return true;
            }
        }
        if(right != null){
            if(right.contains(key)){
                return true;
            }
        }
        return false;
    }

    // --- Test ---
    public static void main(String[] args){
        //       A
        //      / \
        //     B   C
        //        / \
        //       D   E
        BinaryTree b1 = new BinaryTree("B");
        BinaryTree b2 = new BinaryTree("D");
        BinaryTree b3 = new BinaryTree("E");
        BinaryTree b4 = new BinaryTree("C", b2, b3);
        BinaryTree b5 = new BinaryTree("A", b1, b4);

        System.out.println("B4 is leaf? "+b4.isLeaf());
        System.out.println("PreOrder: " + b5.toString());
        System.out.println("InOrder: " + b5.InOrder());
        System.out.println("PostOrder: " + b5.PostOrder());
        System.out.println("size: " + b5.size());
        System.out.println("height: " + b5.height());
        System.out.println("contains C? " + b5.contains("C"));
    }
}