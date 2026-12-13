package Searching;

public class BinarySearch {
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50};
        int target=40;
        int p=0;
        int q=arr.length-1;

        while(p<=q){
            int i=(p+q)/2;
            if(arr[i]==target){
                System.out.println(i);
                return;
            }
            else if(target<arr[i]){
                q=i-1;
            }
            else {
                p=i+1;
            }
        }


        System.out.println("Element not found!");



    }

}