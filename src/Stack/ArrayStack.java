package Stack;

public class ArrayStack{
    int size;
    Object[]arr;

    ArrayStack(int capacity){
        arr=new Object [capacity];
    }


    public int size(){
        return size;
    }

    public void push(Object obj){
        if(isFull()){
            System.out.println("Stack is full");
        }
        arr[size++]=obj;

    }

    public Object pop(){
        if(isEmpty()){
            System.out.println("Stack is empty");
        }
        Object temp=arr[--size];
        arr[size]=null;
        return temp;
    }

    public Object peek(){
        return arr[size-1];
    }

    public boolean isEmpty(){
        return size==0;
    }

    public boolean isFull(){
        return (size==arr.length);
    }

    public static void display(ArrayStack s){
        while(!s.isEmpty()){

            System.out.println(s.pop());}


    }

    public static void main(String[] args) {
        ArrayStack s =new ArrayStack(5);
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        s.push(5);
        display(s);


    }




}