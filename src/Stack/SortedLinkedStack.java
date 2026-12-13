package Stack;

import java.util.Random;

public class SortedLinkedStack {

    private static class Node {
        int data;
        Node next;

        Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    private static class MyLinkedStack {
        private Node top;
        private int size;

        public void push(int value) {
            top = new Node(value, top);
            size++;
        }

        public int pop() {
            if (size == 0) {
                throw new IllegalStateException("Stack is empty");
            }

            int value = top.data;
            top = top.next;
            size--;
            return value;
        }

        public int peek() {
            if (size == 0) {
                throw new IllegalStateException("Stack is empty");
            }
            return top.data;
        }

        public int size() {
            return size;
        }
    }

    public static MyLinkedStack sortStack(MyLinkedStack s) {

        MyLinkedStack sorted = new MyLinkedStack();

        while (s.size() > 0) {

            int temp = s.pop();

            while (sorted.size() > 0 &&
                    sorted.peek() > temp) {

                s.push(sorted.pop());
            }

            sorted.push(temp);
        }

        return sorted;
    }

    public static void main(String[] args) {

        MyLinkedStack stack1 = new MyLinkedStack();

        Random r = new Random();

        for (int i = 0; i < 5; i++) {
            stack1.push(r.nextInt(100));
        }

        System.out.println("Sorted Stack:");

        MyLinkedStack stack2 = sortStack(stack1);

        while (stack2.size() > 0) {
            System.out.println(stack2.pop());
        }
    }
}