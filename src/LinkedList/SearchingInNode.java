package LinkedList;

class Node4{  //searching in node
    String data;
    Node4 next;

    Node4(String data){
        this.data=data;
    }

    Node4(String data, Node4 next){
        this(data);
        this.next=next;
    }

    static public void Search(Node4 start, String target){
        if(start.data.equals(target))
        {
            System.out.println("Student found at first attempt!");
            return;
        }
        Node4 p=start;
        while(p.next!=null){
            if(p.next.data==target){
                System.out.println("Student found!");
                return;
            }
            p=p.next;
        }



        System.out.println("Element not found!");

    }

    public static void main(String[] args) {
        Node4 start=new Node4("Aarish");
        Node4 p=start;
        p.next=new Node4("Muhammad");
        p=p.next;
        p.next=new Node4("Amar");
        p=p.next;
        p.next=new Node4("Hussain");
        p=p.next;
        p.next=new Node4("Umer");
        p=p.next;
        Search(start,"Sara");


    }

}
