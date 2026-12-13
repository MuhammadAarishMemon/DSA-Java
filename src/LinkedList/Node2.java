package LinkedList;

public class Node2{
    int data;
    Node3 next;

    Node2(int data, Node3 next){
        this.data=data;
        this.next=next;
    }


    static Node3 insert(Node3 start, int target){
        if(start==null ||start.data>target){
            start=new Node3(target, start);
            return start;
        }
        Node3 p=start;
        while(p.next!=null){
            if(p.next.data>target)break;
            p=p.next;
        }
        p.next=new Node3(target,p.next);
        return start;

    }

    static Node3 delete(int target, Node3 start){
        if(start==null|| start.data>target){
            return start;
        }
        if(start.data==target){
            return start.next;
        }
        Node3 p=start;
        while(p.next!=null){
            if(p.next.data==target)
            {
                p.next=p.next.next;
                return start;
            }  p=p.next;
        }
        return start;

    }

    public static void main(String[]args){
        Node3 a=null;
        a=insert(a,10);
        a=insert(a,20);
        a=insert(a,30);
        a=insert(a,05);
        a=insert(a,40);

        for(Node3 i = a; i!=null; i=i.next){
            System.out.println(i.data);
        }
        System.out.println();

        a=delete(30,a);
        for(Node3 j = a; j!=null; j=j.next){
            System.out.println(j.data);
        }


    }
}
