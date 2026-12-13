package LinkedList;

public class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }

    Node(int data, Node next) {
        this(data);
        this.next = next;
    }
}