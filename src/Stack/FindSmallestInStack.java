package Stack;

public class FindSmallestInStack {

    public static int findSmallest(ArrayStack stack1) {

        // Create second stack
        ArrayStack stack2 = new ArrayStack(stack1.size());

        // Take first element
        int smallest = (Integer) stack1.pop();

        // Put it in stack2
        stack2.push(smallest);

        // Compare remaining elements
        while (!stack1.isEmpty()) {

            int current = (Integer) stack1.pop();

            if (current < smallest) {
                smallest = current;
            }

            stack2.push(smallest);
        }

        // Smallest element is on top of stack2
        return (Integer) stack2.peek();
    }


    public static void main(String[] args) {

        // Create first stack
        ArrayStack stack1 = new ArrayStack(5);

        // Insert unsorted values
        stack1.push(40);
        stack1.push(20);
        stack1.push(50);
        stack1.push(10);
        stack1.push(30);

        // Find smallest
        int smallest = findSmallest(stack1);

        System.out.println("Smallest element: " + smallest);
    }
}