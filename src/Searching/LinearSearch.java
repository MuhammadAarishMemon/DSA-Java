package Searching;

public class LinearSearch{
    public static void main(String[] args) {

        int[]DATA={5,7,3,8};
        int ITEM=5;
        int K=0;
        int LOC=-1;
        int N=DATA.length;


        while(LOC==-1 && K<N ){
            if(ITEM==DATA[K]){
                LOC=K;

                System.out.println("ITEM is found at: "+LOC);
            }
            K=K+1;

        }
        if(LOC==-1){
            System.out.println("Item is not in data");
        }




    }
}