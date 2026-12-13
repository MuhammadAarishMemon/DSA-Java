package Sorting;

public class InsertionNode { //Insertion in linked list
    int data;
    InsertionNode next;
    InsertionNode(int data){
        this.data=data;
    }
    InsertionNode(int data, InsertionNode next){
        this(data);
        this.next=next;

    }

    static InsertionNode insert(InsertionNode start, int x){
        if(start==null || start.data>x){
            System.out.println("Start is either null or greater than the value");
            start=new InsertionNode(x,start);

            return start;

        }


        InsertionNode p=start;
        while(p.next!=null){
            if(p.next.data>x){
                System.out.println("Number lies in b/w or at the end");
                break;}
            p=p.next;

        }
        p.next=new InsertionNode(x,p.next);

        return start;

    }
    public static void main(String[] args) {
        InsertionNode a=null;
        a=insert(a,50);
        a=insert(a,20);
        a=insert(a,25);
        for(InsertionNode i=a; i!=null; i=i.next){
            System.out.println(i.data);
        }
    }
}