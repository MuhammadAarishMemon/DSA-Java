package Stack;
public class ReverseStringStack {

    public static void main(String[] args) {

        String str = "DATA STRUCTURES";

        ArrayStack s = new ArrayStack(str.length());

        for (int i = 0; i < str.length(); i++) {
            s.push(str.charAt(i));
        }

        while (s.size() > 0) {
            System.out.print(s.pop());
        }
    }
}