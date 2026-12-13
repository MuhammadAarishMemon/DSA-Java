package Stack;

import java.util.Scanner;
import java.util.Stack;

public class BackButton {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Stack<String> pages = new Stack<>();

        pages.push("Google");
        pages.push("YouTube");
        pages.push("Instagram");

        System.out.println("Current page: " + pages.peek());

        System.out.print("Press 1 to go back: ");
        int choice = input.nextInt();

        if (choice == 1) {
            pages.pop();

            if (!pages.isEmpty()) {
                System.out.println("Current page: " + pages.peek());
            } else {
                System.out.println("No previous page");
            }
        }
    }
}
