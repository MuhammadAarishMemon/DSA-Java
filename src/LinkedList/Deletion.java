package LinkedList;

public class Deletion {

        static public Node delete (Node start,int target){
            if(start==null || start.data>target){
                return start;
            }

            if(start.data==target){
                System.out.println("First element deleted");
                return start.next;



            }




            for(Node p=start;p.next!=null;p=p.next){
                if(p.next.data>target) break;
                if(p.next.data==target){
                    p.next=p.next.next;
                    System.out.println("Element deleted from middle or last");
                    break;
                }

            }




            System.out.println("Element not deleted!!");
            return start;


        }

        static public Node deleteFirstTen(Node start){
            int count=0;
            while(start!=null && count<5){ //5 can be 10
                start=start.next;
                count++;

            }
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

            start=delete(start,1);

            //  start=delete(start,1);


            // start =deleteFirstTen(start);
            // System.out.println("Five elements deleted!");//whole list deleted

            // while(start!=null){
            //     System.out.println(start.data+" ");
            //     start=start.next;

            for(Node I=start;I!=null;I=I.next){
                System.out.println(I.data);

            }
        }


    }
