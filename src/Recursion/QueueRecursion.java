package Recursion;

public class QueueRecursion{

    static class Node{
        Object data;
        Node next;
        Node prev;
        Node(Object data){
            this.data=data;
        }
        Node(Object data, Node next, Node prev){
            this.data = data;
            this.next = next;
            this.prev=prev;
        }
    }
    static class Queue{
        private Node head=new Node(null);

        Queue() {
            head.next = head;
            head.prev = head;
        }

        private int size;

        public Boolean isEmpty(){
            return size==0;
        }

        public int size(){
            return size;
        }

        public void add(Object obj){
            head.prev.next = new Node(obj, head, head.prev);
            head.prev = head.prev.next;
            ++size;
        }

        public Object remove(){
            Object temp = head.next.data;
            head.next = head.next.next;
            head.next.prev = head;
            --size;
            return temp;
        }
    }


    public static Queue transfer(Queue q1, Queue q2){
        if(q1.isEmpty()){
            return q2;
        }
        Object temp = q1.remove();
        q2.add(temp);

        System.out.println(temp);

        return transfer(q1, q2);

    }
    public static void main(String[] args) {


        Queue q1 = new Queue();
        q1.add(1);
        q1.add(2);
        q1.add(3);
        Queue q2 = new Queue();

        transfer(q1, q2);
    }
}

