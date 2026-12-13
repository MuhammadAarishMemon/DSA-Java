package Stack;

public class TraverseStack {

    static class Node{
        Object data;
        Node next;
        Node(Object data, Node next){
            this.data = data;
            this.next = next;
        }
    }

    static class Stack{
        int size;
        Node top;

        public Boolean isEmpty(){
            return size==0;
        }

        public int size(){
            return size;
        }

        public Object pop(){
            Object temp = top.data;
            top = top.next;
            --size;
            return temp;
        }

        public void push(Object obj){
            top = new Node(obj, top);
            ++size;
        }
    }

    public static void traverse(Stack s1){
        if(s1.isEmpty()){
            return;
        }
        // Object temp=s1.pop();
        // traverse(s1);
        // System.out.println(temp);

        System.out.println(s1.pop());
        traverse(s1);

    }

    public static void main(String[] args) {
        Stack s1=new Stack();
        s1.push(10);
        s1.push(20);
        s1.push(30);
        traverse(s1);
    }
}
