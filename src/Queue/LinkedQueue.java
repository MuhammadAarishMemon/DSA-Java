package Queue;

public class LinkedQueue implements Queue {

    // Node class
    private static class Node {

        Object data;
        Node prev = this, next = this;

        Node(Object data) {
            this.data = data;
        }

        Node(Object data, Node prev, Node next) {
            this.data = data;
            this.prev = prev;
            this.next = next;
        }
    }

    private Node head = new Node(null);
    private int size;

    // size method
    public int size() {
        return size;
        // head.prev = last element
    }

    // add method
    public void add(Object obj) {
        head.prev.next = new Node(obj, head.prev, head);
        head.prev = head.prev.next;
        ++size;
    }

    // first method
    public Object first() {
        if (size == 0)
            throw new QueueIsEmpty();

        return head.next.data;
        // head.next = first element data
    }

    // remove method
    public Object remove() {
        if (size == 0)
            throw new QueueIsEmpty();

        Object temp = head.next.data;

        head.next = head.next.next;
        head.next.prev = head;

        --size;

        return temp;
    }

    // toString method
    public String toString() {

        StringBuffer result = new StringBuffer(" (");

        Node current = head.next;

        while (current != head) {
            result.append(current.data).append(", ");
            current = current.next;
        }

        result.append(")");

        return result.toString();
    }

    // last method
    public Object last() {

        if (size == 0)
            throw new QueueIsEmpty();

        return head.prev.data;
    }

    public Object[] toArray() {

        Object[] arr = new Object[size];
        Node current=head.next;
        for(int i=0;i<size;i++){
            arr[i]=current.data;
            current=current.next;

        }
        return arr;
    }

    public Object[] toArray(int start, int end) {
        Object[] arr = new Object[end - start + 1];
        Node current = head.next;
        for (int i = 0; i < start; i++) {
            current = current.next;
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = current.data;
            current = current.next;
        }
        return arr;
    }

    public Object[] toArray(int n) {
        Object[] arr = new Object[n];
        Node current = head.prev;
        for (int i = 0; i < n; i++) {
            arr[i] = current.data;
            current = current.prev;
        }
        return arr;
    }

    public boolean equals(LinkedQueue q2) {
        if (this.size!= q2.size) {
            return false;
        }
        Node current = head.next;
        Node current2 = q2.head.next;
        for (int i = 0; i < size; i++) {
            if (!current.data.equals(current2.data)) {
                return false;
            }
            current = current.next;
            current2 = current2.next;
        }
        return true;
    }

    public Stack toStack() {

        Stack stack = new Stack();

        Node current = head.next;

        for (int i = 0; i < size; i++) {

            stack.push((Integer)current.data);

            current = current.next;
        }

        return stack;
    }





    // PSVM
    public static void main(String[] args) {

        // -------------------------------
        // CREDIT QUEUE
        // -------------------------------

        LinkedQueue creditQueue = new LinkedQueue();

        creditQueue.add(5000);
        creditQueue.add(3000);
        creditQueue.add(7000);
        creditQueue.add(2000);

        System.out.println("Credit Queue = " + creditQueue);

        // Using size()
        System.out.println("Credit Queue Size = " + creditQueue.size());

        // Using first()
        System.out.println("First Credit = " + creditQueue.first());

        // Using last()
        System.out.println("Last Credit = " + creditQueue.last());


        // -------------------------------
        // DEBIT QUEUE
        // -------------------------------

        LinkedQueue debitQueue = new LinkedQueue();

        debitQueue.add(2000);
        debitQueue.add(4000);
        debitQueue.add(3000);
        debitQueue.add(5000);

        System.out.println("\nDebit Queue = " + debitQueue);

        // Using size()
        System.out.println("Debit Queue Size = " + debitQueue.size());

        // Using first()
        System.out.println("First Debit = " + debitQueue.first());

        // Using last()
        System.out.println("Last Debit = " + debitQueue.last());


        // -------------------------------
        // CREDIT SUM
        // -------------------------------

        int creditSum = 0;

        while (creditQueue.size() > 0) {

            creditSum = creditSum + (Integer) creditQueue.remove();
        }

        System.out.println("\nCredit Sum = " + creditSum);


        // -------------------------------
        // DEBIT SUM
        // -------------------------------

        int debitSum = 0;

        while (debitQueue.size() > 0) {

            debitSum = debitSum + (Integer) debitQueue.remove();
        }

        System.out.println("Debit Sum = " + debitSum);


        // -------------------------------
        // DIFFERENCE
        // -------------------------------

        int difference = creditSum - debitSum;

        System.out.println("Credit - Debit = " + difference);


        // -------------------------------
        // ACCOUNT BALANCE
        // -------------------------------

        if (difference > 0) {

            System.out.println(
                    "Amount left in account = " + difference
            );

        } else if (difference < 0) {

            System.out.println(
                    "You have spent more than the balance of your account."
            );

        } else {

            System.out.println(
                    "Your account balance is 0."
            );
        }
        LinkedQueue l3=new LinkedQueue();
        l3.add(1);
        l3.add(2);
        l3.add(3);
        l3.add(4);
        l3.add(5);

        Object[] arr=l3.toArray();
        System.out.print("[");

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+",");
        }
        System.out.println("]");


        LinkedQueue l4=new LinkedQueue();
        l4.add(10);
        l4.add(20);
        l4.add(30);
        l4.add(40);
        l4.add(50);
        Object[]array= l4.toArray(1,3);
        for(Object x:array){
            System.out.println(x+" ");
        }

        LinkedQueue l5=new LinkedQueue();
        l5.add(100);
        l5.add(200);
        l5.add(300);
        l5.add(400);
        l5.add(500);
        Object[]a=l5.toArray(3);
        for(Object y:a){
            System.out.println(y+" ");
        }


        LinkedQueue l6 = new LinkedQueue();
        LinkedQueue l7 = new LinkedQueue();

        l6.add(1);
        l6.add(2);
        l6.add(3);

        l7.add(1);
        l7.add(2);
        l7.add(3);

        boolean result = l6.equals(l7);

        System.out.println(result);

        LinkedQueue q = new LinkedQueue();

        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);

        // Convert Queue into Stack
        Stack stack = q.toStack();

        // Display Stack
        System.out.println("Stack:");
        stack.display();
    }










    // QueueIsEmpty Exception
    class QueueIsEmpty extends RuntimeException {

        public QueueIsEmpty() {
            super("Queue is empty");
        }
    }

    class Stack {

        int[] a;
        int top;

        public Stack() {
            a = new int[100];
            top = -1;
        }

        public void push(int value) {
            ++top;
            a[top] = value;
        }

        public int pop() {
            if (top == -1) {
                return -1;
            }

            return a[top--];
        }

        public boolean isEmpty() {
            return top == -1;
        }

        public void display() {
            for (int i = top; i >= 0; i--) {
                System.out.print(a[i] + " ");
            }
        }
    }}