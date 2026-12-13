package Array;

public class JaggedArray {
    public static void main(String[] args) {
        int[][]arr={{5,6,7},{8,10,12,18},{15,18,19,20,21}};
        for(int i=0; i<arr.length; i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+ " ");
            }
            System.out.println();
        }
    }

}