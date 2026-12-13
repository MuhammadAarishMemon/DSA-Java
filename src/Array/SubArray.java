package Array;

public class SubArray {
    public static void main(String[]args){
        int[]arr={10,20,30,40,50};
        int[]subarr=new int [3];
        int j=0;
        for(int i=2;i<=4;i++){
            subarr[j]=arr[i];
            j++;
        }
        for(int num:subarr){
            System.out.println(num+" ");
        }
    }

}
