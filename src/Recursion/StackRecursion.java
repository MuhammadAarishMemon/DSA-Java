package Recursion;

public class StackRecursion { //transfering elemeents of s1 in s2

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

    public static void transfer(Stack s1, Stack s2){
        if(s1.top == null){
            return ;
        }
        s2.push(s1.pop());
        System.out.println(s2.top.data);
        transfer(s1, s2);
    }

    public static void main(String [] args){
        Stack s1 = new Stack();
        s1.push(1);
        s1.push(2);
        s1.push(3);

        Stack s2=new Stack();

        transfer(s1, s2);
    }

}
