package LinkedList;

public class Node3 {
    int data;
    Node3 next;

    Node3(int data) {
        this.data = data;
    }

    Node3(int data, Node3 next) {
        this(data);
        this.next = next;
    }


    public static Node3 insert(Node3 start, int x) {
        if (start == null || start.data > x) {
            start = new Node3(x, start);
            return start; //inserting in start
        }

        Node3 p = start;

        while (p.next!= null) {
            if (p.next.data > x) {
                break;
            }
            p = p.next;
        }
        p.next = new Node3(x, p.next);
        return start;
    }


    public static void main(String[] args) {
        Node3 a = null;
        a = insert(a, 1);
        a = insert(a, 2);
        a = insert(a, 3);
        a = insert(a, 4);
        a = insert(a, 5);
        a = insert(a, 6);
        a = insert(a, 7);
        a = insert(a, 8);
        a = insert(a, 9);
        a = insert(a, 10);

        Node3 b = null;
        b = insert(b, 100);
        b = insert(b, 101);
        b = insert(b, 102);
        b = insert(b, 103);
        b = insert(b, 104);
        b = insert(b, 105);

        int sum = 0;
        for(Node3 i = a; i!= null; i = i.next) {
            sum += i.data;
        }

        for(Node3 j = b; j!= null; j = j.next) {
            sum += j.data;
        }


        System.out.println("Total Sum:"+sum);

        for(Node3 p = a; p!= null; p = p.next) {
            if(p.data % 2 == 0) {
                System.out.println(p.data);
            }
        }

        for(Node3 q = b; q!= null; q = q.next) {
            if(q.data == 104) {
                q.data = 2000;
            }
        }
        while(b!=null){
            System.out.println(b.data);
            b=b.next;
        }


        int [] arr = new int[10];
        int i=0;
        while(a!= null) {

            arr[i] = a.data;
            i++;
            a=a.next;

        }
        for(int j=0;j<arr.length;j++){
            System.out.print(arr[j]+" ");
        }



        Node3 start= new Node3(arr[9]);
        Node3 p = start;
        p.next = new Node3( arr[8], p.next);
        p = p.next;
        p.next= new Node3( arr[7],p.next);
        p = p.next;
        p.next = new Node3( arr[6],p.next);
        p = p.next;
        p.next= new Node3( arr[5],p.next);
        p = p.next;
        p.next= new Node3( arr[4],p.next);
        p = p.next;
        p.next= new Node3( arr[3],p.next);
        p = p.next;
        p.next = new Node3( arr[2],p.next);
        p = p.next;
        p.next = new Node3( arr[1],p.next);
        p = p.next;
        p.next = new Node3( arr[0],p.next);
        p = p.next;
        System.out.println();
        while(start!=null){
            System.out.print(start.data+" ");
            start=start.next;
        }
    }
}