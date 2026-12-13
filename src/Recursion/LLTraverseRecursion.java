package Recursion;

class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}

public class LLTraverseRecursion{
    public static void print(Node head){
        if(head == null){
            return;
        }
        print(head.next);
        System.out.print(head.data + " ");

    }

    public static void main(String[] args){
        Node[] array = new Node[3];
        array[0] = new Node(10);
        array[0].next = new Node(20);
        array[1] = new Node(30);
        array[2] = new Node(40);
        array[2].next = new Node(50);
        array[2].next.next = new Node(60);

        // traversing the array of linked lists
        for(int i = 0; i < array.length; i++){
            System.out.print("List at index " + i + ": ");
            print(array[i]);
            System.out.println();
        }
    }
}
