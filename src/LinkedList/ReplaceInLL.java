package LinkedList;

public class ReplaceInLL{
    static public Node replace (Node start,int x, int y){
        if(start==null || start.data>x){
            return start;
        }

        if(start.data==x){
            System.out.println("First element deleted");
            start.data=y;
            return start;

        }

        for(Node p=start;p.next!=null;p=p.next){
            if(p.next.data>x) break;
            if(p.next.data==x){
                p.next.data=y;
                System.out.println("Element deleted from middle or last");
                break;
            }




        }

        System.out.println("Element not deleted!!");
        return start;


    }
    public static void main(String[] args) {
        Node start=new Node(1);
        Node p=start;
        p.next=new Node(2);
        p=p.next;
        p.next=new Node(3);
        p=p.next;
        p.next=new Node(4);
        p=p.next;
        p.next=new Node(5);
        p=p.next;
        p.next=new Node(6);
        p=p.next;

        start=replace(start, 1,2);

        for(Node A=start;A!=null;A=A.next)
        {
            System.out.println(A.data);
        }

    }
}