package Stack;

public class PopBottomInArray { //Popping out bottom most element of array stack

    private Object[] a;
    private int size;

    // Constructor
    public PopBottomInArray(int capacity) {
        a = new Object[capacity];
        size = 0;
    }

    // Push element onto the stack
    public void push(Object value) {
        if (size == a.length) {
            throw new IllegalStateException("Stack is full");
        }

        a[size] = value;
        size++;
    }

    // Remove and return the bottom element
    public Object popBottom() {

        if (size == 0)
            throw new IllegalStateException("Stack is empty");

        Object temp = a[0];

        // Shift all elements one position to the left
        for (int i = 0; i < size - 1; i++) {
            a[i] = a[i + 1];
        }

        size--;

        // Remove the duplicate reference at the end
        a[size] = null;

        return temp;
    }

    // Display stack
    public void display() {
        for (int i = 0; i < size; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        PopBottomInArray s = new PopBottomInArray(5);

        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);

        System.out.println("Stack before popBottom:");
        s.display();

        System.out.println("Popped bottom element: " + s.popBottom());

        System.out.println("Stack after popBottom:");
        s.display();
    }
}