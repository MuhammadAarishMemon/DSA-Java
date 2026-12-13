package Searching;

public class BinarySearchh {

    public static int binarySearch(int[] arr, int target) {
        int p = 0;
        int q = arr.length - 1;
        int attempts = 0;

        while (p <= q) {
            attempts++;
            int mid = (p + q) / 2;

            if (arr[mid] == target) {
                System.out.println("Target found in " + attempts + " attempt(s).");
                return mid;
            } else if (target < arr[mid]) {
                q = mid - 1;
            } else {
                p = mid + 1;
            }
        }

        System.out.println("Target not found after " + attempts + " attempt(s).");
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int target = 40;

        int index = binarySearch(arr, target);

        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found.");
        }
    }
}