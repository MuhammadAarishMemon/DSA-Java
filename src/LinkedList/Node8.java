package LinkedList;

public class Node8 { //Joining lists

    int data;
    Node8 next;

    Node8(int data) {
        this.data = data;
    }

    // Insert at end
    static Node8 insert(Node8 start, int data) {

        Node8 newNode = new Node8(data);

        if (start == null)
            return newNode;

        Node8 p = start;
        while (p.next != null)
            p = p.next;

        p.next = newNode;
        return start;
    }

    // Display
    static void display(Node8 start) {

        for (Node8 p = start; p != null; p = p.next)
            System.out.print(p.data + " ");

        System.out.println();
    }

    // Merge two sorted lists
    static Node8 merge(Node8 start1, Node8 start2) {

        Node8 result = null;

        Node8 p = start1;
        Node8 q = start2;

        while (p != null && q != null) {

            if (p.data < q.data) {
                result = insert(result, p.data);
                p = p.next;
            } else {
                result = insert(result, q.data);
                q = q.next;
            }
        }

        while (p != null) {
            result = insert(result, p.data);
            p = p.next;
        }

        while (q != null) {
            result = insert(result, q.data);
            q = q.next;
        }

        return result;
    }

    public static void main(String[] args) {

        Node8 list1 = null;
        Node8 list2 = null;

        list1 = insert(list1, 10);
        list1 = insert(list1, 20);
        list1 = insert(list1, 30);

        list2 = insert(list2, 15);
        list2 = insert(list2, 25);
        list2 = insert(list2, 35);

        System.out.println("List 1:");
        display(list1);

        System.out.println("List 2:");
        display(list2);

        Node8 result = merge(list1, list2);

        System.out.println("Merged Sorted List:");
        display(result);
    }
}
