package Array;

public class MatrixArray {
    public static void main(String[]args){
        int[][] arr={{5,6,7},{8,10,12},{15,18,19}};
        for(int rows=0;rows<arr.length;rows++){
            for(int col=0; col<arr[rows].length; col++){
                System.out.print(arr[rows][col]+" ");    //System.out.print(arr[col][rows]+" "). transpose;
            }
            System.out.println();

        }

    }

}
