package LinkedList;

public class Traversall{
    public static void main(String[]args){
        int arr[]={10,20,30,40};
        int sum=0;

        for(int num:arr){
            System.out.print(+num+" ");
            sum+=num;
        }
        System.out.println();


        System.out.println("Sum:"+sum);

    }
}