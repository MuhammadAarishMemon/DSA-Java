package LinkedList;

    class Node1{
        int data;
        Node3 next;
        Node1(int data){
            this.data=data;
        }
        public static void main(String[] args) {
            Node3 start= new Node3(4);
            Node3 p=start;
            for(int i=1;i<6;i++){
                p.next=new Node3(i*10);
                p=p.next;

            }
            for(Node3 temp = start; temp!=null; temp=temp.next){
                System.out.println(temp.data);
            }
        }
    }

