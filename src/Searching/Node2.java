package Searching;

public class Node2 { //Searching in linkedlist
    int data;
    Node2 next;

    Node2(int data){
        this.data=data;
    }

    Node2(int data, Node2 next){
        this(data);
        this.next=next;
    }

    static boolean search(Node2 start, int x){
        if(start.data==x){
            System.out.println("Target found in first attempt");
            return true;
        }

        Node2 p=start;
        while(p.next!=null){
            if(p.next.data==x){
                System.out.println("Found in middle or last");
                return true;
            }
            p=p.next;


        }System.out.println("Element not found!");
        return false;
    }
    public static void main(String[] args) {
        Node2 start=new Node2(1);
        Node2 p=start;
        for(int i=2;i<=5;i++){
            p.next=new Node2(i*10);
            p=p.next;
        }
        boolean a=search(start, 100);
        System.out.println(a);
    }

}
