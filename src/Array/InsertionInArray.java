package Array;

public class InsertionInArray {
    public static void main(String[] args) {
        int[]LA=new int[5];
        LA[0]=0;
        LA[1]=1;
        LA[2]=2;
        LA[3]=4;


        int K=3;
        int ITEM=3;
        int N=4;

        int J=N-1;

        while(J>=K){
            LA[J+1]=LA[J];
            J=J-1;
        }

        LA[K]=ITEM;
        N=N+1;
        for(int i=0;i<=N;i++){
            System.out.println(LA[i]);}
    }

}
