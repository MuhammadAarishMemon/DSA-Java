package Stack;

public class Stack  {

    Object[] a;
    int size;

    public Stack() {
        a = new Object[100];
        size = 0;
    }

    // Push
    public void push(Object data) {
        a[size] = data;
        size++;
    }

    // Pop
    public Object pop() {
        if (isEmpty()) {
            return null;
        }

        size--;
        Object data = a[size];
        a[size] = null;

        return data;
    }

    // isEmpty
    public boolean isEmpty() {
        return size == 0;
    }

    // Top
    public Object top() {
        if (isEmpty()) {
            return null;
        }

        return a[size - 1];
    }

    // toString()
    public String toString() {

        StringBuffer s = new StringBuffer("");

        Object[] a = this.a;

        for (int i = 0; i < size; i++) {
            s.append(a[i]);
            s.append(" ");
        }

        return s + "";
    }

    // Convert ArrayStack to LinkedStack
    public LinkedStack toLinkedStack() {

        LinkedStack ls = new LinkedStack();

        for (int i = 0; i < size; i++) {
            ls.push(a[i]);
        }

        return ls;
    }

    // Merge two Array Stacks
    public Stack MergeStack(Stack stack1, Stack stack2) {

        Stack s = new Stack();

        for (int i = 0; i < stack1.size; i++) {
            s.push(stack1.a[i]);
        }

        for (int i = 0; i < stack2.size; i++) {
            s.push(stack2.a[i]);
        }

        return s;
    }

    // Merge ArrayStack + LinkedStack
    public LinkedStack mergeStack(Stack stack1, LinkedStack stack2) {

        LinkedStack ls = new LinkedStack();

        for (int i = 0; i < stack1.size; i++) {
            ls.push(stack1.a[i]);
        }

        Node b = stack2.top;

        while (b != null) {
            ls.push(b.data);
            b = b.next;
        }

        return ls;
    }


    // ==========================
    // PSVM
    // ==========================
    public static void main(String[] args) {

        Stack stack1 = new Stack();

        stack1.push(10);
        stack1.push(20);
        stack1.push(30);

        System.out.println("Stack 1: " + stack1);

        Stack stack2 = new Stack();

        stack2.push(40);
        stack2.push(50);
        stack2.push(60);

        System.out.println("Stack 2: " + stack2);


        // ArrayStack -> LinkedStack
        LinkedStack ls1 = stack1.toLinkedStack();

        System.out.println(
                "ArrayStack to LinkedStack: " + ls1
        );


        // Merge two ArrayStacks
        Stack merged = stack1.MergeStack(stack1, stack2);

        System.out.println(
                "Merged ArrayStacks: " + merged
        );


        // Merge ArrayStack + LinkedStack
        LinkedStack mixed =
                stack1.mergeStack(stack1, ls1);

        System.out.println(
                "ArrayStack + LinkedStack: " + mixed
        );


        // Pop
        System.out.println(
                "Popped: " + stack1.pop()
        );

        System.out.println(
                "After pop: " + stack1
        );


        // Top
        System.out.println(
                "Top: " + stack1.top()
        );


        // isEmpty
        System.out.println(
                "Is empty? " + stack1.isEmpty()
        );
    }
}


// Node class
class Node {

    Object data;
    Node next;

    Node(Object data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedStack {

     Node top;
    int size;

    public LinkedStack() {
        top = null;
        size = 0;
    }

    // Push
    public void push(Object data) {

        Node n = new Node(data);

        n.next = top;
        top = n;

        size++;
    }

    // Pop
    public Object pop() {

        if (isEmpty()) {
            return null;
        }

        Object data = top.data;

        top = top.next;

        size--;

        return data;
    }

    // isEmpty
    public boolean isEmpty() {
        return top == null;
    }

    // First / Top
    public Object first() {

        if (isEmpty()) {
            return null;
        }

        return top.data;
    }

    // toString()
    public String toString() {

        StringBuffer s = new StringBuffer("");

        Node a = top;

        while (a != null) {

            s.append(a.data);
            s.append(" ");

            a = a.next;
        }

        return s + "";
    }

}