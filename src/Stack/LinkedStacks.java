package Stack;

public class LinkedStacks  {
    private int size;
    private Node top;

    public boolean isEmpty(){
        return(size==0);
    }

    public int size(){
        return size;
    }

    public Object peek(){
        if(size==0){
            throw new IllegalStateException("Stack is empty");
        }
        return top.data;
    }


    public void push(Object obj){
        top=new Node(obj,top);
        ++size;
    }

    public Object pop(){
        if(size==0){
            throw new IllegalStateException("Stack is empty");
        }
        Object temp=top.data;
        top=top.next;
        --size;
        return temp;
    }

    private static class Node{
        Object data;
        Node next;

        Node(Object data, Node next){
            this.data=data;
            this.next=next;
        }

    }

    public boolean equals(LinkedStacks stack2) {
        if(this.size != stack2.size)
            return false;

        // Node q = this.top;
        // Node p = this.top;

        for(Node p = this.top, q = stack2.top; p != null; p = p.next, q = q.next) {
            if(!p.data.equals(q.data))
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        LinkedStacks s=new LinkedStacks();
        s.push(5);
        s.push(10);
        s.push(2);
        s.push(1);
        s.push(20);
        s.push(6);

        System.out.println(s.size());
        System.out.println(s.peek());
        System.out.println(s.pop());
        System.out.println(s.size());
        System.out.println(s.peek());

        LinkedStack a=new LinkedStack();
        a.push(5);
        a.push(10);
        a.push(2);
        a.push(1);
        a.push(20);
        a.push(6);

        System.out.println(s.equals(a));

    }
}