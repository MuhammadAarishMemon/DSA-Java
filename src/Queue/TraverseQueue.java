package Queue;

public class TraverseQueue {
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

    public static void traverse(Queue q1){
        if(q1.isEmpty()){
            return;
        }

        System.out.println(q1.remove());
        traverse(q1);

    }

    public static void main(String[] args) {
        Queue q1=new Queue();
        q1.add(30);
        q1.add(40);
        q1.add(50);

        traverse(q1);
    }

}
