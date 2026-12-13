package Stack;

class LinkedStackss {//reversing linked stack

    private int size;
    private Node top;

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void push(Object obj) {
        top = new Node(obj, top);
        size++;
    }

    public Object pop() {

        if (size == 0) {
            throw new IllegalStateException("Stack is empty");
        }

        Object temp = top.data;
        top = top.next;
        size--;

        return temp;
    }

    public Object peek() {

        if (size == 0) {
            throw new IllegalStateException("Stack is empty");
        }

        return top.data;
    }

    private static class Node {

        Object data;
        Node next;

        public Node(Object data, Node next) {
            this.data = data;
            this.next = next;
        }
    }
}

public class ReverseLinkedStackss {

    public static void main(String[] args) {

        // First stack
        LinkedStackss stack1 = new LinkedStackss();

        stack1.push(40);
        stack1.push(50);
        stack1.push(60);

        // Second stack
        LinkedStackss stack2 = new LinkedStackss();

        // Reverse Stack 1 into Stack 2
        while (!stack1.isEmpty()) {
            stack2.push(stack1.pop());
        }

        System.out.println("Top of Stack 2: " + stack2.peek());
    }
}