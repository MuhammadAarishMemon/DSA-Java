package Queue;

public class ArrayQueue implements Queue {
    Object[] queue;
    int size;
    int head;

    public ArrayQueue(int capacity) {
        queue = new Object[capacity];
        head = 0;
        size = 0;
    }

    public int size() {
        return size;
    }

    public void add(Object obj) {
        queue[size] = obj;
        ++size;
    }

    public Object first() {
        if (size == 0) {
            throw new RuntimeException("Queue is empty");
        }
        return queue[head];
    }

    public Object remove() {
        if (size == 0) {
            throw new RuntimeException("Queue is empty");
        }

        Object temp = queue[head];
        for (int i = 0; i < size-1; i++) {
            queue[i] = queue[i+1];
        }
        size--;
        return temp;
    }

    public String toString() {
        StringBuffer str = new StringBuffer();
        for (int i = 0; i < size; i++) {
            str.append(queue[i]);
            str.append(" ");
        }
        return str.toString();
    }

    public static void main(String[] args) {

        // Create ArrayQueue with capacity 5
        ArrayQueue q = new ArrayQueue(5);

        // -------------------------------
        // ADD
        // -------------------------------
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);

        System.out.println("Queue = " + q);

        // -------------------------------
        // SIZE
        // -------------------------------
        System.out.println("Size = " + q.size());

        // -------------------------------
        // FIRST
        // -------------------------------
        System.out.println("First element = " + q.first());

        // -------------------------------
        // REMOVE
        // -------------------------------
        System.out.println("Removed element = " + q.remove());

        System.out.println("Queue after remove = " + q);

        // -------------------------------
        // SIZE AFTER REMOVE
        // -------------------------------
        System.out.println("Size after remove = " + q.size());

        // -------------------------------
        // FIRST AFTER REMOVE
        // -------------------------------
        System.out.println("First element after remove = " + q.first());

        // -------------------------------
        // ADD ANOTHER ELEMENT
        // -------------------------------
        q.add(50);

        System.out.println("Queue after adding 50 = " + q);

        // -------------------------------
        // REMOVE ALL ELEMENTS
        // -------------------------------
        while (q.size() > 0) {
            System.out.println("Removed = " + q.remove());
        }

        // -------------------------------
        // FINAL SIZE
        // -------------------------------
        System.out.println("Final Queue = " + q);
        System.out.println("Final Size = " + q.size());
    }
}