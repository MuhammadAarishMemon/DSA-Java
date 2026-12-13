package Sorting;

public class BubbleSort{//sorting in ascending order
    public static void main(String[] args) {
        int[] DATA={0,32,51,27,55,66,23,13,57};
        int N=DATA.length-1;

        for(int K=1;K<=N-1;K++){
            int P=1;

            while(P<=N-K){
                if (DATA[P]>DATA[P+1]){
                    int temp=DATA[P];
                    DATA[P]=DATA[P+1];
                    DATA[P+1]=temp;
                }

                P=P+1;
            }

        }
        System.out.print("[");
        for(int i=1;i<=N;i++){
            System.out.print(+DATA[i]+" ");
        }
        System.out.println("]");
    }
}
