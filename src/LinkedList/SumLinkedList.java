package LinkedList;

import java.util.Scanner;

public class SumLinkedList {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter First number: ");
        Node3 start=new Node3(sc.nextInt());

        Node3 p=start;
        int sum=start.data;

        for(int i=1;i<5;i++){
            System.out.println("Enter Number:");
            p.next=new Node3(sc.nextInt());

            p=p.next;
            sum=sum+p.data;

        }
        System.out.println("Sum:"+" " );

        System.out.println("First Element="+start.data);
        System.out.println("Last Element="+p.data);

        sc.close();
    }


}
