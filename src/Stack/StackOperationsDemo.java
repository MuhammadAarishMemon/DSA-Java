package Stack;

public class StackOperationsDemo {

    // =====================================================
    // NODE CLASS
    // =====================================================
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }


    // =====================================================
    // ARRAY STACK
    // =====================================================
    static class ArrayStack {

        int[] a;
        int top;

        // Constructor
        ArrayStack(int size) {
            a = new int[size];
            top = -1;
        }

        // Push
        public void push(int value) {

            if (top == a.length - 1) {
                System.out.println("Stack is full");
                return;
            }

            top++;
            a[top] = value;
        }

        // Pop
        public int pop() {

            if (isEmpty()) {
                return -1;
            }

            int value = a[top];
            top--;

            return value;
        }

        // Peek
        public int peek() {

            if (isEmpty()) {
                return -1;
            }

            return a[top];
        }

        // isEmpty
        public boolean isEmpty() {
            return top == -1;
        }

        // Size
        public int size() {
            return top + 1;
        }

        // Display
        public void display() {

            for (int i = top; i >= 0; i--) {
                System.out.print(a[i] + " ");
            }

            System.out.println();
        }


        // =================================================
        // GET BOTTOM
        // =================================================
        public int getBottom() {

            if (top == -1) {
                return -1;
            }

            return a[0];
        }


        // =================================================
        // GET MIDDLE
        // =================================================
        public int getMiddle() {

            if (top == -1) {
                return -1;
            }

            int middle = top / 2;

            return a[middle];
        }


        // =================================================
        // SORTED STACK
        // =================================================
        public ArrayStack sorted(ArrayStack stack) {

            ArrayStack sorted =
                    new ArrayStack(stack.size());

            while (!stack.isEmpty()) {

                int temp = stack.pop();

                while (!sorted.isEmpty()
                        && sorted.peek() > temp) {

                    stack.push(sorted.pop());
                }

                sorted.push(temp);
            }

            return sorted;
        }


        // =================================================
        // FIND SMALLEST
        // =================================================
        public int FindSmallest(ArrayStack s1) {

            ArrayStack s2 =
                    new ArrayStack(s1.size());

            while (!s1.isEmpty()) {

                int value = s1.pop();

                if (s2.isEmpty()) {

                    s2.push(value);

                } else {

                    if (s2.peek() > value) {

                        s2.push(value);

                    } else {

                        s2.push(s2.peek());
                    }
                }
            }

            return s2.peek();
        }
    }


    // =====================================================
    // LINKED STACK
    // =====================================================
    static class LinkedStack {

        Node top;

        // Constructor
        LinkedStack() {
            top = null;
        }


        // Push
        public void push(int value) {

            Node newNode = new Node(value);

            newNode.next = top;
            top = newNode;
        }


        // Pop
        public int pop() {

            if (isEmpty()) {
                return -1;
            }

            int value = top.data;

            top = top.next;

            return value;
        }


        // Peek
        public int peek() {

            if (isEmpty()) {
                return -1;
            }

            return top.data;
        }


        // isEmpty
        public boolean isEmpty() {
            return top == null;
        }


        // =================================================
        // GET BOTTOM
        // =================================================
        public int getBottom() {

            if (top == null) {
                return -1;
            }

            Node temp = top;

            while (temp.next != null) {
                temp = temp.next;
            }

            return temp.data;
        }


        // =================================================
        // DISPLAY
        // =================================================
        public void display() {

            Node temp = top;

            while (temp != null) {

                System.out.print(temp.data + " ");

                temp = temp.next;
            }

            System.out.println();
        }


        // =================================================
        // COPY STACK
        // =================================================
        public void CopyStack(
                LinkedStack s1,
                LinkedStack s2) {

            while (!s1.isEmpty()) {

                s2.push(s1.pop());
            }

            s2.display();
        }
    }


    // =====================================================
    // MAIN METHOD / PSVM
    // =====================================================
    public static void main(String[] args) {


        // =================================================
        // ARRAY STACK
        // =================================================

        System.out.println("===== ARRAY STACK =====");

        ArrayStack stack1 = new ArrayStack(10);

        stack1.push(50);
        stack1.push(20);
        stack1.push(40);
        stack1.push(10);
        stack1.push(30);

        System.out.print("Original Stack: ");
        stack1.display();


        // =================================================
        // getBottom()
        // =================================================

        System.out.println(
                "Bottom element: "
                        + stack1.getBottom());


        // =================================================
        // getMiddle()
        // =================================================

        System.out.println(
                "Middle element: "
                        + stack1.getMiddle());


        // =================================================
        // peek()
        // =================================================

        System.out.println(
                "Top element: "
                        + stack1.peek());


        // =================================================
        // SORTED()
        // =================================================

        // Make another stack because sorted()
        // changes the original stack.

        ArrayStack stackForSorting =
                new ArrayStack(10);

        stackForSorting.push(50);
        stackForSorting.push(20);
        stackForSorting.push(40);
        stackForSorting.push(10);
        stackForSorting.push(30);

        ArrayStack sortedStack =
                stackForSorting.sorted(stackForSorting);

        System.out.print("Sorted Stack: ");
        sortedStack.display();


        // =================================================
        // FIND SMALLEST
        // =================================================

        ArrayStack stackForSmallest =
                new ArrayStack(10);

        stackForSmallest.push(50);
        stackForSmallest.push(20);
        stackForSmallest.push(40);
        stackForSmallest.push(10);
        stackForSmallest.push(30);

        int smallest =
                stackForSmallest.FindSmallest(
                        stackForSmallest);

        System.out.println(
                "Smallest element: "
                        + smallest);


        // =================================================
        // LINKED STACK
        // =================================================

        System.out.println();
        System.out.println("===== LINKED STACK =====");

        LinkedStack linked1 =
                new LinkedStack();

        linked1.push(10);
        linked1.push(20);
        linked1.push(30);
        linked1.push(40);
        linked1.push(50);

        System.out.print("Linked Stack: ");
        linked1.display();


        // =================================================
        // LINKED STACK getBottom()
        // =================================================

        System.out.println(
                "Linked Stack Bottom: "
                        + linked1.getBottom());


        // =================================================
        // LINKED STACK peek()
        // =================================================

        System.out.println(
                "Linked Stack Top: "
                        + linked1.peek());


        // =================================================
        // COPY STACK
        // =================================================

        LinkedStack source =
                new LinkedStack();

        source.push(1);
        source.push(2);
        source.push(3);
        source.push(4);

        LinkedStack destination =
                new LinkedStack();

        System.out.print("Source Stack: ");
        source.display();

        System.out.print("Copied Stack: ");

        destination.CopyStack(
                source,
                destination);


        // =================================================
        // POP
        // =================================================

        System.out.println(
                "Popped from Linked Stack: "
                        + linked1.pop());

        System.out.print(
                "After Pop: ");

        linked1.display();


        // =================================================
        // EMPTY CHECK
        // =================================================

        System.out.println(
                "Is Linked Stack empty? "
                        + linked1.isEmpty());

        System.out.println();
        System.out.println("===== PROGRAM FINISHED =====");
    }
}
