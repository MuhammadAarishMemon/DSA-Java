package Queue;

import java.util.Scanner;

class Student {
    int id;
    String name;
    String department;
    String service;
    int priority;
    Student next;

    Student(int id, String name, String department, String service, int priority) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.service = service;
        this.priority = priority;
        next = null;
    }
}

public class UniversityHelpDesk {

    static Student front = null;
    static Student rear = null;

    static Scanner sc = new Scanner(System.in);

    // 1. Add Student
    static void addStudent() {

        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Service Required: ");
        String service = sc.nextLine();

        System.out.print("Enter Priority (1=High, 2=Normal): ");
        int priority = sc.nextInt();

        Student s = new Student(id, name, department, service, priority);

        if (front == null) {
            front = s;
            rear = s;
        } else {
            rear.next = s;
            rear = s;
        }

        System.out.println("Student added.");
    }

    // 2. Serve Student
    static void serveStudent() {

        if (front == null) {
            System.out.println("No student waiting.");
            return;
        }

        System.out.println("Serving: " + front.name);

        front = front.next;

        if (front == null) {
            rear = null;
        }
    }

    // 3. View Next Student
    static void viewNext() {

        if (front == null) {
            System.out.println("No student waiting.");
        } else {
            System.out.println("Next Student: " + front.name);
            System.out.println("ID: " + front.id);
            System.out.println("Service: " + front.service);
        }
    }

    // 4. Display Waiting Students
    static void displayStudents() {

        if (front == null) {
            System.out.println("No students waiting.");
            return;
        }

        Student temp = front;

        while (temp != null) {
            System.out.println("----------------");
            System.out.println("ID: " + temp.id);
            System.out.println("Name: " + temp.name);
            System.out.println("Department: " + temp.department);
            System.out.println("Service: " + temp.service);
            System.out.println("Priority: " + temp.priority);

            temp = temp.next;
        }
    }

    // 5. Search Student
    static void searchStudent() {

        System.out.print("Enter ID to search: ");
        int id = sc.nextInt();

        Student temp = front;

        while (temp != null) {

            if (temp.id == id) {
                System.out.println("Student Found!");
                System.out.println("Name: " + temp.name);
                System.out.println("Department: " + temp.department);
                System.out.println("Service: " + temp.service);
                System.out.println("Priority: " + temp.priority);
                return;
            }

            temp = temp.next;
        }

        System.out.println("Student not found.");
    }

    // 6. Display Priority Student
    static void displayPriority() {

        Student temp = front;

        while (temp != null) {

            if (temp.priority == 1) {
                System.out.println("Priority Student:");
                System.out.println("ID: " + temp.id);
                System.out.println("Name: " + temp.name);
                System.out.println("Department: " + temp.department);
                System.out.println("Service: " + temp.service);
                return;
            }

            temp = temp.next;
        }

        System.out.println("No priority student.");
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== UNIVERSITY HELP DESK =====");
            System.out.println("1. Add Student");
            System.out.println("2. Serve Student");
            System.out.println("3. View Next Student");
            System.out.println("4. Display Waiting Students");
            System.out.println("5. Search Student");
            System.out.println("6. Display Priority Student");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    serveStudent();
                    break;

                case 3:
                    viewNext();
                    break;

                case 4:
                    displayStudents();
                    break;

                case 5:
                    searchStudent();
                    break;

                case 6:
                    displayPriority();
                    break;

                case 7:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);
    }
}