package Array;

public class SumArray {
    public static void main(String[] args) {
        int[]arr={10,20,30};
        int sum=0;
        for(int i=0; i<=2;i++){
            sum+=arr[i];
        }
        System.out.println("Sum: "+sum);
        int avg=sum/arr.length;
        System.out.println("Average:"+ avg);
    }

}
