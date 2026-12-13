package Array;

public class DeleteElement {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50, 60};

        int deleteIndex = 2;
        int[] newArr = new int[arr.length - 1];

        int j = 0;
        for(int i = 0; i < arr.length; i++) {
            if(i == deleteIndex) { //Searching
                continue;
            }
            newArr[j] = arr[i];
            j++;
        }
        for(int i = 0; i < newArr.length; i++) {
            System.out.print(newArr[i] + " "); //Traverse
        }
    }
}
