package Array;

public class DuplicateArray {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};
        int[] duplicate = new int[arr.length];
        System.arraycopy(arr, 0, duplicate, 0, arr.length);
        arr = new int[duplicate.length + 1];

        System.arraycopy(duplicate, 0, arr, 0, duplicate.length);
        arr[arr.length-1] = 60;
        duplicate = null;

        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}