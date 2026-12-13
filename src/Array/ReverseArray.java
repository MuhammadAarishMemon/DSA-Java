package Array;

public class ReverseArray {
    public static void main(String[] args) {
        int[]arr={10,20,30,40,50};
        int[]duplicatearr=new int[arr.length];
        int j=0;
        for(int i=arr.length-1; i>=0;i--){
            duplicatearr[j]=arr[i];
            j++;
        }
        System.out.println("Reversed:");
        for(int num: duplicatearr){
            System.out.println(num+" ");
        }

    }
}