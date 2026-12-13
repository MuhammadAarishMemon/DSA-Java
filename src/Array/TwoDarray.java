package Array;

public class TwoDarray { //traverse 2D array using recursion without for loop

    public static void print(int[][] arr, int rows, int cols){
        if(rows == 10) return;

        System.out.print(arr[rows][cols] + " ");

        if(cols == 9){
            System.out.println(); // move to next line
            print(arr, rows + 1, 0);
        }
        else{
            print(arr, rows, cols + 1);
        }
    }

    public static void main(String[] args){
        int[][] array = new int[10][10];
        int m = 1;
        for(int i = 0; i < 10; i++){
            for(int j = 0; j < 10; j++){
                array[i][j] = m;
                m++;
            }
        }
        print(array, 0, 0);
    }
}
