package Queue;

import java.util.LinkedList;
import java.util.Queue;

public class Queuee {
    public static void main(String[] args) {
        Queue<String> printer = new LinkedList<>();

        printer.add("Report.pdf");
        printer.add("Assignment.docx");
        printer.add("Notes.pdf");

        System.out.println("Printing jobs:");

        while (!printer.isEmpty()) {
            System.out.println("Printing: " + printer.remove());
        }
    }
}