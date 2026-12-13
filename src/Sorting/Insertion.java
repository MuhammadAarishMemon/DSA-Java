package Sorting;

public class Insertion{
    public static void main(String[] args) {

        int[] arr = {10, 20, 40, 50};
        int element = 30;
        int position = 2;
        int[] duplicate = new int[arr.length + 1];

        for(int i = 0; i < position; i++) {
            duplicate[i] = arr[i];
        }

        duplicate[position] = element;

        for(int i = position; i < arr.length; i++) {
            duplicate[i + 1] = arr[i];
        }

        for(int i = 0; i < duplicate.length; i++) {
            System.out.print(duplicate[i] + " ");
        }
    }}
