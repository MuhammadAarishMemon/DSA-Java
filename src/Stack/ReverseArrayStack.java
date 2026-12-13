package Stack;

class ReverseArrayStack { //saving elemets of stack 1 int stack 2 in reverse order

    private int size;
    private Object[] a;

    public ReverseArrayStack(int capacity) {
        a = new Object[capacity];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void push(Object obj) {
        if (size == a.length) {
            throw new IllegalStateException("Stack is full");
        }

        a[size++] = obj;
    }

    public Object pop() {
        if (size == 0) {
            throw new IllegalStateException("Stack is empty");
        }

        Object temp = a[--size];
        a[size] = null;

        return temp;
    }

    public Object peek() {
        if (size == 0) {
            throw new IllegalStateException("Stack is empty");
        }

        return a[size - 1];
    }

    // Print elements without removing them
    public void display() {
        for (int i = size - 1; i >= 0; i--) {
            System.out.println(a[i]);
        }
    }
}

class Main {

    public static void main(String[] args) {

        // First stack
        ReverseArrayStack stack1 = new ReverseArrayStack(5);

        stack1.push(10);
        stack1.push(20);
        stack1.push(30);

        // Second stack
        ReverseArrayStack stack2 = new ReverseArrayStack(5);
        System.out.println("Elements of Stack 1:");
        stack1.display();

        // Move elements from stack1 to stack2
        while (!stack1.isEmpty()) {
            stack2.push(stack1.pop());
        }

        // Print Stack 2 without popping
        System.out.println("Elements of Stack 2:");
        stack2.display();

        // Stack 2 still has its elements
        System.out.println("Size of Stack 2: " + stack2.size());
    }
}