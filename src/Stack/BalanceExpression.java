package Stack;

import java.util.Scanner;
import java.util.Stack;

public class BalanceExpression {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an expression: ");
        String exp = input.nextLine();

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < exp.length(); i++) {
            char ch = exp.charAt(i);

            if (ch == '(') {
                stack.push(ch);
            }
            else if (ch == ')') {
                if (stack.isEmpty()) {
                    System.out.println("Not Balanced");
                    return;
                }
                stack.pop();
            }
        }

        if (stack.isEmpty()) {
            System.out.println("Balanced");
        } else {
            System.out.println("Not Balanced");
        }
    }
}