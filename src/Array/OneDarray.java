package Array;

public class OneDarray{
    public static void traverse(int [] array, int index){
        if(index >= array.length){
            return;
        }
        System.out.print(array[index]+" ");
         traverse(array, index+1);
    }
    public static void main(String[]args){
        int[] a = new int[10];
        int e = 1;
        for(int i = 9; i >= 0; i--){
            a[i] = e;
            e++;
        }
        traverse(a, 0);
    }
}